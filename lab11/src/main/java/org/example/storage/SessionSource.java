package org.example.storage;

import org.example.model.Session;

import java.util.List;

public interface SessionSource {
    List<Session> fetchSessions();
}
