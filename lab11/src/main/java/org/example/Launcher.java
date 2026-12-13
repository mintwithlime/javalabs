package org.example;

import javafx.application.Application;
import org.example.model.Session;
import org.example.model.SessionFactory;
import org.example.model.ValidationException;
import org.example.model.Weather;
import org.example.service.SessionService;
import org.example.storage.FileSessionRepository;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

public class Launcher {

    public static void main(String[] args) {
        SessionService service = new SessionService(
                new FileSessionRepository(Path.of("data/sessions.json")));
        service.getAll().forEach(System.out::println);          // что загрузилось
        Session s = SessionFactory.createPractice(service.nextId(), "Spa", "Ferrari",
                LocalDate.of(2026, 12, 13), Weather.DRY, 88.5, 12, "race pace");
        service.add(s);                                          // + файл обновился
        System.out.println(service.removeById(999));             // false
        System.out.println(service.removeById(s.getId()));       // true, файл обновился


        //            Session race = SessionFactory.createRace(3, "Monza", "Porsche 963",
//                    LocalDate.of(2026, 12, 11), Weather.WET, 90.876, 0, 3, 1, 2, false);
//            Session quali = SessionFactory.createQualifying(1, "Spa", "Ferrari",
//                    LocalDate.of(2026, 12, 10), Weather.MIXED, 10, 10, 2);
//            Session practice = SessionFactory.createPractice(1, "Spa", "Ferrari",
//                    LocalDate.of(2026, 12, 10), Weather.DRY, 5, 10, "goal");
//        List<Session> sessions = repository.loadAll();
//        for (Session session : sessions) {
//            System.out.println(session);
//        }
//

        Application.launch(App.class, args);
    }
}
