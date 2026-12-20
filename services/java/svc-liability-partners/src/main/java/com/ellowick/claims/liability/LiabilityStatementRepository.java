/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityStatementRepository - generated from the policy administration domain model; maintained by hand since 2015-01-01.
 */
package com.ellowick.claims.liability;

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
 * Component that posts liability statement for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 1994-11-01
 */
@Repository
public class LiabilityStatementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityStatement> MAPPER = (rs, row) -> {
        LiabilityStatement entity = new LiabilityStatement();
        entity.setStatementNo(rs.getString("STATEMENT_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public LiabilityStatementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityStatement> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityStatement> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityStatement> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityStatement> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityStatement> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityStatement> findByStatementNo(String statementNo) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<LiabilityStatement> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityStatement> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityStatement> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityStatement> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityStatement> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityStatement> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityStatement> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityStatement> findByStatementNo2(String statementNo) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<LiabilityStatement> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityStatement> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityStatement> findByStatementNo3(String statementNo) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<LiabilityStatement> findByStatementNo4(String statementNo) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<LiabilityStatement> findByStatementNo5(String statementNo) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<LiabilityStatement> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityStatement> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityStatement> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityStatement> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityStatement> findByContactEmail(String contactEmail) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityStatement> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityStatement> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityStatement> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityStatement> findByContactEmail2(String contactEmail) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityStatement> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityStatement> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityStatement> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityStatement> findByTreatyRef(String treatyRef) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityStatement> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityStatement> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityStatement> findByCreatedTs8(Instant createdTs) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityStatement> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityStatement> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityStatement> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT STATEMENT_NO, LIABILITY_REF, EFFECTIVE_DATE, RATE_PCT, SUM_INSURED FROM ELW.LIABILITY_STATEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

}
