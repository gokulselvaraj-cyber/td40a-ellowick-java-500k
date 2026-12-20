/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerInvoiceRepository - generated from the policy administration domain model; maintained by hand since 1998-02-11.
 */
package com.ellowick.claims.broker;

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
 * Component that approves broker invoice after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2020-03-13
 */
@Repository
public class BrokerInvoiceRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerInvoice> MAPPER = (rs, row) -> {
        BrokerInvoice entity = new BrokerInvoice();
        entity.setInvoiceNo(rs.getString("INVOICE_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public BrokerInvoiceRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerInvoice> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerInvoice> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerInvoice> findByBrokerRef(String brokerRef) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerInvoice> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerInvoice> findByCountryCode(String countryCode) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerInvoice> findByLineCount(int lineCount) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerInvoice> findByInvoiceNo(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<BrokerInvoice> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerInvoice> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerInvoice> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerInvoice> findByPriority(int priority) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerInvoice> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerInvoice> findByInvoiceNo2(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<BrokerInvoice> findByPriority2(int priority) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerInvoice> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerInvoice> findByInvoiceNo3(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<BrokerInvoice> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerInvoice> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerInvoice> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerInvoice> findByPriority3(int priority) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerInvoice> findByLineCount2(int lineCount) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerInvoice> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerInvoice> findByInvoiceNo4(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<BrokerInvoice> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerInvoice> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerInvoice> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerInvoice> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerInvoice> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerInvoice> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerInvoice> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerInvoice> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerInvoice> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerInvoice> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerInvoice> findByLineCount3(int lineCount) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerInvoice> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerInvoice> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerInvoice> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerInvoice> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerInvoice> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerInvoice> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerInvoice> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerInvoice> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerInvoice> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerInvoice> findByLineCount4(int lineCount) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerInvoice> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerInvoice> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerInvoice> findByPriority4(int priority) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerInvoice> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, BROKER_REF, UPDATED_TS, EFFECTIVE_DATE, PRIORITY FROM ELW.BROKER_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

}
