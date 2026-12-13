package org.example.storage;

import org.example.model.Session;

import java.util.List;

public interface SessionRepository {
    List<Session> loadAll();
    void saveAll(List<Session> sessions);
}