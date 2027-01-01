package org.example.cement.reader;

import org.example.cement.entity.Order;

import java.time.LocalDateTime;

public class PipeOrderLineParser implements OrderLineParser {
    @Override
    public boolean matches(String line) {
        return line.contains("|");
    }

    @Override
    public Order parse(String line) {
        String[] parts = line.split("\\|");
        LocalDateTime time = LocalDateTime.parse(parts[0]);
        String company = parts[1];
        double kg = Double.parseDouble(parts[2]);
        return new Order(time, company, kg);
    }
}
