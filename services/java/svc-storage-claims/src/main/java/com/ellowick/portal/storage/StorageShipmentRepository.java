/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageShipmentRepository - generated from the policy administration domain model; maintained by hand since 2002-10-18.
 */
package com.ellowick.portal.storage;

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
 * Component that screens storage shipment for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2015-10-13
 */
@Repository
public class StorageShipmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageShipment> MAPPER = (rs, row) -> {
        StorageShipment entity = new StorageShipment();
        entity.setShipmentNo(rs.getString("SHIPMENT_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public StorageShipmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageShipment> findByShipmentNo(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<StorageShipment> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageShipment> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageShipment> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageShipment> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageShipment> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageShipment> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageShipment> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageShipment> findByShipmentNo2(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<StorageShipment> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageShipment> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageShipment> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageShipment> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageShipment> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageShipment> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageShipment> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageShipment> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageShipment> findByShipmentNo3(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<StorageShipment> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageShipment> findByCountryCode(String countryCode) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageShipment> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageShipment> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageShipment> findByShipmentNo4(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<StorageShipment> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageShipment> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageShipment> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageShipment> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageShipment> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageShipment> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageShipment> findByStorageRef(String storageRef) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageShipment> findByShipmentNo5(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<StorageShipment> findByStorageRef2(String storageRef) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageShipment> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageShipment> findByStorageRef3(String storageRef) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageShipment> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageShipment> findByShipmentNo6(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<StorageShipment> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageShipment> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageShipment> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageShipment> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageShipment> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageShipment> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageShipment> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageShipment> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageShipment> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, STORAGE_REF, SUM_INSURED, UPDATED_TS, RESERVE_AMOUNT FROM ELW.STORAGE_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

}
