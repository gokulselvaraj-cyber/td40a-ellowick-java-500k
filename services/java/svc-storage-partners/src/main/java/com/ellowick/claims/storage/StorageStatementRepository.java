/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageStatementRepository - generated from the policy administration domain model; maintained by hand since 1994-06-14.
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
 * Component that loads storage statement when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2001-12-12
 */
@Repository
public class StorageStatementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageStatement> MAPPER = (rs, row) -> {
        StorageStatement entity = new StorageStatement();
        entity.setStatementNo(rs.getString("STATEMENT_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public StorageStatementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageStatement> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageStatement> findByStatusCode(String statusCode) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageStatement> findByPriority(int priority) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageStatement> findByVoyageRef(String voyageRef) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageStatement> findByCreatedBy(String createdBy) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageStatement> findByStatementNo(String statementNo) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<StorageStatement> findByStatusCode2(String statusCode) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageStatement> findByPriority2(int priority) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageStatement> findByStatementNo2(String statementNo) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<StorageStatement> findByStorageRef(String storageRef) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageStatement> findByVesselName(String vesselName) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageStatement> findByVesselName2(String vesselName) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageStatement> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageStatement> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageStatement> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageStatement> findByPriority3(int priority) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageStatement> findByPriority4(int priority) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageStatement> findByStatusCode3(String statusCode) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageStatement> findByStatusCode4(String statusCode) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageStatement> findByStatementNo3(String statementNo) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<StorageStatement> findByVesselName3(String vesselName) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageStatement> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageStatement> findByPriority5(int priority) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageStatement> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageStatement> findByStorageRef2(String storageRef) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageStatement> findByStatusCode5(String statusCode) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageStatement> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageStatement> findByPriority6(int priority) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageStatement> findByVesselName4(String vesselName) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageStatement> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageStatement> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageStatement> findByInsuredName(String insuredName) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageStatement> findByStatementNo4(String statementNo) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<StorageStatement> findByVesselName5(String vesselName) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageStatement> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageStatement> findByInsuredName2(String insuredName) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageStatement> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageStatement> findByInsuredName3(String insuredName) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageStatement> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageStatement> findByInsuredName4(String insuredName) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageStatement> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageStatement> findByPriority7(int priority) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageStatement> findByPriority8(int priority) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageStatement> findByPriority9(int priority) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageStatement> findBySumInsured8(BigDecimal sumInsured) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageStatement> findByStorageRef3(String storageRef) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageStatement> findByPriority10(int priority) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageStatement> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageStatement> findByVesselName6(String vesselName) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageStatement> findByStatementNo5(String statementNo) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<StorageStatement> findByStorageRef4(String storageRef) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageStatement> findByCreatedBy2(String createdBy) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageStatement> findByPriority11(int priority) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageStatement> findByVesselName7(String vesselName) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageStatement> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageStatement> findByVesselName8(String vesselName) {
        String sql = "SELECT STATEMENT_NO, STORAGE_REF, UPDATED_TS, SETTLEMENT_DATE, SUM_INSURED FROM ELW.STORAGE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

}
