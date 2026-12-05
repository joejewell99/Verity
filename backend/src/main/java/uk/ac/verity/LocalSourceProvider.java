package uk.ac.verity;

import java.nio.file.Files;
import org.springframework.stereotype.Component;

@Component
public class LocalSourceProvider implements SourceProvider {
    private final Catalog catalog;
    public LocalSourceProvider(Catalog catalog) { this.catalog=catalog; }
    public String kind() { return "local"; }
    public byte[] read(Catalog.Definition definition) throws Exception {
        return Files.readAllBytes(catalog.approvedFile(definition.sourceDirectory()+"/"+definition.filename()));
    }
}
