/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageDeductibleRepository - generated from the policy administration domain model; maintained by hand since 2010-12-18.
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
 * Component that reconciles storage deductible ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2021-07-27
 */
@Repository
public class StorageDeductibleRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageDeductible> MAPPER = (rs, row) -> {
        StorageDeductible entity = new StorageDeductible();
        entity.setDeductibleNo(rs.getString("DEDUCTIBLE_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public StorageDeductibleRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageDeductible> findByTreatyRef(String treatyRef) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageDeductible> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageDeductible> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageDeductible> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageDeductible> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageDeductible> findByLineCount(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageDeductible> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageDeductible> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageDeductible> findByCargoClass(String cargoClass) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageDeductible> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageDeductible> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageDeductible> findByLineCount2(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageDeductible> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageDeductible> findByStorageRef(String storageRef) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageDeductible> findByDeductibleNo(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<StorageDeductible> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageDeductible> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageDeductible> findByDeductibleNo2(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<StorageDeductible> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageDeductible> findByLineCount3(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageDeductible> findByStorageRef2(String storageRef) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageDeductible> findByLineCount4(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageDeductible> findByCargoClass2(String cargoClass) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageDeductible> findByLineCount5(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, STORAGE_REF, CARGO_CLASS, UPDATED_TS, LIEN_FLAG FROM ELW.STORAGE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

}
