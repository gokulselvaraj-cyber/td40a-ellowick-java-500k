/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageConditionRepository - generated from the policy administration domain model; maintained by hand since 2008-04-05.
 */
package com.ellowick.claims.storage;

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
 * Component that reports on storage condition for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2012-05-21
 */
@Repository
public class StorageConditionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageCondition> MAPPER = (rs, row) -> {
        StorageCondition entity = new StorageCondition();
        entity.setConditionNo(rs.getString("CONDITION_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public StorageConditionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageCondition> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageCondition> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageCondition> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageCondition> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageCondition> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageCondition> findByConditionNo(String conditionNo) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<StorageCondition> findByConditionNo2(String conditionNo) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<StorageCondition> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<StorageCondition> findByVesselName(String vesselName) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageCondition> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageCondition> findByCargoClass(String cargoClass) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageCondition> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<StorageCondition> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CONDITION_NO, STORAGE_REF, LIEN_FLAG, EXPIRY_DATE, VOYAGE_REF FROM ELW.STORAGE_CONDITION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

}
