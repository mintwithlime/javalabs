package org.example.service;

import org.example.model.Session;
import org.example.storage.SessionRepository;

import java.util.ArrayList;
import java.util.List;

public class SessionService {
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
    }

    public boolean removeById(int id) {
        boolean removed = sessions.removeIf(session -> session.getId() == id);
        if  (removed) {
            repository.saveAll(sessions);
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

}
