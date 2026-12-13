package org.example.service;

import org.example.model.PracticeSession;
import org.example.model.RaceSession;
import org.example.model.Session;
import org.example.model.SessionType;
import org.example.model.Weather;
import org.example.storage.SessionRepository;
import org.example.storage.SessionSource;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SessionServiceTest {

    @Mock
    private SessionRepository repository;

    @Mock
    private SessionSource source;

    @Captor
    private ArgumentCaptor<List<Session>> listCaptor;

    private static RaceSession race(int id) {
        return new RaceSession(id, "Monza", "Porsche", LocalDate.of(2026, 12, 11),
                Weather.DRY, 90.5, 20, 1, 1, 1, false);
    }

    private static PracticeSession practice(int id) {
        return new PracticeSession(id, "Spa", "Ferrari", LocalDate.of(2026, 12, 10),
                Weather.DRY, 88.0, 15, "setup");
    }

    @Test
    void loadsSessionsFromRepositoryOnCreation() {
        when(repository.loadAll()).thenReturn(List.of(race(1), race(2)));

        SessionService service = new SessionService(repository);

        assertEquals(2, service.getAll().size());
        verify(repository).loadAll();
    }

    @Test
    void addSavesListContainingTheNewSession() {
        when(repository.loadAll()).thenReturn(List.of());
        SessionService service = new SessionService(repository);
        Session session = race(1);

        service.add(session);

        verify(repository).saveAll(listCaptor.capture());
        assertEquals(List.of(session), listCaptor.getValue());
    }

    @Test
    void removeExistingIdReturnsTrueAndSaves() {
        when(repository.loadAll()).thenReturn(List.of(race(1), race(2)));
        SessionService service = new SessionService(repository);

        assertTrue(service.removeById(2));

        assertEquals(1, service.getAll().size());
        verify(repository).saveAll(any());
    }

    @Test
    void removeMissingIdReturnsFalseAndDoesNotSave() {
        when(repository.loadAll()).thenReturn(List.of(race(1)));
        SessionService service = new SessionService(repository);

        assertFalse(service.removeById(99));

        verify(repository, never()).saveAll(any());
    }

    @Test
    void nextIdIsMaxExistingIdPlusOne() {
        when(repository.loadAll()).thenReturn(List.of(race(1), race(5), race(3)));
        SessionService service = new SessionService(repository);

        assertEquals(6, service.nextId());
    }

    @Test
    void nextIdIsOneForEmptyJournal() {
        when(repository.loadAll()).thenReturn(List.of());
        SessionService service = new SessionService(repository);

        assertEquals(1, service.nextId());
    }

    @Test
    void filterReturnsOnlyMatchingSessions() {
        when(repository.loadAll()).thenReturn(List.of(race(1), practice(2)));
        SessionService service = new SessionService(repository);

        List<Session> onSpa = service.filter(s -> s.getTrackName().equals("Spa"));

        assertEquals(1, onSpa.size());
        assertEquals("Spa", onSpa.get(0).getTrackName());
    }

    @Test
    void sortedAppliesGivenComparator() {
        when(repository.loadAll()).thenReturn(List.of(race(2), race(1)));
        SessionService service = new SessionService(repository);

        List<Session> sorted = service.sorted(Comparator.comparingInt(Session::getId));

        assertEquals(List.of(1, 2), sorted.stream().map(Session::getId).toList());
    }

    @Test
    void countByTypeGroupsSessions() {
        when(repository.loadAll()).thenReturn(List.of(race(1), race(2), practice(3)));
        SessionService service = new SessionService(repository);

        Map<SessionType, Long> counts = service.countByType();

        assertEquals(2L, counts.get(SessionType.RACE));
        assertEquals(1L, counts.get(SessionType.PRACTICE));
    }

    @Test
    void bestLapOnTrackReturnsFastestSession() {
        RaceSession slow = new RaceSession(1, "Spa", "A", LocalDate.of(2026, 12, 11),
                Weather.DRY, 95.0, 20, 5, 5, 0, false);
        RaceSession fast = new RaceSession(2, "Spa", "B", LocalDate.of(2026, 12, 12),
                Weather.DRY, 88.0, 20, 1, 1, 0, false);
        when(repository.loadAll()).thenReturn(List.of(slow, fast));
        SessionService service = new SessionService(repository);

        Optional<Session> best = service.bestLapOnTrack("Spa");

        assertTrue(best.isPresent());
        assertEquals(88.0, best.get().getBestLapSeconds());
    }

    @Test
    void bestLapOnUnknownTrackIsEmpty() {
        when(repository.loadAll()).thenReturn(List.of(race(1)));
        SessionService service = new SessionService(repository);

        assertTrue(service.bestLapOnTrack("Nowhere").isEmpty());
    }

    @Test
    void importFromAddsOnlyNewSessions() {
        when(repository.loadAll()).thenReturn(List.of(race(1)));
        when(source.fetchSessions()).thenReturn(List.of(race(1), race(7)));
        SessionService service = new SessionService(repository);

        int imported = service.importFrom(source);

        assertEquals(1, imported);
        assertEquals(2, service.getAll().size());
        verify(repository).saveAll(any());
    }
}
