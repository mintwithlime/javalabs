package org.example.storage;

import org.example.model.PracticeSession;
import org.example.model.RaceSession;
import org.example.model.Session;
import org.example.model.SessionType;
import org.example.model.Weather;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileSessionRepositoryTest {

    @TempDir
    private Path dir;

    @Test
    void roundTripPreservesSessionsAndSubtypes() {
        Path file = dir.resolve("sessions.json");
        FileSessionRepository repository = new FileSessionRepository(file);
        RaceSession race = new RaceSession(1, "Monza", "Porsche", LocalDate.of(2026, 12, 11),
                Weather.WET, 90.876, 22, 3, 1, 2, false);
        PracticeSession practice = new PracticeSession(2, "Spa", "Ferrari", LocalDate.of(2026, 12, 10),
                Weather.DRY, 88.5, 15, "setup");

        repository.saveAll(List.of(race, practice));
        List<Session> loaded = repository.loadAll();

        assertEquals(2, loaded.size());
        assertEquals(SessionType.RACE, loaded.getFirst().getSessionType());
        assertEquals(LocalDate.of(2026, 12, 11), loaded.getFirst().getDate());
        assertEquals(90.876, loaded.getFirst().getBestLapSeconds());
        assertInstanceOf(RaceSession.class, loaded.get(0));
        assertEquals(3, ((RaceSession) loaded.get(0)).getStartPosition());
        assertEquals("setup", ((PracticeSession) loaded.get(1)).getGoal());
    }

    @Test
    void missingFileReturnsEmptyList() {
        FileSessionRepository repository = new FileSessionRepository(dir.resolve("nope.json"));

        assertTrue(repository.loadAll().isEmpty());
    }

    @Test
    void corruptFileThrowsStorageException() throws IOException {
        Path file = dir.resolve("corrupt.json");
        Files.writeString(file, """
                [{"type":"RACE","id":1,"trackName":"Monza","carName":"P","date":"2026-12-11",
                  "weather":"DRY","bestLapSeconds":-5,"lapsCount":10,
                  "startPosition":1,"finishPosition":1,"pitStopsCount":0,"dnf":false}]
                """);
        FileSessionRepository repository = new FileSessionRepository(file);

        assertThrows(StorageException.class, repository::loadAll);
    }
}
