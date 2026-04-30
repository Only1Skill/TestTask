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
        MapSqlParameterSource parameters = new MapSqlParameterSource()
                .addValue("type", request.type())
                .addValue("randomText", request.randomText());

        return target.jdbcTemplate().queryForObject("""
                INSERT INTO data_records (type, random_text)
                VALUES (:type, :randomText)
                RETURNING id, created_at
                """, parameters, (resultSet, rowNum) -> {
            UUID id = resultSet.getObject("id", UUID.class);
            Timestamp createdAt = resultSet.getTimestamp("created_at");
            Instant createdAtInstant = createdAt == null ? Instant.now() : createdAt.toInstant();

            return new StoredDataRecord(
                    id,
                    request.type(),
                    request.randomText(),
                    target.index(),
                    target.name(),
                    createdAtInstant
            );
        });
    }
}
