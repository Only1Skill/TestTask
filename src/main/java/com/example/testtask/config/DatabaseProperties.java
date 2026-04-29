package com.example.testtask.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DatabaseProperties {

    @NotBlank(message = "Название базы данных обязательно")
    private String name;

    @NotBlank(message = "Адрес подключения к базе данных обязателен")
    private String jdbcUrl;

    @NotBlank(message = "Пользователь базы данных обязателен")
    private String username;

    @NotBlank(message = "Пароль базы данных обязателен")
    private String password;

    @Min(value = 1, message = "Размер пула подключений должен быть больше нуля")
    private int maximumPoolSize = 5;
}
