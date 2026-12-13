package org.example.storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.Session;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileSessionRepository implements SessionRepository {
    private static final Logger LOG = LogManager.getLogger(FileSessionRepository.class);
    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    private final Path path;

    public FileSessionRepository(Path path) {
        this.path = path;
    }

    @Override
    public List<Session> loadAll() {
        if (Files.notExists(path)) {
            LOG.debug("Journal file {} not found, starting empty", path);
            return new ArrayList<>();
        }
        try {
            Session[] sessions = objectMapper.readValue(path.toFile(), Session[].class);
            LOG.debug("Loaded {} sessions from {}", sessions.length, path);
            return List.of(sessions);
        } catch (IOException e) {
            throw new StorageException("Failed to load sessions from " + path, e);
        }
    }

    @Override
    public void saveAll(List<Session> sessions) {
        try {
            Path parent = path.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }

            objectMapper.writerFor(objectMapper.getTypeFactory()
                            .constructCollectionType(List.class, Session.class))
                    .writeValue(path.toFile(), sessions);
            LOG.debug("Saved {} sessions to {}", sessions.size(), path);
        } catch (IOException e) {
            throw new StorageException("Failed to save sessions to " + path, e);
        }
    }


}
