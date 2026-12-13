package org.example.storage;

import org.example.model.Session;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileSessionSource implements SessionSource {
    private final SessionRepository repository;

    public FileSessionSource(Path path) {
        this.repository = new FileSessionRepository(path);
    }

    @Override
    public List<Session> fetchSessions() {
        return repository.loadAll();
    }
}
