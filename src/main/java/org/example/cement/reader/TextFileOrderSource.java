package org.example.cement.reader;

import org.example.cement.entity.Order;
import org.example.cement.exception.InvalidSeparatorException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class TextFileOrderSource implements OrderSource {
    private final List<OrderLineParser> parsers;
    public TextFileOrderSource(List<OrderLineParser>parsers){
        this.parsers = parsers;
    }
    @Override
    public List<Order> readOrder(String path) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(path));
        if(lines.isEmpty()){
            return new ArrayList<>();
        }
        OrderLineParser chosenParser = null;
        for (OrderLineParser parser : parsers){
            if(parser.matches(lines.get(0))){
                chosenParser = parser;
                break;
            }
        }
        if (chosenParser == null)  {
            throw new InvalidSeparatorException("Неизвестный символ");
        }
        List<Order> orders = new ArrayList<>();
        for(String line : lines) {
            orders.add(chosenParser.parse(line));
        }
        return orders;
    }
}
