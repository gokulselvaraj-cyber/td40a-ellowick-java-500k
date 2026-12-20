/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandCoverageRepository - generated from the policy administration domain model; maintained by hand since 2011-12-08.
 */
package com.ellowick.claims.inland;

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
 * Component that screens inland coverage once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2011-02-14
 */
@Repository
public class InlandCoverageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandCoverage> MAPPER = (rs, row) -> {
        InlandCoverage entity = new InlandCoverage();
        entity.setCoverageNo(rs.getString("COVERAGE_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public InlandCoverageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandCoverage> findByVesselName(String vesselName) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandCoverage> findByInlandRef(String inlandRef) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCoverage> findByInsuredName(String insuredName) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandCoverage> findByCoverageNo(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<InlandCoverage> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandCoverage> findByCoverageNo2(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<InlandCoverage> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandCoverage> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandCoverage> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandCoverage> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandCoverage> findByCreatedBy(String createdBy) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandCoverage> findByCoverageNo3(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<InlandCoverage> findByPriority(int priority) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandCoverage> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandCoverage> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandCoverage> findByCreatedBy2(String createdBy) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandCoverage> findByInlandRef2(String inlandRef) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCoverage> findByPerilCode(String perilCode) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandCoverage> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandCoverage> findByPerilCode2(String perilCode) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandCoverage> findByPriority2(int priority) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandCoverage> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandCoverage> findByPerilCode3(String perilCode) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandCoverage> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandCoverage> findByCreatedBy3(String createdBy) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandCoverage> findByPriority3(int priority) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandCoverage> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandCoverage> findByCreatedBy4(String createdBy) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandCoverage> findByCoverageNo4(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<InlandCoverage> findByTaxAmount7(BigDecimal taxAmount) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandCoverage> findByTaxAmount8(BigDecimal taxAmount) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandCoverage> findByPriority4(int priority) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandCoverage> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandCoverage> findByCoverageNo5(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<InlandCoverage> findByCreatedBy5(String createdBy) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandCoverage> findByCoverageNo6(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<InlandCoverage> findByPerilCode4(String perilCode) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandCoverage> findByCoverageNo7(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<InlandCoverage> findByInlandRef3(String inlandRef) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCoverage> findByPriority5(int priority) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandCoverage> findByCoverageNo8(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<InlandCoverage> findByInsuredName2(String insuredName) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandCoverage> findByPerilCode5(String perilCode) {
        String sql = "SELECT COVERAGE_NO, INLAND_REF, EXPIRY_DATE, SETTLEMENT_DATE, UPDATED_TS FROM ELW.INLAND_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
