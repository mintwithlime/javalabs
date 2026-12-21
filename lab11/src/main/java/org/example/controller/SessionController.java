package org.example.controller;

import org.example.model.Session;
import org.example.service.SessionService;

import java.util.List;

public class SessionController {
    private final SessionService service;

    public SessionController(SessionService service) {
        this.service = service;
    }

    public List<Session> getAll() {
        return service.getAll();
    }


}
