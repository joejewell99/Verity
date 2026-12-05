package uk.ac.verity;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class AnalysisAvailabilityTest {
    @TempDir Path root;
    @Test void missingCliReportsUnavailableInsteadOfInventingFindings() throws Exception {
        var examples=TestExamples.create();
        var mapper=new ObjectMapper();
        var evidence=new EvidenceService(examples,mapper,false,"","","");
        var service=new AnalysisService(examples,new ProcessService(),new SarifParser(mapper),evidence,
            root.resolve("missing-codeql.exe").toString(),"1.9.2");
        var result=service.status();
        assertEquals(false,result.get("available"));
        assertTrue(result.get("details").toString().contains("unavailable"));
    }
}
