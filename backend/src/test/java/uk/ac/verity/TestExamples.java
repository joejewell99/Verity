package uk.ac.verity;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Path;
import java.util.List;

class TestExamples {
    static ExampleService create() throws Exception {
        var catalog=new Catalog(Path.of("..").toAbsolutePath().toString(),new ObjectMapper());
        return new ExampleService(catalog,List.of(new LocalSourceProvider(catalog)));
    }
}
