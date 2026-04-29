package com.example.testtask.repository;

import com.example.testtask.dto.CreateDataRecordRequest;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;

@Repository
public class DataRecordRepository {

    public StoredDataRecord save(DatabaseTarget target, CreateDataRecordRequest request) {
        UUID id = UUID.randomUUID();

        MapSqlParameterSource parameters = new MapSqlParameterSource()
                .addValue("id", id)
                .addValue("type", request.type())
                .addValue("randomText", request.randomText());

        Timestamp createdAt = target.jdbcTemplate().queryForObject("""
                INSERT INTO data_records (id, type, random_text)
                VALUES (:id, :type, :randomText)
                RETURNING created_at
                """, parameters, Timestamp.class);

        Instant createdAtInstant = createdAt == null ? Instant.now() : createdAt.toInstant();

        return new StoredDataRecord(
                id,
                request.type(),
                request.randomText(),
                target.index(),
                target.name(),
                createdAtInstant
        );
    }
}
