package uk.ac.verity;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final ExampleService examples; private final AnalysisService analysis;
    private final VerificationService verification; private final EvidenceService evidence;
    public ApiController(ExampleService examples, AnalysisService analysis, VerificationService verification, EvidenceService evidence) {
        this.examples=examples; this.analysis=analysis; this.verification=verification; this.evidence=evidence;
    }
    @GetMapping("/health") public Object health() { return Map.of("status","UP","scope","Reviewed local examples only"); }
    @GetMapping("/examples") public Object examples() throws Exception { return examples.list(); }
    @GetMapping("/examples/{id}") public Object example(@PathVariable String id) throws Exception { return examples.get(id); }
    @GetMapping("/examples/{id}/source") public Object source(@PathVariable String id) throws Exception { return examples.get(id); }
    @GetMapping("/tools/codeql/status") public Object status() { return analysis.status(); }
    @PostMapping("/analysis/{id}") public Object analyse(@PathVariable String id, @RequestHeader(value="X-Source-Hash", required=false) String hash) throws Exception { checkRevision(id,hash); return analysis.analyse(id); }
    @PostMapping("/simulations/{id}/{action}") public Object simulate(@PathVariable String id, @PathVariable String action, @RequestHeader(value="X-Source-Hash", required=false) String hash) throws Exception {
        checkRevision(id,hash);
        if (!Set.of("state","reset","delete").contains(action)) throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST,"Unknown demonstration operation");
        return verification.simulate(id,action);
    }
    @GetMapping("/simulation/runs/{id}") public Object simulationRun(@PathVariable String id) throws Exception { return evidence.get("simulation",id); }
    private void checkRevision(String id, String hash) throws Exception {
        if(hash!=null && !hash.equals(examples.get(id).sourceHash())) throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.CONFLICT,"Source changed; reload examples before running");
    }
    @GetMapping("/analysis/runs/{id}") public Object analysisRun(@PathVariable String id) throws Exception { return evidence.get("analysis",id); }
    @GetMapping("/verification/runs/{id}") public Object verificationRun(@PathVariable String id) throws Exception { return evidence.get("verification",id); }
}
