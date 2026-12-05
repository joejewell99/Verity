package uk.ac.verity;

import java.nio.file.*;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.TimeUnit;
import org.springframework.stereotype.Service;

@Service
public class ProcessService {
    public record Result(int exitCode, String output) {}
    public Result run(List<String> command, Path workingDirectory, Path log, Duration timeout) throws Exception {
        Files.createDirectories(log.getParent());
        Process process = new ProcessBuilder(command).directory(workingDirectory.toFile())
            .redirectErrorStream(true).redirectOutput(log.toFile()).start();
        try {
            if (!process.waitFor(timeout.toSeconds(), TimeUnit.SECONDS)) throw new java.io.IOException("Process timed out after " + timeout.toSeconds() + " seconds");
            String output = Files.readString(log);
            return new Result(process.exitValue(), output);
        } finally {
            if (process.isAlive()) {
                process.descendants().forEach(ProcessHandle::destroyForcibly);
                process.destroyForcibly();
            }
        }
    }
}
