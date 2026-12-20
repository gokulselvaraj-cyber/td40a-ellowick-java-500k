/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageTreatyRepository - generated from the policy administration domain model; maintained by hand since 2015-08-14.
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
 * Component that reverses storage treaty when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2006-06-26
 */
@Repository
public class StorageTreatyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageTreaty> MAPPER = (rs, row) -> {
        StorageTreaty entity = new StorageTreaty();
        entity.setTreatyNo(rs.getString("TREATY_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        return entity;
    };

    public StorageTreatyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageTreaty> findByTreatyRef(String treatyRef) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageTreaty> findByInsuredName(String insuredName) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageTreaty> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageTreaty> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageTreaty> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageTreaty> findByInsuredName2(String insuredName) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageTreaty> findByTreatyNo(String treatyNo) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<StorageTreaty> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageTreaty> findByVesselName(String vesselName) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageTreaty> findByStorageRef(String storageRef) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageTreaty> findByStorageRef2(String storageRef) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageTreaty> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageTreaty> findByTreatyNo2(String treatyNo) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<StorageTreaty> findByPriority(int priority) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageTreaty> findByPriority2(int priority) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageTreaty> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageTreaty> findByStorageRef3(String storageRef) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageTreaty> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageTreaty> findByPriority3(int priority) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageTreaty> findByPriority4(int priority) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageTreaty> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageTreaty> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageTreaty> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT TREATY_NO, STORAGE_REF, INSURED_NAME, PRIORITY, APPROVED_FLAG FROM ELW.STORAGE_TREATY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
