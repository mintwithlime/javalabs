package org.example.view;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import org.example.controller.SessionController;
import org.example.model.Session;

import java.util.Comparator;
import java.util.function.Function;

public class MainWindow {
    private final SessionController controller;
    private final TableView<Session> table = new TableView<>();

    public MainWindow(SessionController controller) {
        this.controller = controller;
    }

    public void show(Stage stage) {
        table.getColumns().addAll(
                column("Type", session -> session.getSessionType().name()),
                column("Track", Session::getTrackName),
                column("Car", Session::getCarName),
                column("Date", session -> session.getDate().toString()),
                column("Weather", session -> session.getWeather().name()),
                column("Best Lap", session -> String.format("%.3f", session.getBestLapSeconds()),
                        Comparator.comparingDouble(Double::parseDouble)),
                column("Laps", session -> String.valueOf(session.getLapsCount()),
                        Comparator.comparingInt(Integer::parseInt))
        );
        refresh();

        BorderPane root = new BorderPane(table);
        stage.setScene(new Scene(root, 900, 500));
        stage.setTitle("RaceStat");

        Button addButton = new Button("Add");
        Button deleteButton = new Button("Delete");
        Button statsButton = new Button("Statistics");

        addButton.setOnAction(e -> new SessionDialog(controller).showAndWait(stage)
                .ifPresent(session -> {
                    if (controller.add(session)) {
                        refresh();
                    }
                }));

        statsButton.setOnAction(e -> new StatsDialog(controller).showAndWait(stage));

        deleteButton.setOnAction(e -> {
            Session selected = table.getSelectionModel().getSelectedItem();
            if (selected == null) {
                new Alert(Alert.AlertType.INFORMATION, "Select a session to delete").showAndWait();
                return;
            }

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                    "Delete session #" + selected.getId() + " on " + selected.getTrackName() + "?");
            confirm.showAndWait().ifPresent(bt -> {
                if (bt == ButtonType.OK && controller.remove(selected.getId())) {
                    refresh();
                }
            });
        });

        statsButton.setOnAction(e -> new StatsDialog(controller).showAndWait(stage));

        HBox buttons = new HBox(10, addButton, deleteButton, statsButton);
        buttons.setPadding(new Insets(10));
        root.setBottom(buttons);
        stage.show();
    }

    public void refresh() {
        table.getItems().setAll(controller.getAll());
    }

    private TableColumn<Session, String> column(String title,
                                                Function<Session, String> extractor) {
        TableColumn<Session, String> column = new TableColumn<>(title);
        column.setCellValueFactory(data ->
                new ReadOnlyObjectWrapper<>(extractor.apply(data.getValue())));
        return column;
    }

    private TableColumn<Session, String> column(String title,
                                                Function<Session, String> extractor,
                                                Comparator<String> comparator) {
        TableColumn<Session, String> column = column(title, extractor);
        column.setComparator(comparator);
        return column;
    }
}
