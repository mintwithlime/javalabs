package org.example.view;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.controller.SessionController;
import org.example.model.Session;
import org.example.model.SessionType;

import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;

public class StatsDialog {
    private final SessionController controller;

    public StatsDialog(SessionController controller) {
        this.controller = controller;
    }

    public void showAndWait(Stage owner) {
        Map<SessionType, Long> byType = controller.countByType();

        VBox summary = new VBox(6,
                new Label("Total sessions: " + controller.getAll().size()),
                new Label("Races: " + byType.getOrDefault(SessionType.RACE, 0L)
                        + "   Qualifying: " + byType.getOrDefault(SessionType.QUALIFYING, 0L)
                        + "   Practice: " + byType.getOrDefault(SessionType.PRACTICE, 0L)),
                new Label("DNF races: " + controller.countDnf()));
        summary.setPadding(new Insets(16));

        TableView<Session> bestLaps = new TableView<>();
        bestLaps.getColumns().addAll(
                column("Track", Session::getTrackName),
                column("Type", session -> session.getSessionType().name()),
                column("Car", Session::getCarName),
                column("Date", session -> session.getDate().toString()),
                column("Best Lap", session -> String.format("%.3f", session.getBestLapSeconds()),
                        Comparator.comparingDouble(Double::parseDouble)));
        bestLaps.getItems().setAll(controller.bestLapPerTrack().values().stream()
                .sorted(Comparator.comparing(Session::getTrackName))
                .toList());

        Stage stage = new Stage();
        stage.setTitle("Statistics");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.initOwner(owner);

        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> stage.close());

        BorderPane root = new BorderPane(bestLaps);
        root.setTop(summary);
        root.setBottom(closeButton);
        BorderPane.setAlignment(closeButton, Pos.CENTER);
        BorderPane.setMargin(closeButton, new Insets(12));

        stage.setScene(new Scene(root, 640, 480));
        stage.showAndWait();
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
