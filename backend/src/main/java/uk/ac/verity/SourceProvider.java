package uk.ac.verity;

/** A retrieval boundary: analysis consumes snapshots, independent of their provider. */
public interface SourceProvider {
    String kind();
    byte[] read(Catalog.Definition definition) throws Exception;
}
