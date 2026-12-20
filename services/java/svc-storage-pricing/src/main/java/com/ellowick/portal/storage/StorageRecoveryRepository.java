/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageRecoveryRepository - generated from the policy administration domain model; maintained by hand since 2023-12-20.
 */
package com.ellowick.portal.storage;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts storage recovery so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2009-07-08
 */
@Repository
public class StorageRecoveryRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageRecovery> MAPPER = (rs, row) -> {
        StorageRecovery entity = new StorageRecovery();
        entity.setRecoveryNo(rs.getString("RECOVERY_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public StorageRecoveryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageRecovery> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageRecovery> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageRecovery> findByStorageRef(String storageRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageRecovery> findByTreatyRef(String treatyRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRecovery> findByCreatedBy(String createdBy) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageRecovery> findByInsuredName(String insuredName) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageRecovery> findByCountryCode(String countryCode) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRecovery> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRecovery> findByRecoveryNo(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<StorageRecovery> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageRecovery> findByContainerCount(int containerCount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageRecovery> findByCreatedBy2(String createdBy) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageRecovery> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRecovery> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageRecovery> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageRecovery> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRecovery> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRecovery> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageRecovery> findByCountryCode2(String countryCode) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRecovery> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageRecovery> findByInsuredName2(String insuredName) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageRecovery> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRecovery> findByContainerCount2(int containerCount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageRecovery> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRecovery> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageRecovery> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRecovery> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageRecovery> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageRecovery> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageRecovery> findByRecoveryNo2(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<StorageRecovery> findByRecoveryNo3(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<StorageRecovery> findByContainerCount3(int containerCount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageRecovery> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageRecovery> findByContainerCount4(int containerCount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageRecovery> findByInsuredName3(String insuredName) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageRecovery> findByStorageRef2(String storageRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageRecovery> findByCountryCode3(String countryCode) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRecovery> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageRecovery> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageRecovery> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRecovery> findByTreatyRef8(String treatyRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRecovery> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRecovery> findByCountryCode4(String countryCode) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRecovery> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageRecovery> findByStorageRef3(String storageRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageRecovery> findByEffectiveDate8(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageRecovery> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageRecovery> findByRecoveryNo4(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<StorageRecovery> findByEffectiveDate9(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageRecovery> findByCountryCode5(String countryCode) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRecovery> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageRecovery> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageRecovery> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageRecovery> findByTreatyRef9(String treatyRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRecovery> findByEffectiveDate10(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageRecovery> findByCreatedBy3(String createdBy) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageRecovery> findByContainerCount5(int containerCount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageRecovery> findByCreatedBy4(String createdBy) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageRecovery> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRecovery> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageRecovery> findByCreatedBy5(String createdBy) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageRecovery> findByContainerCount6(int containerCount) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageRecovery> findByStorageRef4(String storageRef) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageRecovery> findByRecoveryNo5(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<StorageRecovery> findByCountryCode6(String countryCode) {
        String sql = "SELECT RECOVERY_NO, STORAGE_REF, TREATY_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.STORAGE_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
