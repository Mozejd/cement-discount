package org.example.cement.writer;



import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FileResultWriter implements ResultWriter {
    @Override
    public void write(Map<String, Double> totals, String path) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Map.Entry<String,Double> entry : totals.entrySet()){
            lines.add(entry.getKey() + ": " + entry.getValue());
        }
        Files.write(Path.of(path), lines);
    }
}
