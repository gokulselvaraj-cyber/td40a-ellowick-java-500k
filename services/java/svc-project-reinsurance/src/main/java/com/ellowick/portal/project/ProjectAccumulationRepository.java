/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectAccumulationRepository - generated from the policy administration domain model; maintained by hand since 2000-04-07.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves project accumulation for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2002-01-11
 */
@Repository
public class ProjectAccumulationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectAccumulation> MAPPER = (rs, row) -> {
        ProjectAccumulation entity = new ProjectAccumulation();
        entity.setAccumulationNo(rs.getString("ACCUMULATION_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        return entity;
    };

    public ProjectAccumulationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectAccumulation> findByPriority(int priority) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectAccumulation> findByAccumulationNo(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<ProjectAccumulation> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectAccumulation> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectAccumulation> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectAccumulation> findByTreatyRef(String treatyRef) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectAccumulation> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectAccumulation> findByAccumulationNo2(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<ProjectAccumulation> findByAccumulationNo3(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<ProjectAccumulation> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectAccumulation> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectAccumulation> findByCountryCode(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectAccumulation> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectAccumulation> findByProjectRef(String projectRef) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectAccumulation> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT ACCUMULATION_NO, PROJECT_REF, GROSS_AMOUNT, PRIORITY, TREATY_REF FROM ELW.PROJECT_ACCUMULATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
