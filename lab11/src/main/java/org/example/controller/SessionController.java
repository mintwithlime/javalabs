package org.example.controller;

import javafx.scene.control.Alert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.Session;
import org.example.model.SessionType;
import org.example.service.SessionService;
import org.example.storage.StorageException;

import java.util.List;
import java.util.Map;

public class SessionController {
    private final SessionService service;
    private static final Logger LOG = LogManager.getLogger(SessionController.class);

    public SessionController(SessionService service) {
        this.service = service;
    }

    public List<Session> getAll() {
        return service.getAll();
    }

    public int nextId() {
        return service.nextId();
    }

    public boolean add(Session session) {
        try {
            service.add(session);
            return true;
        } catch (StorageException e) {
            LOG.error("Failed to add session", e);
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
            return false;
        }
    }

    public Map<SessionType, Long> countByType() {
        return service.countByType();
    }

    public long countDnf() {
        return service.countDnf();
    }

    public Map<String, Session> bestLapPerTrack() {
        return service.bestLapPerTrack();
    }

    public boolean remove(int id) {
        try {
            return service.removeById(id);
        } catch (StorageException e) {
            LOG.error("Failed to delete session id = {}", id, e);
            new Alert(Alert.AlertType.ERROR, e.getMessage()).showAndWait();
            return false;
        }
    }
}
