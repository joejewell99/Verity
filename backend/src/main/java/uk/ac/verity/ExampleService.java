package uk.ac.verity;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class ExampleService {
    private final Catalog catalog;
    private final List<SourceProvider> providers;
    public ExampleService(Catalog catalog, List<SourceProvider> providers) {
        this.catalog=catalog; this.providers=List.copyOf(providers);
    }
    public record Example(String id, String name, String description, String language, String filename,
        String sourceCode, String sourceHash, String provider, String authorship, String implementationType,
        boolean verificationSupported, Catalog.Scenario scenario, String remediation) {}
    public Catalog catalog() { return catalog; }
    public Path root() { return catalog.root(); }
    public Path directory(String id) throws Exception {
        return catalog.approvedFile(catalog.example(id).sourceDirectory()+"/"+catalog.example(id).filename()).getParent();
    }
    public Example get(String id) throws Exception {
        var definition=catalog.example(id);
        var provider=providers.stream().filter(p->p.kind().equals(definition.provider())).findFirst()
            .orElseThrow(()->new IllegalStateException("Unsupported configured source provider"));
        byte[] bytes=provider.read(definition);
        var scenario=catalog.scenarioFor(id);
        return new Example(id,definition.name(),definition.description(),definition.language(),definition.filename(),
            new String(bytes,StandardCharsets.UTF_8),Catalog.hash(bytes),definition.provider(),definition.authorship(),
            definition.implementationType(),scenario.isPresent(),scenario.orElse(null),definition.remediation());
    }
    public List<Example> list() throws Exception {
        List<Example> result=new ArrayList<>();
        for(var definition:catalog.examples()) result.add(get(definition.id()));
        return List.copyOf(result);
    }
}
