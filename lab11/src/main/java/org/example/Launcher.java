package org.example;

import javafx.application.Application;
import org.example.model.Session;
import org.example.model.SessionFactory;
import org.example.model.ValidationException;
import org.example.model.Weather;
import org.example.storage.FileSessionRepository;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Launcher {

    public static void main(String[] args) {
        try {
            Session race = SessionFactory.createRace(3, "Monza", "Porsche 963",
                    LocalDate.of(2026, 12, 11), Weather.WET, 90.876, 0, 3, 1, 2, false);
            Session quali = SessionFactory.createQualifying(1, "Spa", "Ferrari",
                    LocalDate.of(2026, 12, 10), Weather.MIXED, 10, 10, 2);
            Session practice = SessionFactory.createPractice(1, "Spa", "Ferrari",
                    LocalDate.of(2026, 12, 10), Weather.DRY, 5, 10, "goal");
            FileSessionRepository repository = new FileSessionRepository(Path.of("data/sessions.json"));
            repository.saveAll(List.of(race, quali, practice));
            List<Session> sessions = repository.loadAll();
            for (Session session : sessions) {
                System.out.println(session);
            }
        } catch (ValidationException e) {
            e.printStackTrace();
        }


        Application.launch(App.class, args);
    }
}
