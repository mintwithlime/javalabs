package org.example;

import javafx.application.Application;
import org.example.model.Session;
import org.example.model.SessionFactory;
import org.example.model.ValidationException;
import org.example.model.Weather;

import java.time.LocalDate;

public class Launcher {
    public static void main(String[] args) {
        Session race = SessionFactory.createRace(3, "Monza", "Porsche 963",
                LocalDate.of(2026, 12, 11), Weather.WET, 90.876, 0, 3, 1, 2, false);
        System.out.println("OK: lapsCount=0 is allowed -> " + race);

        try {
            SessionFactory.createPractice(1, "Spa", "Ferrari",
                    LocalDate.of(2026, 12, 10), Weather.DRY, -5, 10, "goal");
            System.out.println("FAIL: negative best lap was accepted!");
        } catch (ValidationException e) {
            System.out.println("OK: validation works -> " + e.getMessage());
        }

        Application.launch(App.class, args);
    }
}
