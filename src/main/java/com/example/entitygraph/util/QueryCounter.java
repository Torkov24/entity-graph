package com.example.entitygraph.util;

import lombok.Getter;
import org.springframework.stereotype.Component;

@Getter
@Component
public class QueryCounter {
    private int count = 0;

    public void increment() {
        count++;
    }

    public void reset() {
        count = 0;
    }
}
