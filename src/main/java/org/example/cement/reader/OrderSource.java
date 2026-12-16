package org.example.cement.reader;

import org.example.cement.entity.Order;

import java.io.IOException;
import java.util.List;

public interface OrderSource {
    List<Order> readOrder(String path) throws IOException;
}
