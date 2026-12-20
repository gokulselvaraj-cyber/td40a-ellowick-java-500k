/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandInvoiceRepository - generated from the policy administration domain model; maintained by hand since 2025-03-08.
 */
package com.ellowick.claims.inland;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses inland invoice for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2006-08-05
 */
@Repository
public class InlandInvoiceRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandInvoice> MAPPER = (rs, row) -> {
        InlandInvoice entity = new InlandInvoice();
        entity.setInvoiceNo(rs.getString("INVOICE_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public InlandInvoiceRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandInvoice> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandInvoice> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandInvoice> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInvoice> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInvoice> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInvoice> findByInsuredName(String insuredName) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandInvoice> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInvoice> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInvoice> findByInlandRef(String inlandRef) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInvoice> findByQuantity(int quantity) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandInvoice> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInvoice> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInvoice> findByInvoiceNo(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<InlandInvoice> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInvoice> findByQuantity2(int quantity) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandInvoice> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInvoice> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInvoice> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInvoice> findByInsuredName2(String insuredName) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandInvoice> findByInvoiceNo2(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<InlandInvoice> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInvoice> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInvoice> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandInvoice> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInvoice> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInvoice> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInvoice> findByInvoiceNo3(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<InlandInvoice> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInvoice> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandInvoice> findByQuantity3(int quantity) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandInvoice> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInvoice> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInvoice> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandInvoice> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInvoice> findByInvoiceNo4(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<InlandInvoice> findByInsuredName3(String insuredName) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandInvoice> findByQuantity4(int quantity) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandInvoice> findByUpdatedTs8(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInvoice> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandInvoice> findByUpdatedTs9(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInvoice> findByInsuredName4(String insuredName) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandInvoice> findByInvoiceNo5(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<InlandInvoice> findByUpdatedTs10(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInvoice> findByInsuredName5(String insuredName) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandInvoice> findByQuantity5(int quantity) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandInvoice> findByInsuredName6(String insuredName) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandInvoice> findByQuantity6(int quantity) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandInvoice> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInvoice> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandInvoice> findByInvoiceNo6(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<InlandInvoice> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInvoice> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandInvoice> findByInlandRef2(String inlandRef) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInvoice> findByCreatedTs8(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInvoice> findByQuantity7(int quantity) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandInvoice> findByQuantity8(int quantity) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandInvoice> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInvoice> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInvoice> findByInlandRef3(String inlandRef) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInvoice> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInvoice> findByGrossAmount9(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandInvoice> findByNetAmount8(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInvoice> findByInsuredName7(String insuredName) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandInvoice> findByGrossAmount10(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandInvoice> findByInlandRef4(String inlandRef) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInvoice> findByQuantity9(int quantity) {
        String sql = "SELECT INVOICE_NO, INLAND_REF, CREATED_TS, NET_AMOUNT, GROSS_AMOUNT FROM ELW.INLAND_INVOICE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
