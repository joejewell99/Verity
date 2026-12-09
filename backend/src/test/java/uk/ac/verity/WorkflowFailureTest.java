package uk.ac.verity;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Path;
import java.time.Duration;
import java.util.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WorkflowFailureTest {
    @Test void successfulStateReadDoesNotRetainRunFiles() throws Exception {
        var examples=TestExamples.create(); var mapper=new ObjectMapper(); var processes=mock(ProcessService.class);
        String hash=examples.get("vulnerable").sourceHash();
        var fields=new LinkedHashMap<String,Object>();
        fields.put("exampleId","vulnerable");
        fields.putAll(Map.of("sourceHash",hash,
            "scenarioId",examples.get("vulnerable").scenario().id(),"before",List.of(),"after",List.of(),
            "deletedCount",0,"outcome","CURRENT_STATE"));
        String payload=mapper.writeValueAsString(fields);
        when(processes.run(anyList(),any(),any(),any())).thenReturn(new ProcessService.Result(0,payload));
        var result=new VerificationService(examples,processes,mapper,evidence(examples,mapper)).simulate("vulnerable","state");
        assertEquals("COMPLETED",result.get("status"));
        assertEquals("NOT_RETAINED",result.get("persistenceStatus"));
        assertFalse(java.nio.file.Files.exists(temporary.resolve("simulation/"+result.get("runId"))));
    }
    @TempDir Path temporary;
    private EvidenceService evidence(ExampleService examples,ObjectMapper mapper) {
        return new EvidenceService(examples,mapper,false,"","","") {
            @Override public Path directory(String kind,String id) throws Exception {
                return java.nio.file.Files.createDirectories(temporary.resolve(kind).resolve(id));
            }
        };
    }
    @Test void analysisFailureRetainsHonestStatusAndSource() throws Exception {
        var examples=TestExamples.create(); var mapper=new ObjectMapper();
        var service=new AnalysisService(examples,new ProcessService(),new SarifParser(mapper),evidence(examples,mapper),temporary.resolve("absent.exe").toString(),"1.9.2");
        var result=service.analyse("vulnerable");
        assertEquals("FAILED",result.get("status")); assertEquals(List.of(),result.get("findings"));
        assertTrue(java.nio.file.Files.exists(temporary.resolve("analysis/"+result.get("runId")+"/source/app.py")));
    }
    @Test void runnerFailureAndTimeoutAreNotNegativeSecurityResults() throws Exception {
        var examples=TestExamples.create(); var mapper=new ObjectMapper();
        for(boolean timeout:List.of(false,true)) {
            var processes=mock(ProcessService.class);
            if(timeout) when(processes.run(anyList(),any(),any(),any())).thenThrow(new java.io.IOException("Process timed out"));
            else when(processes.run(anyList(),any(),any(),any())).thenReturn(new ProcessService.Result(1,"failed"));
            var result=new VerificationService(examples,processes,mapper,evidence(examples,mapper)).simulate("corrected","delete");
            assertEquals("SIMULATION_FAILED",result.get("outcome"));
            verify(processes,times(2)).run(anyList(),any(),any(),any());
        }
    }
    @Test void staleExecutedSourceFailsEvenWhenRunnerExitsSuccessfully() throws Exception {
        var examples=TestExamples.create(); var mapper=new ObjectMapper(); var processes=mock(ProcessService.class);
        when(processes.run(anyList(),any(),any(),any())).thenReturn(new ProcessService.Result(0,"{\"exampleId\":\"corrected\",\"sourceHash\":\"stale\"}"));
        var result=new VerificationService(examples,processes,mapper,evidence(examples,mapper)).simulate("corrected","delete");
        assertEquals("SIMULATION_FAILED",result.get("outcome"));
        assertTrue(result.get("errorMessage").toString().contains("differs"));
    }
    @Test void apiServesCatalogAndRejectsUnknownOrStaleRequests() throws Exception {
        var examples=TestExamples.create();
        var analysis=mock(AnalysisService.class); var verification=mock(VerificationService.class);
        var mvc=MockMvcBuilders.standaloneSetup(new ApiController(examples,analysis,verification,mock(EvidenceService.class))).build();
        mvc.perform(get("/api/examples")).andExpect(status().isOk()).andExpect(jsonPath("$[0].sourceHash").isNotEmpty());
        mvc.perform(get("/api/examples/not-reviewed")).andExpect(status().isNotFound());
        mvc.perform(post("/api/simulations/corrected/delete").header("X-Source-Hash","stale")).andExpect(status().isConflict());
        mvc.perform(post("/api/analysis/corrected").header("X-Source-Hash","stale")).andExpect(status().isConflict());
        verifyNoInteractions(analysis,verification);
    }
}
