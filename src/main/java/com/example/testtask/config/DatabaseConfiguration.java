package com.example.testtask.config;

import com.example.testtask.repository.DatabaseTarget;
import com.example.testtask.repository.DataSourceRegistry;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import java.util.ArrayList;
import java.util.List;

@Configuration
@EnableConfigurationProperties(AppProperties.class)
public class DatabaseConfiguration {

    @Bean
    public DataSourceRegistry dataSourceRegistry(AppProperties properties) {
        List<DatabaseTarget> targets = new ArrayList<>();

        for (int index = 0; index < properties.getDatabases().size(); index++) {
            DatabaseProperties databaseProperties = properties.getDatabases().get(index);
            targets.add(createTarget(index, databaseProperties));
        }

        return new DataSourceRegistry(targets);
    }

    private DatabaseTarget createTarget(int index, DatabaseProperties databaseProperties) {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(databaseProperties.getJdbcUrl());
        config.setUsername(databaseProperties.getUsername());
        config.setPassword(databaseProperties.getPassword());
        config.setMaximumPoolSize(databaseProperties.getMaximumPoolSize());
        config.setMinimumIdle(1);
        config.setPoolName("test-task-" + databaseProperties.getName());

        HikariDataSource dataSource = new HikariDataSource(config);
        NamedParameterJdbcTemplate jdbcTemplate = new NamedParameterJdbcTemplate(dataSource);

        return new DatabaseTarget(index, databaseProperties.getName(), dataSource, jdbcTemplate);
    }
}
