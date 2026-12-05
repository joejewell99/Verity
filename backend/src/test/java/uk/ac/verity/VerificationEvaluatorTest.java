package uk.ac.verity;

import com.fasterxml.jackson.databind.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VerificationEvaluatorTest {
    private final ObjectMapper mapper=new ObjectMapper();
    @Test void classifiesActualRecordsAgainstIndependentExpectations() throws Exception {
        var scenario=TestExamples.create().get("corrected").scenario();
        JsonNode baseline=mapper.valueToTree(scenario.expectedOrdinaryRecords());
        assertEquals("NO_VIOLATION_OBSERVED",VerificationEvaluator.evaluate(baseline,mapper.readTree("[]"),scenario,mapper).outcome());
        assertEquals("INCONCLUSIVE",VerificationEvaluator.evaluate(mapper.readTree("[]"),mapper.readTree("[]"),scenario,mapper).outcome());
        assertEquals("INCONCLUSIVE",VerificationEvaluator.evaluate(baseline,baseline,scenario,mapper).outcome());
        var altered=baseline.deepCopy(); ((com.fasterxml.jackson.databind.node.ObjectNode)altered.get(0)).put("body","wrong body");
        assertEquals("INCONCLUSIVE",VerificationEvaluator.evaluate(altered,mapper.readTree("[]"),scenario,mapper).outcome());
        var disclosure=mapper.readTree("[{\"id\":3,\"owner_id\":2,\"title\":\"Private\",\"body\":\"Synthetic\"}]");
        assertEquals("CONFIRMED_VIOLATION",VerificationEvaluator.evaluate(baseline,disclosure,scenario,mapper).outcome());
        assertEquals("CONFIRMED_VIOLATION",VerificationEvaluator.evaluate(disclosure,mapper.readTree("[]"),scenario,mapper).outcome());
        assertThrows(java.io.IOException.class,()->VerificationEvaluator.evaluate(baseline,mapper.readTree("[{}]"),scenario,mapper));
    }
    @Test void retrievalPreservesHashAndFindingAssociations() throws Exception {
        var service=TestExamples.create();
        for(var example:service.list()) {
            assertEquals(Catalog.hash(java.nio.file.Files.readAllBytes(service.directory(example.id()).resolve(example.filename()))),example.sourceHash());
            assertTrue(example.verificationSupported());
        }
        assertTrue(service.catalog().scenarioForFinding("vulnerable","py/sql-injection","app.py").isPresent());
        assertTrue(service.catalog().scenarioForFinding("vulnerable","other-rule","app.py").isEmpty());
        assertTrue(service.catalog().scenarioForFinding("vulnerable","py/sql-injection","other.py").isEmpty());
    }
}
