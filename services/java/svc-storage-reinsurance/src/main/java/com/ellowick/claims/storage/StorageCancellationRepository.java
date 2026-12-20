/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageCancellationRepository - generated from the policy administration domain model; maintained by hand since 2010-02-19.
 */
package com.ellowick.claims.storage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives storage cancellation before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 1995-12-04
 */
@Repository
public class StorageCancellationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageCancellation> MAPPER = (rs, row) -> {
        StorageCancellation entity = new StorageCancellation();
        entity.setCancellationNo(rs.getString("CANCELLATION_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public StorageCancellationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageCancellation> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageCancellation> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageCancellation> findByPerilCode(String perilCode) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageCancellation> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageCancellation> findByCreatedBy(String createdBy) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCancellation> findByVesselName(String vesselName) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageCancellation> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageCancellation> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCancellation> findByContactEmail(String contactEmail) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCancellation> findByCreatedBy3(String createdBy) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCancellation> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageCancellation> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageCancellation> findByQuantity(int quantity) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageCancellation> findByCreatedBy4(String createdBy) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCancellation> findByQuantity2(int quantity) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageCancellation> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageCancellation> findByPriority(int priority) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageCancellation> findByCancellationNo(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<StorageCancellation> findByPriority2(int priority) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageCancellation> findByVesselName2(String vesselName) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageCancellation> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageCancellation> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageCancellation> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageCancellation> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageCancellation> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageCancellation> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCancellation> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageCancellation> findByCreatedBy5(String createdBy) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCancellation> findByPerilCode2(String perilCode) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageCancellation> findByQuantity3(int quantity) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageCancellation> findByPerilCode3(String perilCode) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageCancellation> findByQuantity4(int quantity) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageCancellation> findByVesselName3(String vesselName) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageCancellation> findByCancellationNo2(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<StorageCancellation> findByQuantity5(int quantity) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageCancellation> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageCancellation> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageCancellation> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCancellation> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCancellation> findByCreatedBy6(String createdBy) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCancellation> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageCancellation> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageCancellation> findByCancellationNo3(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<StorageCancellation> findByPerilCode4(String perilCode) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageCancellation> findByQuantity6(int quantity) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageCancellation> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageCancellation> findByQuantity7(int quantity) {
        String sql = "SELECT CANCELLATION_NO, STORAGE_REF, PRIORITY, TAX_AMOUNT, VESSEL_NAME FROM ELW.STORAGE_CANCELLATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
