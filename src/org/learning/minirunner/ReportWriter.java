package org.learning.minirunner;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ReportWriter {
    public void writeReport(String report, String filePath) throws IOException {
        Files.writeString(Path.of(filePath), report);
    }
}
