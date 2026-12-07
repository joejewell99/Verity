package uk.ac.verity;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/** Reviewed configuration, never supplied by API clients. */
@Component
public class Catalog {
    public record Definition(String id, String name, String description, String language, String filename,
        String sourceDirectory, String provider, String authorship, String implementationType, String scenarioId, String remediation) {}
    public record Row(int id, int owner_id, String title, String body) {}
    public record Scenario(String id, String name, String vulnerabilityCategory, List<String> ruleIds,
        String procedure, String seedFile, String initialConditions, String intendedBehaviour,
        String securityProperty, String expectedBehaviour, String evaluationMethod, int permittedOwnerId,
        String ordinaryInput, String testInput, List<Row> expectedOrdinaryRecords, List<Row> expectedRecords,
        String inputExplanation, String databaseExplanation, List<Map<String,Object>> initialRecords) {}
    public record Configuration(List<Definition> examples, List<Scenario> scenarios) {}
    private final Path root;
    private final byte[] snapshot;
    private final Configuration configuration;
    public Catalog(@Value("${verity.root}") String root, ObjectMapper mapper) throws Exception {
        this.root=Path.of(root).toAbsolutePath().normalize();
        snapshot=Files.readAllBytes(this.root.resolve("config/catalog.json"));
        configuration=mapper.readValue(snapshot,Configuration.class);
        if(configuration.examples().stream().map(Definition::id).distinct().count()!=configuration.examples().size()) throw new IllegalArgumentException("Duplicate example IDs");
        if(configuration.scenarios().stream().map(Scenario::id).distinct().count()!=configuration.scenarios().size()) throw new IllegalArgumentException("Duplicate scenario IDs");
        for(var definition:configuration.examples()) if(definition.scenarioId()!=null && scenario(definition.scenarioId()).isEmpty()) throw new IllegalArgumentException("Unknown scenario in catalog");
    }
    public Path root() { return root; }
    public List<Definition> examples() { return configuration.examples(); }
    public Definition example(String id) {
        return examples().stream().filter(e->e.id().equals(id)).findFirst()
            .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Unsupported example"));
    }
    public Optional<Scenario> scenario(String id) { return configuration.scenarios().stream().filter(s->s.id().equals(id)).findFirst(); }
    public Optional<Scenario> scenarioFor(String exampleId) { return scenario(example(exampleId).scenarioId()); }
    public byte[] snapshot() { return snapshot.clone(); }
    public String hash() throws Exception { return hash(snapshot); }
    public static String hash(byte[] bytes) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    public Path approvedFile(String relative) throws Exception {
        Path file=root.resolve(relative).normalize().toRealPath();
        if(!file.startsWith(root.toRealPath()) || !Files.isRegularFile(file)) throw new IllegalArgumentException("Catalog file must stay within project root");
        return file;
    }
    public Optional<Scenario> scenarioForFinding(String exampleId, String ruleId, String file) {
        Definition definition=example(exampleId);
        return scenarioFor(exampleId).filter(s->s.ruleIds().contains(ruleId) && definition.filename().equals(file));
    }
}
