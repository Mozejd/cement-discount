package org.example.cement.reader;

import org.example.cement.entity.Order;

public interface OrderLineParser {
    boolean matches(String line);

    Order parse(String line);
}
