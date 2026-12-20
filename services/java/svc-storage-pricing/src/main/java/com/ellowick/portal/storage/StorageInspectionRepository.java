/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageInspectionRepository - generated from the policy administration domain model; maintained by hand since 2010-08-28.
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
 * Component that allocates storage inspection ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 1999-02-24
 */
@Repository
public class StorageInspectionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageInspection> MAPPER = (rs, row) -> {
        StorageInspection entity = new StorageInspection();
        entity.setInspectionNo(rs.getString("INSPECTION_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setRemarks(rs.getString("REMARKS"));
        return entity;
    };

    public StorageInspectionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageInspection> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageInspection> findByVesselName(String vesselName) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageInspection> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageInspection> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageInspection> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageInspection> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageInspection> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageInspection> findByStorageRef(String storageRef) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageInspection> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageInspection> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageInspection> findByTreatyRef(String treatyRef) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageInspection> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageInspection> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageInspection> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageInspection> findByCargoClass(String cargoClass) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageInspection> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageInspection> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageInspection> findByVesselName2(String vesselName) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageInspection> findByInspectionNo(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<StorageInspection> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageInspection> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageInspection> findByCargoClass2(String cargoClass) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageInspection> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageInspection> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageInspection> findByRemarks(String remarks) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageInspection> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageInspection> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageInspection> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageInspection> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageInspection> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageInspection> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageInspection> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageInspection> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageInspection> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, STORAGE_REF, VESSEL_NAME, SUM_INSURED, REMARKS FROM ELW.STORAGE_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

}
