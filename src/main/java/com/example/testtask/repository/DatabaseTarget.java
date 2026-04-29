package com.example.testtask.repository;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import javax.sql.DataSource;

public record DatabaseTarget(
        int index,
        String name,
        DataSource dataSource,
        NamedParameterJdbcTemplate jdbcTemplate
) {
}
