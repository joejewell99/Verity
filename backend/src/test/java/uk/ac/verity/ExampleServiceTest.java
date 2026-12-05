package uk.ac.verity;

import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import static org.junit.jupiter.api.Assertions.*;

class ExampleServiceTest {
    @Test void rejectsPathsAndUnknownExampleIds() throws Exception {
        var service=TestExamples.create();
        assertThrows(ResponseStatusException.class,()->service.directory("../corrected"));
        assertThrows(ResponseStatusException.class,()->service.directory("unreviewed"));
    }
}
