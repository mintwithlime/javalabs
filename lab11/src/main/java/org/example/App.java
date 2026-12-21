package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.controller.SessionController;
import org.example.model.Session;
import org.example.service.SessionService;
import org.example.storage.FileSessionRepository;
import org.example.storage.SessionRepository;
import org.example.view.MainWindow;

import java.nio.file.Path;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        SessionRepository repository = new FileSessionRepository(Path.of("data/sessions.json"));
        SessionService service = new SessionService(repository);
        SessionController controller = new SessionController(service);

        new MainWindow(controller).show(primaryStage);
    }
}
