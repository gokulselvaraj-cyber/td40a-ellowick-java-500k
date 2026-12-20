/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageReconciliationRepository - generated from the policy administration domain model; maintained by hand since 1998-06-14.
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
 * Component that extracts storage reconciliation for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2011-11-10
 */
@Repository
public class StorageReconciliationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageReconciliation> MAPPER = (rs, row) -> {
        StorageReconciliation entity = new StorageReconciliation();
        entity.setReconciliationNo(rs.getString("RECONCILIATION_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public StorageReconciliationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageReconciliation> findByQuantity(int quantity) {
        String sql = "SELECT RECONCILIATION_NO, STORAGE_REF, COUNTRY_CODE, QUANTITY, GROSS_AMOUNT FROM ELW.STORAGE_RECONCILIATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageReconciliation> findByReconciliationNo(String reconciliationNo) {
        String sql = "SELECT RECONCILIATION_NO, STORAGE_REF, COUNTRY_CODE, QUANTITY, GROSS_AMOUNT FROM ELW.STORAGE_RECONCILIATION WHERE RECONCILIATION_NO = ?";
        return jdbc.query(sql, MAPPER, reconciliationNo);
    }

    public List<StorageReconciliation> findByPriority(int priority) {
        String sql = "SELECT RECONCILIATION_NO, STORAGE_REF, COUNTRY_CODE, QUANTITY, GROSS_AMOUNT FROM ELW.STORAGE_RECONCILIATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageReconciliation> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RECONCILIATION_NO, STORAGE_REF, COUNTRY_CODE, QUANTITY, GROSS_AMOUNT FROM ELW.STORAGE_RECONCILIATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageReconciliation> findByStorageRef(String storageRef) {
        String sql = "SELECT RECONCILIATION_NO, STORAGE_REF, COUNTRY_CODE, QUANTITY, GROSS_AMOUNT FROM ELW.STORAGE_RECONCILIATION WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReconciliation> findByReconciliationNo2(String reconciliationNo) {
        String sql = "SELECT RECONCILIATION_NO, STORAGE_REF, COUNTRY_CODE, QUANTITY, GROSS_AMOUNT FROM ELW.STORAGE_RECONCILIATION WHERE RECONCILIATION_NO = ?";
        return jdbc.query(sql, MAPPER, reconciliationNo);
    }

    public List<StorageReconciliation> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT RECONCILIATION_NO, STORAGE_REF, COUNTRY_CODE, QUANTITY, GROSS_AMOUNT FROM ELW.STORAGE_RECONCILIATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageReconciliation> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT RECONCILIATION_NO, STORAGE_REF, COUNTRY_CODE, QUANTITY, GROSS_AMOUNT FROM ELW.STORAGE_RECONCILIATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageReconciliation> findByQuantity2(int quantity) {
        String sql = "SELECT RECONCILIATION_NO, STORAGE_REF, COUNTRY_CODE, QUANTITY, GROSS_AMOUNT FROM ELW.STORAGE_RECONCILIATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageReconciliation> findByReconciliationNo3(String reconciliationNo) {
        String sql = "SELECT RECONCILIATION_NO, STORAGE_REF, COUNTRY_CODE, QUANTITY, GROSS_AMOUNT FROM ELW.STORAGE_RECONCILIATION WHERE RECONCILIATION_NO = ?";
        return jdbc.query(sql, MAPPER, reconciliationNo);
    }

    public List<StorageReconciliation> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RECONCILIATION_NO, STORAGE_REF, COUNTRY_CODE, QUANTITY, GROSS_AMOUNT FROM ELW.STORAGE_RECONCILIATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
