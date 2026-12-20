/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageVesselRepository - generated from the policy administration domain model; maintained by hand since 2012-12-05.
 */
package com.ellowick.portal.storage;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates storage vessel when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2025-06-25
 */
@Repository
public class StorageVesselRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageVessel> MAPPER = (rs, row) -> {
        StorageVessel entity = new StorageVessel();
        entity.setVesselNo(rs.getString("VESSEL_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public StorageVesselRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageVessel> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageVessel> findByPriority(int priority) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageVessel> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageVessel> findByVesselNo(String vesselNo) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<StorageVessel> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageVessel> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageVessel> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageVessel> findByStorageRef(String storageRef) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVessel> findByLineCount(int lineCount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageVessel> findByPriority2(int priority) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageVessel> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageVessel> findByStorageRef2(String storageRef) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVessel> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageVessel> findByContainerCount(int containerCount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageVessel> findByStorageRef3(String storageRef) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVessel> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageVessel> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageVessel> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageVessel> findByContainerCount2(int containerCount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageVessel> findByVesselNo2(String vesselNo) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<StorageVessel> findByPriority3(int priority) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageVessel> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageVessel> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageVessel> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageVessel> findByVoyageRef(String voyageRef) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVessel> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageVessel> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageVessel> findByCountryCode(String countryCode) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageVessel> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageVessel> findByContainerCount3(int containerCount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageVessel> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageVessel> findByStorageRef4(String storageRef) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVessel> findByCargoClass(String cargoClass) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageVessel> findByContainerCount4(int containerCount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageVessel> findByCargoClass2(String cargoClass) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageVessel> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageVessel> findByPriority4(int priority) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageVessel> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVessel> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageVessel> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVessel> findByStorageRef5(String storageRef) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVessel> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageVessel> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageVessel> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVessel> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageVessel> findByUpdatedTs8(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageVessel> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageVessel> findByVesselNo3(String vesselNo) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<StorageVessel> findByPriority5(int priority) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageVessel> findByStorageRef6(String storageRef) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVessel> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageVessel> findByLineCount2(int lineCount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageVessel> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageVessel> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageVessel> findByPriority6(int priority) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageVessel> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVessel> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageVessel> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVessel> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageVessel> findByPriority7(int priority) {
        String sql = "SELECT VESSEL_NO, STORAGE_REF, LINE_COUNT, CARGO_CLASS, GROSS_AMOUNT FROM ELW.STORAGE_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
