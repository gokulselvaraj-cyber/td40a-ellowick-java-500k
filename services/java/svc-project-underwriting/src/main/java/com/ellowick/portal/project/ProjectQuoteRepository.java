/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectQuoteRepository - generated from the policy administration domain model; maintained by hand since 2017-11-19.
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
 * Component that allocates project quote for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2015-12-12
 */
@Repository
public class ProjectQuoteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectQuote> MAPPER = (rs, row) -> {
        ProjectQuote entity = new ProjectQuote();
        entity.setQuoteNo(rs.getString("QUOTE_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public ProjectQuoteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectQuote> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectQuote> findByVesselName(String vesselName) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectQuote> findByCreatedBy(String createdBy) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectQuote> findByVesselName2(String vesselName) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectQuote> findByPriority(int priority) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectQuote> findByRemarks(String remarks) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectQuote> findByRemarks2(String remarks) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectQuote> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectQuote> findByRemarks3(String remarks) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectQuote> findByVesselName3(String vesselName) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectQuote> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectQuote> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectQuote> findByRemarks4(String remarks) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectQuote> findByQuantity(int quantity) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectQuote> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectQuote> findByQuantity2(int quantity) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectQuote> findByVesselName4(String vesselName) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectQuote> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectQuote> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectQuote> findByQuantity3(int quantity) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectQuote> findByCreatedBy2(String createdBy) {
        String sql = "SELECT QUOTE_NO, PROJECT_REF, TAX_AMOUNT, VESSEL_NAME, CARGO_CLASS FROM ELW.PROJECT_QUOTE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
