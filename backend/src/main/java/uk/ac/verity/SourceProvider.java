package uk.ac.verity;

public interface SourceProvider {
    String kind();
    byte[] read(Catalog.Definition definition) throws Exception;
}
