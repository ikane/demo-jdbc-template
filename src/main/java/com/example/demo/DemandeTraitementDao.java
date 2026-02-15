package com.example.demo;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class DemandeTraitementDao {

    private final JdbcTemplate jdbcTemplate;

    public DemandeTraitementDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Long nextId() {
        return jdbcTemplate.queryForObject(
            "VALUES NEXT VALUE FOR TEST.SEQ_DEMANDETRAITEMENT",
            Long.class
        );
    }

    public void insert(Long id, String correlationId, String statut) {
        jdbcTemplate.update(
            "INSERT INTO TEST.DEMANDETRAITEMENT (ID, CORRELATION_ID, STATUT) VALUES (?, ?, ?)",
            id, correlationId, statut
        );
    }

    public void insert2(String correlationId, String statut) {
        SimpleJdbcInsert insert = new SimpleJdbcInsert(jdbcTemplate)
                .withTableName("TEST.DEMANDETRAITEMENT")
                .usingColumns("ID", "CORRELATION_ID", "STATUT");

        Map<String, Object> params = new HashMap<>();
        params.put("ID", jdbcTemplate.queryForObject(
                "VALUES NEXT VALUE FOR TEST.SEQ_DEMANDETRAITEMENT",
                Long.class));
        params.put("CORRELATION_ID", correlationId);
        params.put("STATUT", statut);

        insert.execute(params);
    }



    public List<Map<String, Object>> findAll() {
        return jdbcTemplate.queryForList(
            "SELECT * FROM TEST.DEMANDETRAITEMENT ORDER BY ID"
        );
    }
}
