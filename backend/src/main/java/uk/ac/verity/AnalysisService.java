package uk.ac.verity;

import java.nio.file.*;
import java.time.*;
import java.util.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AnalysisService {
    private final ExampleService examples;
    private final ProcessService processes;
    private final SarifParser parser;
    private final EvidenceService evidence;
    private final String executable, pack;
    public AnalysisService(ExampleService examples, ProcessService processes, SarifParser parser, EvidenceService evidence,
        @Value("${verity.codeql}") String executable, @Value("${verity.query-pack}") String pack) {
        this.examples=examples; this.processes=processes; this.parser=parser; this.evidence=evidence;
        this.executable=executable.isBlank() ? examples.root().resolve(".tools/codeql/codeql.exe").toString() : executable; this.pack=pack;
    }
    public Map<String,Object> status() {
        try {
            var result = processes.run(List.of(executable,"version","--format=json"),examples.root(), examples.root().resolve(".work/codeql-status.log"),Duration.ofSeconds(15));
            return Map.of("available",result.exitCode()==0,"details",result.output());
        } catch (Exception e) { return Map.of("available",false,"details","CodeQL unavailable: " + e.getMessage()); }
    }
    public synchronized Map<String,Object> analyse(String id) throws Exception {
        var example = examples.get(id);
        String runId = UUID.randomUUID().toString();
        Path directory = evidence.directory("analysis",runId), database = directory.resolve("database");
        Map<String,Object> result = new LinkedHashMap<>();
        result.put("runId",runId); result.put("exampleId",id); result.put("sourceHash",example.sourceHash()); result.put("createdAt",Instant.now().toString());
        Instant start = Instant.now();
        try {
            Path source = directory.resolve("source"); Files.createDirectories(source);
            Files.writeString(source.resolve(example.filename()),example.sourceCode());
            var version = command(List.of(executable,"version","--format=json"),directory.resolve("version.json"),30);
            result.put("toolVersion",version.output());
            result.put("queryId","py/sql-injection"); result.put("queryPackVersion",pack);
            result.put("sourceProvider",example.provider()); result.put("authorship",example.authorship());
            result.put("catalogHash",examples.catalog().hash());
            Files.write(directory.resolve("catalog.json"),examples.catalog().snapshot());
            command(List.of(executable,"database","create",database.toString(),"--language=python","--source-root="+source,"--build-mode=none"),directory.resolve("create.log"),120);
            command(List.of(executable,"database","analyze",database.toString(),"codeql/python-queries@"+pack+":Security/CWE-089/SqlInjection.ql","--format=sarifv2.1.0","--output="+directory.resolve("results.sarif"),"--threads=2","--ram=2048"),directory.resolve("analyze.log"),180);
            var findings=parser.parse(directory.resolve("results.sarif"));
            result.put("findings",findings);
            Map<String,String> associations=new LinkedHashMap<>();
            for(var finding:findings) examples.catalog().scenarioForFinding(id,finding.ruleId(),finding.file())
                .ifPresent(scenario->associations.put(finding.id(),scenario.id()));
            result.put("verificationScenarios",associations); result.put("status","COMPLETED");
        } catch (Exception e) { result.put("status","FAILED"); result.put("findings",List.of()); result.put("errorMessage",e.getMessage()); }
        finally {
            if (Files.exists(database)) try (var paths = Files.walk(database)) {
                for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) Files.deleteIfExists(path);
            } catch (Exception e) { result.put("cleanupWarning","Temporary analysis database could not be completely removed"); }
        }
        result.put("duration",Duration.between(start,Instant.now()).toMillis());
        if ("COMPLETED".equals(result.get("status")))
            evidence.removeRoutineFiles(directory,List.of("create.log","analyze.log"));
        evidence.save("analysis",runId,result); return result;
    }
    private ProcessService.Result command(List<String> args, Path log, int seconds) throws Exception {
        Files.writeString(log.getParent().resolve("commands.txt"),String.join(" ",args)+System.lineSeparator(),StandardOpenOption.CREATE,StandardOpenOption.APPEND);
        var result = processes.run(args,examples.root(),log,Duration.ofSeconds(seconds));
        if (result.exitCode()!=0) throw new java.io.IOException("CodeQL exited " + result.exitCode() + "; inspect " + log.getFileName());
        return result;
    }
}
