package uk.ac.verity;

import com.fasterxml.jackson.databind.*;
import java.nio.file.Path;
import java.util.*;
import org.springframework.stereotype.Component;

@Component
public class SarifParser {
    private final ObjectMapper mapper;
    public SarifParser(ObjectMapper mapper) { this.mapper = mapper; }
    public record Location(String file, int startLine, int endLine, int startColumn, int endColumn, String message) {}
    public record Finding(String id, String ruleId, String title, String description, String severity,
        String file, int startLine, int endLine, int startColumn, int endColumn, List<Location> dataFlowSteps, String explanation) {}
    private Location location(JsonNode node) {
        JsonNode physical = node.path("physicalLocation"), region = physical.path("region");
        int start = region.path("startLine").asInt(1);
        return new Location(physical.path("artifactLocation").path("uri").asText("unknown"), start,
            region.path("endLine").asInt(start), region.path("startColumn").asInt(1),
            region.path("endColumn").asInt(1), node.path("message").path("text").asText(""));
    }
    public List<Finding> parse(Path file) throws Exception {
        List<Finding> findings = new ArrayList<>();
        for (JsonNode run : mapper.readTree(file.toFile()).path("runs")) {
            Map<String, JsonNode> rules = new HashMap<>();
            for (JsonNode rule : run.path("tool").path("driver").path("rules")) rules.put(rule.path("id").asText(), rule);
            for (JsonNode result : run.path("results")) {
                String id = result.path("ruleId").asText("unknown");
                JsonNode rule = rules.getOrDefault(id, mapper.createObjectNode());
                Location primary = location(result.path("locations").path(0));
                List<Location> steps = new ArrayList<>();
                for (JsonNode flow : result.path("codeFlows")) for (JsonNode thread : flow.path("threadFlows"))
                    for (JsonNode step : thread.path("locations")) steps.add(location(step.path("location")));
                findings.add(new Finding("finding-" + findings.size(), id,
                    rule.path("shortDescription").path("text").asText(id), result.path("message").path("text").asText(""),
                    result.path("level").asText(rule.path("defaultConfiguration").path("level").asText("warning")),
                    primary.file(), primary.startLine(), primary.endLine(), primary.startColumn(), primary.endColumn(), steps,
                    rule.path("fullDescription").path("text").asText("")));
            }
        }
        return findings;
    }
}
