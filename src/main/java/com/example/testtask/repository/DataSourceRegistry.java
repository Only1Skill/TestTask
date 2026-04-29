package com.example.testtask.repository;

import com.zaxxer.hikari.HikariDataSource;
import lombok.Getter;

import java.util.List;

public record DataSourceRegistry(List<DatabaseTarget> targets) implements AutoCloseable {

    public DataSourceRegistry(List<DatabaseTarget> targets) {
        this.targets = List.copyOf(targets);
    }

    public DatabaseTarget getByIndex(int index) {
        if (index < 0 || index >= targets.size()) {
            throw new IllegalArgumentException("Индекс базы данных вне допустимого диапазона: " + index);
        }
        return targets.get(index);
    }

    public int size() {
        return targets.size();
    }

    @Override
    public void close() {
        for (DatabaseTarget target : targets) {
            if (target.dataSource() instanceof HikariDataSource hikariDataSource) {
                hikariDataSource.close();
            }
        }
    }
}
