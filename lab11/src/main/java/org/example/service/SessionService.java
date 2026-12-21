package org.example.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.RaceSession;
import org.example.model.Session;
import org.example.model.SessionType;
import org.example.storage.SessionRepository;
import org.example.storage.SessionSource;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;

import static java.util.stream.Collectors.counting;

public class SessionService {
    private static final Logger LOG = LogManager.getLogger(SessionService.class);
    private final SessionRepository repository;
    private final List<Session> sessions;

    public SessionService(SessionRepository repository) {
        this.repository = repository;
        this.sessions = new ArrayList<>(repository.loadAll());
    }

    public List<Session> getAll() {
        return List.copyOf(sessions);
    }

    public void add(Session session) {
        sessions.add(session);
        repository.saveAll(sessions);
        LOG.info("Added new session id={}", session.getId());
    }

    public boolean removeById(int id) {
        boolean removed = sessions.removeIf(session -> session.getId() == id);
        if (removed) {
            repository.saveAll(sessions);
            LOG.info("Removing session id={}", id);
        } else {
            LOG.warn("Attempt to remove missing id={}", id);
        }
        return removed;
    }

    public int nextId() {
        if (sessions.isEmpty()) {
            return 1;
        }

        return maxId() + 1;
    }

    private int maxId() {
        int max = 0;
        for (Session session : sessions) {
            if (session.getId() > max) {
                max = session.getId();
            }
        }
        return max;
    }

    public int importFrom(SessionSource source) {
        int imported = 0;
        for (Session session : source.fetchSessions()) {
            if (sessions.stream().noneMatch(s -> s.getId() == session.getId())) {
                sessions.add(session);
                imported++;
            }
        }
        int skipped = source.fetchSessions().size() - imported;
        if (imported > 0) {
            repository.saveAll(sessions);
        }
        LOG.warn("Skipped {} duplicate sessions", skipped);
        LOG.info("Imported {} sessions", imported);
        return imported;
    }

    public List<Session> filter(Predicate<Session> criteria) {
        return sessions.stream().filter(criteria).toList();
    }

    public List<Session> sorted(Comparator<Session> order) {
        return sessions.stream().sorted(order).toList();
    }

    public Map<SessionType, Long> countByType() {
        return sessions.stream().collect(Collectors.groupingBy(Session::getSessionType, counting()));
    }

    public long countDnf() {
        return filter(s -> s instanceof RaceSession race && race.isDnf()).size();
    }

    public Optional<Session> bestLapOnTrack(String track) {
        return filter(s -> Objects.equals(s.getTrackName(), track)).stream().min(Comparator.comparingDouble(Session::getBestLapSeconds));
    }

    public Map<String, Session> bestLapPerTrack() {
        return sessions.stream()
                .collect(Collectors.toMap(
                        Session::getTrackName,
                        session -> session,
                        (a, b) -> a.getBestLapSeconds() <= b.getBestLapSeconds() ? a : b));
    }
}
