/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandAuditRepository - generated from the policy administration domain model; maintained by hand since 1996-08-14.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates inland audit for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2025-04-16
 */
@Repository
public class InlandAuditRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandAudit> MAPPER = (rs, row) -> {
        InlandAudit entity = new InlandAudit();
        entity.setAuditNo(rs.getString("AUDIT_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public InlandAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandAudit> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandAudit> findByCountryCode(String countryCode) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandAudit> findByCountryCode2(String countryCode) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandAudit> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandAudit> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandAudit> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandAudit> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAudit> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandAudit> findByQuantity(int quantity) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandAudit> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAudit> findByInsuredName(String insuredName) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandAudit> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAudit> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAudit> findByQuantity2(int quantity) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandAudit> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAudit> findByCountryCode3(String countryCode) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandAudit> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAudit> findByAuditNo(String auditNo) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<InlandAudit> findByCountryCode4(String countryCode) {
        String sql = "SELECT AUDIT_NO, INLAND_REF, TAX_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.INLAND_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
