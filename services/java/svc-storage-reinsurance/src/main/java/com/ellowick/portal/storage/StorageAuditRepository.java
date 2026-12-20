/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageAuditRepository - generated from the policy administration domain model; maintained by hand since 2019-03-04.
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
 * Component that loads storage audit so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2006-04-20
 */
@Repository
public class StorageAuditRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageAudit> MAPPER = (rs, row) -> {
        StorageAudit entity = new StorageAudit();
        entity.setAuditNo(rs.getString("AUDIT_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public StorageAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageAudit> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAudit> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAudit> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageAudit> findByAuditNo(String auditNo) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<StorageAudit> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageAudit> findByBrokerRef(String brokerRef) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageAudit> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageAudit> findByContactEmail(String contactEmail) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageAudit> findByCreatedBy(String createdBy) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageAudit> findByStorageRef(String storageRef) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAudit> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAudit> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageAudit> findByPerilCode(String perilCode) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageAudit> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageAudit> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageAudit> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageAudit> findByCreatedBy2(String createdBy) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageAudit> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageAudit> findByAuditNo2(String auditNo) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<StorageAudit> findByCargoClass(String cargoClass) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageAudit> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageAudit> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAudit> findByAuditNo3(String auditNo) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<StorageAudit> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageAudit> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageAudit> findByContactEmail2(String contactEmail) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageAudit> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageAudit> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageAudit> findByAuditNo4(String auditNo) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<StorageAudit> findByCargoClass2(String cargoClass) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageAudit> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageAudit> findByContactEmail3(String contactEmail) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageAudit> findByStorageRef2(String storageRef) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAudit> findByPerilCode2(String perilCode) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageAudit> findByPerilCode3(String perilCode) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageAudit> findByStorageRef3(String storageRef) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAudit> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageAudit> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageAudit> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageAudit> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAudit> findByCreatedBy3(String createdBy) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageAudit> findByCreatedBy4(String createdBy) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageAudit> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageAudit> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageAudit> findByCreatedBy5(String createdBy) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageAudit> findByCargoClass3(String cargoClass) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageAudit> findByCargoClass4(String cargoClass) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageAudit> findByPerilCode4(String perilCode) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageAudit> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageAudit> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAudit> findByContactEmail4(String contactEmail) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageAudit> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageAudit> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageAudit> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageAudit> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAudit> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageAudit> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageAudit> findByPerilCode5(String perilCode) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageAudit> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageAudit> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageAudit> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT AUDIT_NO, STORAGE_REF, NET_AMOUNT, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_AUDIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
