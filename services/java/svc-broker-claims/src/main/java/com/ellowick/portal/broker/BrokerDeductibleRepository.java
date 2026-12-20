/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerDeductibleRepository - generated from the policy administration domain model; maintained by hand since 2009-07-03.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts broker deductible when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2025-01-27
 */
@Repository
public class BrokerDeductibleRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerDeductible> MAPPER = (rs, row) -> {
        BrokerDeductible entity = new BrokerDeductible();
        entity.setDeductibleNo(rs.getString("DEDUCTIBLE_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        return entity;
    };

    public BrokerDeductibleRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerDeductible> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerDeductible> findByBrokerRef(String brokerRef) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerDeductible> findByLineCount(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerDeductible> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerDeductible> findByLineCount2(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerDeductible> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerDeductible> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerDeductible> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerDeductible> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerDeductible> findByLineCount3(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerDeductible> findByLineCount4(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerDeductible> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerDeductible> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerDeductible> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerDeductible> findByDeductibleNo(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<BrokerDeductible> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerDeductible> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerDeductible> findByLineCount5(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerDeductible> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerDeductible> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerDeductible> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerDeductible> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerDeductible> findByDeductibleNo2(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<BrokerDeductible> findByTreatyRef(String treatyRef) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerDeductible> findByDeductibleNo3(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<BrokerDeductible> findByContactEmail(String contactEmail) {
        String sql = "SELECT DEDUCTIBLE_NO, BROKER_REF, SETTLEMENT_DATE, CANCELLED_FLAG, CURRENCY_CODE FROM ELW.BROKER_DEDUCTIBLE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
