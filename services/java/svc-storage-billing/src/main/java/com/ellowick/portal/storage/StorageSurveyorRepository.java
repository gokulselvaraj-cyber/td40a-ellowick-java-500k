/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageSurveyorRepository - generated from the policy administration domain model; maintained by hand since 2008-10-04.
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
 * Component that posts storage surveyor for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2007-07-26
 */
@Repository
public class StorageSurveyorRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageSurveyor> MAPPER = (rs, row) -> {
        StorageSurveyor entity = new StorageSurveyor();
        entity.setSurveyorNo(rs.getString("SURVEYOR_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public StorageSurveyorRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageSurveyor> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageSurveyor> findByStorageRef(String storageRef) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageSurveyor> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageSurveyor> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageSurveyor> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageSurveyor> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageSurveyor> findByStorageRef2(String storageRef) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageSurveyor> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageSurveyor> findByStorageRef3(String storageRef) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageSurveyor> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageSurveyor> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageSurveyor> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageSurveyor> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageSurveyor> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageSurveyor> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageSurveyor> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageSurveyor> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageSurveyor> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageSurveyor> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageSurveyor> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageSurveyor> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageSurveyor> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageSurveyor> findBySurveyorNo(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<StorageSurveyor> findByContainerCount(int containerCount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageSurveyor> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageSurveyor> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageSurveyor> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageSurveyor> findByContainerCount2(int containerCount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageSurveyor> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageSurveyor> findBySurveyorNo2(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<StorageSurveyor> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageSurveyor> findByCountryCode(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageSurveyor> findBySurveyorNo3(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<StorageSurveyor> findByCountryCode2(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageSurveyor> findByStorageRef4(String storageRef) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageSurveyor> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageSurveyor> findByNetAmount8(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageSurveyor> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT SURVEYOR_NO, STORAGE_REF, NET_AMOUNT, APPROVED_FLAG, RESERVE_AMOUNT FROM ELW.STORAGE_SURVEYOR WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

}
