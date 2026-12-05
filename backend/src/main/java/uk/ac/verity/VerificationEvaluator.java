package uk.ac.verity;

import com.fasterxml.jackson.databind.*;
import java.io.IOException;
import java.util.*;

/** Independent expectations come from reviewed scenario configuration, never runner output. */
public class VerificationEvaluator {
    public record Evaluation(String outcome, List<JsonNode> unexpectedRecords) {}
    public static Evaluation evaluate(JsonNode ordinary, JsonNode test, Catalog.Scenario scenario, ObjectMapper mapper) throws IOException {
        List<JsonNode> unexpected=new ArrayList<>();
        for(JsonNode records:List.of(ordinary,test)) {
            if(!records.isArray()) throw new IOException("Runner records missing");
            for(JsonNode row:records) {
                if(!row.path("id").isIntegralNumber() || !row.path("owner_id").isIntegralNumber()
                    || !row.path("title").isTextual() || !row.path("body").isTextual()) throw new IOException("Malformed runner record");
                if(row.path("owner_id").asInt()!=scenario.permittedOwnerId() && !unexpected.contains(row)) unexpected.add(row);
            }
        }
        boolean expected=multiset(ordinary).equals(multiset(mapper.valueToTree(scenario.expectedOrdinaryRecords())))
            && multiset(test).equals(multiset(mapper.valueToTree(scenario.expectedRecords())));
        return new Evaluation(!unexpected.isEmpty()?"CONFIRMED_VIOLATION":expected?"NO_VIOLATION_OBSERVED":"INCONCLUSIVE",unexpected);
    }
    private static Map<JsonNode,Integer> multiset(JsonNode rows) {
        Map<JsonNode,Integer> counts=new HashMap<>();
        rows.forEach(row->counts.merge(row,1,Integer::sum));
        return counts;
    }
}
