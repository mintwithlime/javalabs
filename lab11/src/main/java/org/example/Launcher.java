package org.example;

import javafx.application.Application;
import org.example.model.*;

import java.time.LocalDate;

public class Launcher {
//    public static void main(String[] args) {
//        Session practice = new PracticeSession(1, "Spa", "Ferrari 296", LocalDate.of(2026, 12, 10),
//                Weather.DRY, 138.452, 15, "подбор сетапа");
//        Session quali = new QualifyingSession(2, "Monza", "Porsche 963", LocalDate.of(2026, 12, 11),
//                Weather.WET, 91.204, 8, 3);
//        Session race = new RaceSession(3, "Monza", "Porsche 963", LocalDate.of(2026, 12, 11),
//                Weather.WET, 90.876, 22, 3, 1, 2, false);
//        Session dnfRace = new RaceSession(4, "Spa", "BMW M4 GT3", LocalDate.of(2026, 12, 12),
//                Weather.MIXED, 142.110, 5, 7, 0, 1, true);
//
//        System.out.println(practice);
//        System.out.println(quali);
//        System.out.println(race);
//        System.out.println(dnfRace);
        Application.launch(App.class, args);
    }
}
