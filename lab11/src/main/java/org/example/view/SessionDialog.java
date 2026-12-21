package org.example.view;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.controller.SessionController;
import org.example.model.Session;
import org.example.model.SessionFactory;
import org.example.model.SessionType;
import org.example.model.ValidationException;
import org.example.model.Weather;

import java.util.Optional;

public class SessionDialog {
    private final SessionController controller;
    private Session result;

    public SessionDialog(SessionController controller) {
        this.controller = controller;
    }

    public Optional<Session> showAndWait(Stage owner) {
        ComboBox<SessionType> type = new ComboBox<>();
        type.getItems().addAll(SessionType.values());
        type.setValue(SessionType.PRACTICE);

        TextField track = new TextField();
        TextField car = new TextField();
        DatePicker date = new DatePicker();
        ComboBox<Weather> weather = new ComboBox<>();
        weather.getItems().addAll(Weather.values());
        weather.setValue(Weather.DRY);
        TextField bestLap = new TextField();
        TextField laps = new TextField();

        TextField goal = new TextField();
        TextField gridPosition = new TextField();
        TextField startPosition = new TextField();
        TextField finishPosition = new TextField("0");
        TextField pitStops = new TextField("0");
        CheckBox dnf = new CheckBox("DNF");

        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(8);
        form.setPadding(new Insets(16));

        int row = 0;
        form.add(new Label("Type:"), 0, row);
        form.add(type, 1, row++);
        form.add(new Label("Track:"), 0, row);
        form.add(track, 1, row++);
        form.add(new Label("Car:"), 0, row);
        form.add(car, 1, row++);
        form.add(new Label("Date:"), 0, row);
        form.add(date, 1, row++);
        form.add(new Label("Weather:"), 0, row);
        form.add(weather, 1, row++);
        form.add(new Label("Best lap (s):"), 0, row);
        form.add(bestLap, 1, row++);
        form.add(new Label("Laps:"), 0, row);
        form.add(laps, 1, row++);

        form.add(new Separator(), 0, row++, 2, 1);
        form.add(new Label("Practice goal:"), 0, row);
        form.add(goal, 1, row++);
        form.add(new Label("Grid position:"), 0, row);
        form.add(gridPosition, 1, row++);
        form.add(new Label("Start position:"), 0, row);
        form.add(startPosition, 1, row++);
        form.add(new Label("Finish position:"), 0, row);
        form.add(finishPosition, 1, row++);
        form.add(new Label("Pit stops:"), 0, row);
        form.add(pitStops, 1, row++);
        form.add(new Label("Did not finish:"), 0, row);
        form.add(dnf, 1, row++);

        Button okButton = new Button("OK");
        Button cancelButton = new Button("Cancel");
        cancelButton.setCancelButton(true);
        okButton.setDefaultButton(true);

        HBox buttons = new HBox(10, okButton, cancelButton);
        buttons.setPadding(new Insets(0, 16, 16, 16));

        BorderPane root = new BorderPane(form);
        root.setBottom(buttons);

        Stage stage = new Stage();
        stage.setTitle("Add session");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.initOwner(owner);
        stage.setScene(new Scene(root, 440, 620));

        okButton.setOnAction(e -> {
            try {
                Session session = switch (type.getValue()) {
                    case PRACTICE -> SessionFactory.createPractice(
                            controller.nextId(),
                            track.getText(), car.getText(), date.getValue(), weather.getValue(),
                            parseDouble(bestLap.getText(), "Best lap"),
                            parseInt(laps.getText(), "Laps"),
                            goal.getText());
                    case QUALIFYING -> SessionFactory.createQualifying(
                            controller.nextId(),
                            track.getText(), car.getText(), date.getValue(), weather.getValue(),
                            parseDouble(bestLap.getText(), "Best lap"),
                            parseInt(laps.getText(), "Laps"),
                            parseInt(gridPosition.getText(), "Grid position"));
                    case RACE -> SessionFactory.createRace(
                            controller.nextId(),
                            track.getText(), car.getText(), date.getValue(), weather.getValue(),
                            parseDouble(bestLap.getText(), "Best lap"),
                            parseInt(laps.getText(), "Laps"),
                            parseInt(startPosition.getText(), "Start position"),
                            parseInt(finishPosition.getText(), "Finish position"),
                            parseInt(pitStops.getText(), "Pit stops"),
                            dnf.isSelected());
                };
                result = session;
                stage.close();
            } catch (ValidationException | IllegalArgumentException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
            }
        });

        cancelButton.setOnAction(e -> stage.close());

        stage.showAndWait();
        return Optional.ofNullable(result);
    }

    private static double parseDouble(String text, String field) {
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(field + " must be a number");
        }
    }

    private static int parseInt(String text, String field) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(field + " must be an integer");
        }
    }
}
