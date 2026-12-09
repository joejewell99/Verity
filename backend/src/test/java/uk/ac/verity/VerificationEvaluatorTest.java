package uk.ac.verity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VerificationEvaluatorTest {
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
