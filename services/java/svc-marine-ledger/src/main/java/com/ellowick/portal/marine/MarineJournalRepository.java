/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineJournalRepository - generated from the policy administration domain model; maintained by hand since 2001-10-01.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts marine journal for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2020-02-21
 */
@Repository
public class MarineJournalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineJournal> MAPPER = (rs, row) -> {
        MarineJournal entity = new MarineJournal();
        entity.setJournalNo(rs.getString("JOURNAL_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public MarineJournalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineJournal> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineJournal> findByMarineRef(String marineRef) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineJournal> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineJournal> findByCountryCode(String countryCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineJournal> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineJournal> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineJournal> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineJournal> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineJournal> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineJournal> findByStatusCode(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByCountryCode2(String countryCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineJournal> findByStatusCode2(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByCountryCode3(String countryCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineJournal> findByJournalNo(String journalNo) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<MarineJournal> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineJournal> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineJournal> findByStatusCode3(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineJournal> findByStatusCode4(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineJournal> findByStatusCode5(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineJournal> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineJournal> findByStatusCode6(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByJournalNo2(String journalNo) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<MarineJournal> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineJournal> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineJournal> findByStatusCode7(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByStatusCode8(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineJournal> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineJournal> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineJournal> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineJournal> findByJournalNo3(String journalNo) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<MarineJournal> findByCountryCode4(String countryCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineJournal> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineJournal> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineJournal> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineJournal> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineJournal> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineJournal> findByStatusCode9(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByMarineRef2(String marineRef) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineJournal> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineJournal> findByTaxAmount7(BigDecimal taxAmount) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineJournal> findByTaxAmount8(BigDecimal taxAmount) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineJournal> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineJournal> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineJournal> findByCreatedTs8(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineJournal> findByApprovedFlag8(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineJournal> findByStatusCode10(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByTaxAmount9(BigDecimal taxAmount) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineJournal> findByStatusCode11(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineJournal> findByStatusCode12(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineJournal> findByJournalNo4(String journalNo) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<MarineJournal> findByCreatedTs9(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineJournal> findByCountryCode5(String countryCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineJournal> findByMarineRef3(String marineRef) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineJournal> findByStatusCode13(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByApprovedFlag9(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineJournal> findByStatusCode14(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByJournalNo5(String journalNo) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<MarineJournal> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineJournal> findByApprovedFlag10(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineJournal> findByCreatedTs10(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineJournal> findByStatusCode15(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByApprovedFlag11(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineJournal> findByStatusCode16(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByStatusCode17(String statusCode) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineJournal> findByCreatedTs11(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, MARINE_REF, COUNTRY_CODE, CREATED_TS, TAX_AMOUNT FROM ELW.MARINE_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

}
