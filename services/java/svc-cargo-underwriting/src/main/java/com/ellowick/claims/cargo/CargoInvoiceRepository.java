/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoInvoiceRepository - generated from the policy administration domain model; maintained by hand since 2010-01-26.
 */
package com.ellowick.claims.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates cargo invoice once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2000-12-10
 */
@Repository
public class CargoInvoiceRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoInvoice> MAPPER = (rs, row) -> {
        CargoInvoice entity = new CargoInvoice();
        entity.setInvoiceNo(rs.getString("INVOICE_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public CargoInvoiceRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoInvoice> findByPerilCode(String perilCode) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoInvoice> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoInvoice> findByInsuredName(String insuredName) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoInvoice> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoInvoice> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoInvoice> findByPerilCode2(String perilCode) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoInvoice> findByCargoRef(String cargoRef) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoInvoice> findByContainerCount(int containerCount) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoInvoice> findByInvoiceNo(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<CargoInvoice> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoInvoice> findByContainerCount2(int containerCount) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoInvoice> findByQuantity(int quantity) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoInvoice> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoInvoice> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoInvoice> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoInvoice> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoInvoice> findByPerilCode3(String perilCode) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoInvoice> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoInvoice> findByInsuredName2(String insuredName) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoInvoice> findByInsuredName3(String insuredName) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoInvoice> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoInvoice> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoInvoice> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoInvoice> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoInvoice> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoInvoice> findByPerilCode4(String perilCode) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoInvoice> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoInvoice> findByPerilCode5(String perilCode) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoInvoice> findByCargoRef2(String cargoRef) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoInvoice> findByInvoiceNo2(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<CargoInvoice> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoInvoice> findByInvoiceNo3(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<CargoInvoice> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoInvoice> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoInvoice> findByPerilCode6(String perilCode) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoInvoice> findByQuantity2(int quantity) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoInvoice> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoInvoice> findByQuantity3(int quantity) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoInvoice> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoInvoice> findByPriority(int priority) {
        String sql = "SELECT INVOICE_NO, CARGO_REF, RESERVE_AMOUNT, PRIORITY, LIEN_FLAG FROM ELW.CARGO_INVOICE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
