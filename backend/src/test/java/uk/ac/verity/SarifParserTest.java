package uk.ac.verity;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.*;
import static org.junit.jupiter.api.Assertions.*;

class SarifParserTest {
    @TempDir Path directory;
    @Test void optionalLocationsAndFlowsCanBeAbsent() throws Exception {
        Path file=directory.resolve("minimal.sarif");
        Files.writeString(file,"""
            {"runs":[{"results":[{"ruleId":"py/sql-injection","message":{"text":"Potential weakness"}}]}]}
            """);
        var findings=new SarifParser(new ObjectMapper()).parse(file);
        assertEquals(1,findings.size()); assertEquals("unknown",findings.getFirst().file());
        assertTrue(findings.getFirst().dataFlowSteps().isEmpty());
    }
    @Test void parsesRealCapturedCodeqlPathAndNegativeControl() throws Exception {
        var parser=new SarifParser(new ObjectMapper());
        Path evidence=Path.of("../docs/evidence/analysis-20261205-052502");
        var findings=parser.parse(evidence.resolve("vulnerable.sarif"));
        assertEquals(1,findings.size()); assertEquals("py/sql-injection",findings.getFirst().ruleId());
        assertEquals(21,findings.getFirst().startLine()); assertEquals("error",findings.getFirst().severity());
        assertFalse(findings.getFirst().dataFlowSteps().isEmpty());
        assertTrue(parser.parse(evidence.resolve("corrected.sarif")).isEmpty());
    }
}
