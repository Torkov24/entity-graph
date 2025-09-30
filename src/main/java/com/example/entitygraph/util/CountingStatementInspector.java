package com.example.entitygraph.util;

import lombok.extern.slf4j.Slf4j;
import org.hibernate.resource.jdbc.spi.StatementInspector;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CountingStatementInspector implements StatementInspector {

    private static QueryCounter queryCounter;

    @Autowired
    public void setQueryCounter(QueryCounter queryCounter) {
        CountingStatementInspector.queryCounter = queryCounter;
    }

    @Override
    public String inspect(String sql) {
        if (queryCounter != null) {
            queryCounter.increment();
            log.debug("SQL Query #{}: {}", queryCounter.getCount(), sql);
        }
        return sql;
    }
}
