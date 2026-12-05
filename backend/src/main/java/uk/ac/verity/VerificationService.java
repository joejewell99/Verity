package uk.ac.verity;

import com.fasterxml.jackson.databind.*;
import java.nio.file.*;
import java.time.*;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class VerificationService {
    private final ExampleService examples; private final ProcessService processes;
    private final ObjectMapper mapper; private final EvidenceService evidence;
    public VerificationService(ExampleService examples, ProcessService processes, ObjectMapper mapper, EvidenceService evidence) {
        this.examples=examples; this.processes=processes; this.mapper=mapper; this.evidence=evidence;
    }
    public synchronized Map<String,Object> verify(String id) throws Exception {
        var example = examples.get(id); String runId=UUID.randomUUID().toString();
        Path directory=evidence.directory("verification",runId); Instant start=Instant.now();
        Map<String,Object> result=new LinkedHashMap<>();
        result.put("runId",runId); result.put("exampleId",id); result.put("sourceHash",example.sourceHash());
        var scenario=example.scenario();
        result.put("scenarioId",scenario==null?null:scenario.id()); result.put("createdAt",start.toString());
        if(scenario==null) {
            result.put("status","UNSUPPORTED"); result.put("outcome","UNSUPPORTED");
            result.put("duration",0); evidence.save("verification",runId,result); return result;
        }
        result.put("expectedBehaviour",scenario.expectedBehaviour());
        result.put("scenario",scenario); result.put("catalogHash",examples.catalog().hash());
        result.put("sourceProvider",example.provider()); result.put("authorship",example.authorship());
        Files.write(directory.resolve("catalog.json"),examples.catalog().snapshot());
        Files.writeString(directory.resolve(example.filename()),example.sourceCode());
        String container="verity-run-"+runId;
        try {
            var execution=processes.run(List.of("docker","compose","run","--rm","-T","--name",container,"runner",id),examples.root(),directory.resolve("runner.log"),Duration.ofSeconds(60));
            if(execution.exitCode()!=0) throw new java.io.IOException("Verification runner failed; inspect runner.log. Check Docker, Compose configuration and runner image.");
            String json=execution.output().lines().filter(line->line.startsWith("{\"exampleId\"")).reduce((a,b)->b).orElseThrow(()->new java.io.IOException("Runner returned no structured evidence"));
            JsonNode observed=mapper.readTree(json);
            if(!id.equals(observed.path("exampleId").asText()) || !example.sourceHash().equals(observed.path("sourceHash").asText())) throw new java.io.IOException("Executed source differs from selected source. Rebuild runner image.");
            if(!scenario.id().equals(observed.path("scenarioId").asText()) || !examples.catalog().hash().equals(observed.path("catalogHash").asText()))
                throw new java.io.IOException("Runner scenario configuration differs. Rebuild runner image.");
            JsonNode ordinary=observed.path("ordinaryRecords"), test=observed.path("observedRecords");
            var evaluation=VerificationEvaluator.evaluate(ordinary,test,scenario,mapper);
            result.put("status","COMPLETED"); result.put("outcome",evaluation.outcome()); result.put("ordinaryRecords",ordinary);
            result.put("expectedRecords",scenario.expectedRecords()); result.put("expectedOrdinaryRecords",scenario.expectedOrdinaryRecords());
            result.put("observedRecords",test); result.put("unexpectedRecords",evaluation.unexpectedRecords());
            mapper.writerWithDefaultPrettyPrinter().writeValue(directory.resolve("runner.json").toFile(),observed);
            result.put("testInput",observed.path("testInput").asText());
            result.put("observedBehaviour",test.size()+" records returned under the fixed security test; "+evaluation.unexpectedRecords().size()+" belong to another owner.");
        } catch(Exception e) { result.put("status","FAILED"); result.put("outcome","EXECUTION_FAILED"); result.put("errorMessage",e.getMessage()); }
        finally {
            try { processes.run(List.of("docker","rm","-f",container),examples.root(),directory.resolve("cleanup.log"),Duration.ofSeconds(10)); }
            catch(Exception ignored) { result.put("cleanupWarning","Could not confirm runner removal; inspect Docker before retrying"); }
        }
        result.put("duration",Duration.between(start,Instant.now()).toMillis()); evidence.save("verification",runId,result); return result;
    }
}
