package com.example.testtask.repository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DatabaseSchemaInitializer implements SmartInitializingSingleton {

    private final DataSourceRegistry dataSourceRegistry;


    @Override
    public void afterSingletonsInstantiated() {
        for (DatabaseTarget target : dataSourceRegistry.targets()) {
            JdbcTemplate jdbcTemplate = new JdbcTemplate(target.dataSource());
            jdbcTemplate.execute("CREATE EXTENSION IF NOT EXISTS pgcrypto");
            jdbcTemplate.execute("""
                    CREATE TABLE IF NOT EXISTS data_records (
                        id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                        type INTEGER NOT NULL,
                        random_text VARCHAR(1000) NOT NULL,
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                    )
                    """);
            log.info("Схема инициализирована для базы {} с индексом {}", target.name(), target.index());
        }
    }
}
