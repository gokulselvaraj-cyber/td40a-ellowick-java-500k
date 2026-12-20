/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageReserveRepository - generated from the policy administration domain model; maintained by hand since 2021-12-27.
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
 * Component that screens storage reserve so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2000-05-25
 */
@Repository
public class StorageReserveRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageReserve> MAPPER = (rs, row) -> {
        StorageReserve entity = new StorageReserve();
        entity.setReserveNo(rs.getString("RESERVE_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public StorageReserveRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageReserve> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageReserve> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageReserve> findByStorageRef(String storageRef) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReserve> findByStorageRef2(String storageRef) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReserve> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageReserve> findByInsuredName(String insuredName) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageReserve> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageReserve> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageReserve> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageReserve> findByStorageRef3(String storageRef) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReserve> findByRemarks(String remarks) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageReserve> findByInsuredName2(String insuredName) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageReserve> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageReserve> findByInsuredName3(String insuredName) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageReserve> findByQuantity(int quantity) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageReserve> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageReserve> findByStorageRef4(String storageRef) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReserve> findByRemarks2(String remarks) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageReserve> findByReserveNo(String reserveNo) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<StorageReserve> findByInsuredName4(String insuredName) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageReserve> findByReserveNo2(String reserveNo) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<StorageReserve> findByReserveNo3(String reserveNo) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<StorageReserve> findByCargoClass(String cargoClass) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageReserve> findByInsuredName5(String insuredName) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageReserve> findByReserveNo4(String reserveNo) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<StorageReserve> findByQuantity2(int quantity) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageReserve> findByReserveNo5(String reserveNo) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<StorageReserve> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageReserve> findByInsuredName6(String insuredName) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageReserve> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageReserve> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageReserve> findByReserveNo6(String reserveNo) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<StorageReserve> findByQuantity3(int quantity) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageReserve> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageReserve> findByInsuredName7(String insuredName) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageReserve> findByReserveNo7(String reserveNo) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<StorageReserve> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageReserve> findByCargoClass2(String cargoClass) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageReserve> findByReserveNo8(String reserveNo) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<StorageReserve> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageReserve> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageReserve> findByRemarks3(String remarks) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageReserve> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageReserve> findByCargoClass3(String cargoClass) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageReserve> findByCargoClass4(String cargoClass) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageReserve> findByRemarks4(String remarks) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageReserve> findByQuantity4(int quantity) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageReserve> findByStorageRef5(String storageRef) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReserve> findByReserveNo9(String reserveNo) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<StorageReserve> findByCargoClass5(String cargoClass) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageReserve> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageReserve> findByReserveNo10(String reserveNo) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<StorageReserve> findByCargoClass6(String cargoClass) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageReserve> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageReserve> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageReserve> findByStorageRef6(String storageRef) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReserve> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageReserve> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageReserve> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageReserve> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageReserve> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageReserve> findByQuantity5(int quantity) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageReserve> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT RESERVE_NO, STORAGE_REF, SETTLEMENT_DATE, REMARKS, CURRENCY_CODE FROM ELW.STORAGE_RESERVE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

}
