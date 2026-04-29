package com.example.testtask.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateDataRecordRequest(
        @NotNull(message = "Поле с типом обязательно")
        Integer type,

        @NotBlank(message = "Поле с текстом обязательно")
        @Size(max = 1000, message = "Поле с текстом не должно быть длиннее 1000 символов")
        String randomText
) {
}
