package com.example.testtask.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;

@Validated
@ConfigurationProperties(prefix = "app")
@Getter
@Setter
public class AppProperties {

    @NotNull(message = "Алгоритм маршрутизации обязателен")
    private RoutingAlgorithm routingAlgorithm = RoutingAlgorithm.MODULO;

    @Valid
    @NotEmpty(message = "Нужно настроить минимум три базы данных")
    @Size(min = 3, message = "Нужно настроить минимум три базы данных")
    private List<DatabaseProperties> databases = new ArrayList<>();
}
