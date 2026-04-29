package com.example.testtask.dto;

import java.time.Instant;
import java.util.UUID;

public record DataRecordResponse(
        String message,
        UUID id,
        int type,
        String randomText,
        int databaseIndex,
        String databaseName,
        Instant createdAt
) {
}
