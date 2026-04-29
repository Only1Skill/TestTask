package com.example.testtask.routing;

import com.example.testtask.config.AppProperties;
import com.example.testtask.config.RoutingAlgorithm;
import com.example.testtask.exception.RoutingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DatabaseRouter {

    private final AppProperties properties;

    public int resolveDatabaseIndex(int type, int databaseCount) {
        if (databaseCount <= 0) {
            throw new RoutingException("Нет доступных баз данных для сохранения записи");
        }
        if (properties.getRoutingAlgorithm() == RoutingAlgorithm.MODULO) {
            return Math.floorMod(type, databaseCount);
        }

        throw new RoutingException("Неподдерживаемый алгоритм маршрутизации: " + properties.getRoutingAlgorithm());
    }
}
