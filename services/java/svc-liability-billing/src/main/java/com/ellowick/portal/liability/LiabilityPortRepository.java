/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityPortRepository - generated from the policy administration domain model; maintained by hand since 2009-06-04.
 */
package com.ellowick.portal.liability;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts liability port so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2014-06-07
 */
@Repository
public class LiabilityPortRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityPort> MAPPER = (rs, row) -> {
        LiabilityPort entity = new LiabilityPort();
        entity.setPortNo(rs.getString("PORT_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public LiabilityPortRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityPort> findByQuantity(int quantity) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityPort> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityPort> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPort> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityPort> findByCreatedBy(String createdBy) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityPort> findByInsuredName(String insuredName) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityPort> findByQuantity2(int quantity) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityPort> findByPortNo(String portNo) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<LiabilityPort> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPort> findByInsuredName2(String insuredName) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityPort> findByPortNo2(String portNo) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<LiabilityPort> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPort> findByPerilCode(String perilCode) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityPort> findByPerilCode2(String perilCode) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityPort> findByVoyageRef(String voyageRef) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityPort> findByQuantity3(int quantity) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityPort> findByQuantity4(int quantity) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityPort> findByPortNo3(String portNo) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<LiabilityPort> findByPortNo4(String portNo) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<LiabilityPort> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPort> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityPort> findByQuantity5(int quantity) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityPort> findByLineCount(int lineCount) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityPort> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT PORT_NO, LIABILITY_REF, CREATED_TS, QUANTITY, EFFECTIVE_DATE FROM ELW.LIABILITY_PORT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

}
