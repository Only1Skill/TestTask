package com.example.testtask.repository;

import java.time.Instant;
import java.util.UUID;

public record StoredDataRecord(
        UUID id,
        int type,
        String randomText,
        int databaseIndex,
        String databaseName,
        Instant createdAt
) {
}
