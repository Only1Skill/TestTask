package com.example.testtask.actuator;

import com.example.testtask.repository.DataSourceRegistry;
import com.example.testtask.repository.DatabaseTarget;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class DatabaseHealthIndicator implements HealthIndicator {

    private final DataSourceRegistry dataSourceRegistry;

    @Override
    public Health health() {
        Map<String, String> details = new LinkedHashMap<>();
        boolean allAvailable = true;

        for (DatabaseTarget target : dataSourceRegistry.targets()) {
            try {
                JdbcTemplate jdbcTemplate = new JdbcTemplate(target.dataSource());
                jdbcTemplate.queryForObject("SELECT 1", Integer.class);
                details.put(target.name(), "Доступна");
            } catch (Exception exception) {
                details.put(target.name(), "Недоступна");
                allAvailable = false;
            }
        }

        Health.Builder builder = allAvailable ? Health.up() : Health.down();
        return builder.withDetail("databases", details).build();
    }
}
