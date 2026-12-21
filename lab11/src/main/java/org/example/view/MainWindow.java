package org.example.view;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.example.controller.SessionController;
import org.example.model.Session;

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
                column("Best Lap", session -> String.format("%.3f", session.getBestLapSeconds())),
                column("Laps", session -> String.valueOf(session.getLapsCount()))
        );
        refresh();

        BorderPane root = new BorderPane(table);
        stage.setScene(new Scene(root, 900, 500));
        stage.setTitle("RaceStat");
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
}
