package org.example.cement.writer;

import java.io.IOException;
import java.util.Map;

public interface ResultWriter {
    void write(Map<String, Double> totals, String path) throws IOException;
}
