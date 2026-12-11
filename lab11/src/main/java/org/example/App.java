package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Label label = new Label("RaceStat");
        VBox root = new VBox(10, label);
        Scene scene = new Scene(root, 640, 480);

        primaryStage.setTitle("RaceStat");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
