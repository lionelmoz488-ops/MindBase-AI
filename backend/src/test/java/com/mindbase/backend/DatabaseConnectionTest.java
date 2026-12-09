package com.mindbase.backend;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class DatabaseConnectionTest {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void testConnection() {
        String database = jdbcTemplate.queryForObject("SELECT DATABASE()", String.class);
        assertEquals("mindbase_ai", database);
        System.out.println("Connected to database: " + database);
    }
}
