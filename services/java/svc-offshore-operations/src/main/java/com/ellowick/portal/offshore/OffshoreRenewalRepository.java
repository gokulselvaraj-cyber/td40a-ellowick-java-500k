/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreRenewalRepository - generated from the policy administration domain model; maintained by hand since 2010-12-09.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates offshore renewal for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2010-06-19
 */
@Repository
public class OffshoreRenewalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreRenewal> MAPPER = (rs, row) -> {
        OffshoreRenewal entity = new OffshoreRenewal();
        entity.setRenewalNo(rs.getString("RENEWAL_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public OffshoreRenewalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreRenewal> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreRenewal> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreRenewal> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreRenewal> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreRenewal> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreRenewal> findByCreatedBy(String createdBy) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreRenewal> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreRenewal> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreRenewal> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreRenewal> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreRenewal> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreRenewal> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreRenewal> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreRenewal> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreRenewal> findByPriority(int priority) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRenewal> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreRenewal> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreRenewal> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreRenewal> findByRenewalNo(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<OffshoreRenewal> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreRenewal> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreRenewal> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreRenewal> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreRenewal> findByLineCount(int lineCount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreRenewal> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreRenewal> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreRenewal> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreRenewal> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreRenewal> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreRenewal> findByCreatedBy2(String createdBy) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreRenewal> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreRenewal> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreRenewal> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreRenewal> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreRenewal> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreRenewal> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreRenewal> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreRenewal> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreRenewal> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreRenewal> findByCreatedBy3(String createdBy) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreRenewal> findByRenewalNo2(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<OffshoreRenewal> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreRenewal> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreRenewal> findByOffshoreRef6(String offshoreRef) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreRenewal> findByExpiryDate8(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreRenewal> findByRenewalNo3(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<OffshoreRenewal> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreRenewal> findByPriority2(int priority) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRenewal> findByRenewalNo4(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<OffshoreRenewal> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreRenewal> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreRenewal> findByLineCount2(int lineCount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreRenewal> findByPriority3(int priority) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRenewal> findByExpiryDate9(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreRenewal> findByRenewalNo5(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<OffshoreRenewal> findByPriority4(int priority) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRenewal> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreRenewal> findByRenewalNo6(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<OffshoreRenewal> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreRenewal> findByPriority5(int priority) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRenewal> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreRenewal> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreRenewal> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreRenewal> findByEffectiveDate8(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreRenewal> findByExpiryDate10(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreRenewal> findByCreatedBy4(String createdBy) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreRenewal> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreRenewal> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreRenewal> findByEffectiveDate9(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, OFFSHORE_REF, PRIORITY, CREATED_BY, SUM_INSURED FROM ELW.OFFSHORE_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

}
