/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectClauseRepository - generated from the policy administration domain model; maintained by hand since 2007-11-20.
 */
package com.ellowick.claims.project;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches project clause ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2002-03-06
 */
@Repository
public class ProjectClauseRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectClause> MAPPER = (rs, row) -> {
        ProjectClause entity = new ProjectClause();
        entity.setClauseNo(rs.getString("CLAUSE_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public ProjectClauseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectClause> findByProjectRef(String projectRef) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectClause> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectClause> findByPriority(int priority) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectClause> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectClause> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectClause> findByPriority2(int priority) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectClause> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectClause> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectClause> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectClause> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectClause> findByProjectRef2(String projectRef) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectClause> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectClause> findByCreatedBy(String createdBy) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectClause> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectClause> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectClause> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectClause> findByPriority3(int priority) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectClause> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectClause> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectClause> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CLAUSE_NO, PROJECT_REF, GROSS_WEIGHT_KG, EXPIRY_DATE, CURRENCY_CODE FROM ELW.PROJECT_CLAUSE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
