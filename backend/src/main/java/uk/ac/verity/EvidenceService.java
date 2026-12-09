package uk.ac.verity;

import com.fasterxml.jackson.databind.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.nio.file.*;
import java.sql.*;
import java.util.*;

@Service
public class EvidenceService {
    private final ExampleService examples;
    private final ObjectMapper mapper;
    private final boolean persist;
    private final String url, user, password;
    public EvidenceService(ExampleService examples, ObjectMapper mapper, @Value("${verity.persist}") boolean persist,
        @Value("${verity.database-url}") String url, @Value("${verity.database-user}") String user,
        @Value("${verity.database-password}") String password) {
        this.examples = examples; this.mapper = mapper; this.persist = persist; this.url = url; this.user = user; this.password = password;
    }
    public Path directory(String kind, String id) throws Exception {
        Path directory = examples.root().resolve(".work/evidence").resolve(kind).resolve(id);
        Files.createDirectories(directory); return directory;
    }
    public void save(String kind, String id, Map<String,Object> result) throws Exception {
        result.put("persistenceStatus", persist ? "PENDING" : "DISABLED");
        if (persist) {
            try (Connection connection = DriverManager.getConnection(url, user, password)) {
                try (Statement statement = connection.createStatement()) {
                    statement.execute("CREATE TABLE IF NOT EXISTS evidence_runs (id uuid PRIMARY KEY, kind text NOT NULL, created_at timestamptz DEFAULT now(), payload jsonb NOT NULL)");
                }
                result.put("persistenceStatus", "SAVED");
                try (PreparedStatement statement = connection.prepareStatement("INSERT INTO evidence_runs(id, kind, payload) VALUES (?::uuid, ?, ?::jsonb) ON CONFLICT(id) DO UPDATE SET payload=excluded.payload")) {
                    statement.setString(1,id); statement.setString(2,kind); statement.setString(3,mapper.writeValueAsString(result)); statement.executeUpdate();
                }
            } catch (SQLException e) { result.put("persistenceStatus", "FAILED"); result.put("persistenceError", "Application PostgreSQL unavailable; local evidence retained"); }
        }
        mapper.writerWithDefaultPrettyPrinter().writeValue(directory(kind,id).resolve("result.json").toFile(), result);
    }
    public JsonNode get(String kind, String id) throws Exception {
        try { UUID.fromString(id); } catch (IllegalArgumentException e) { throw new ResponseStatusException(HttpStatus.NOT_FOUND); }
        Path file = examples.root().resolve(".work/evidence").resolve(kind).resolve(id).resolve("result.json");
        if (!Files.isRegularFile(file)) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return mapper.readTree(file.toFile());
    }
    public void removeRoutineFiles(Path directory, List<String> names) throws Exception {
        for (String name : names) Files.deleteIfExists(directory.resolve(name));
    }
}
