/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullInvoiceRepository - generated from the policy administration domain model; maintained by hand since 2007-08-28.
 */
package com.ellowick.claims.hull;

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
 * Component that recalculates hull invoice for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2024-07-06
 */
@Repository
public class HullInvoiceRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullInvoice> MAPPER = (rs, row) -> {
        HullInvoice entity = new HullInvoice();
        entity.setInvoiceNo(rs.getString("INVOICE_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public HullInvoiceRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullInvoice> findByHullRef(String hullRef) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullInvoice> findByInvoiceNo(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<HullInvoice> findByInvoiceNo2(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<HullInvoice> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullInvoice> findByHullRef2(String hullRef) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullInvoice> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullInvoice> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullInvoice> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullInvoice> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullInvoice> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullInvoice> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullInvoice> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullInvoice> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullInvoice> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullInvoice> findByInvoiceNo3(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<HullInvoice> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullInvoice> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullInvoice> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullInvoice> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullInvoice> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullInvoice> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullInvoice> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullInvoice> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullInvoice> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullInvoice> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, HULL_REF, APPROVED_FLAG, NET_AMOUNT, PORT_OF_DISCHARGE FROM ELW.HULL_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
