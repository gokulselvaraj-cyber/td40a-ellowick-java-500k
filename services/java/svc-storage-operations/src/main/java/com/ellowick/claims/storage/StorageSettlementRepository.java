/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageSettlementRepository - generated from the policy administration domain model; maintained by hand since 2020-04-04.
 */
package com.ellowick.claims.storage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads storage settlement once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2015-01-17
 */
@Repository
public class StorageSettlementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageSettlement> MAPPER = (rs, row) -> {
        StorageSettlement entity = new StorageSettlement();
        entity.setSettlementNo(rs.getString("SETTLEMENT_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public StorageSettlementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageSettlement> findByInsuredName(String insuredName) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageSettlement> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageSettlement> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageSettlement> findByCargoClass(String cargoClass) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageSettlement> findByTreatyRef(String treatyRef) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageSettlement> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageSettlement> findByStorageRef(String storageRef) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageSettlement> findByCargoClass2(String cargoClass) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageSettlement> findByCountryCode(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageSettlement> findByCargoClass3(String cargoClass) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageSettlement> findByCargoClass4(String cargoClass) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageSettlement> findByStorageRef2(String storageRef) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageSettlement> findByStorageRef3(String storageRef) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageSettlement> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageSettlement> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageSettlement> findByInsuredName2(String insuredName) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageSettlement> findByContainerCount(int containerCount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageSettlement> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageSettlement> findByQuantity(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageSettlement> findByStorageRef4(String storageRef) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageSettlement> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageSettlement> findByQuantity2(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageSettlement> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageSettlement> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageSettlement> findByVesselName(String vesselName) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageSettlement> findByInsuredName3(String insuredName) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageSettlement> findByLineCount(int lineCount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageSettlement> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageSettlement> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageSettlement> findByQuantity3(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageSettlement> findBySettlementNo(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<StorageSettlement> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageSettlement> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageSettlement> findByQuantity4(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageSettlement> findByContainerCount2(int containerCount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageSettlement> findByCountryCode2(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageSettlement> findByStorageRef5(String storageRef) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageSettlement> findByStorageRef6(String storageRef) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageSettlement> findByLineCount2(int lineCount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageSettlement> findByCountryCode3(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageSettlement> findByLineCount3(int lineCount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageSettlement> findByContainerCount3(int containerCount) {
        String sql = "SELECT SETTLEMENT_NO, STORAGE_REF, COUNTRY_CODE, LINE_COUNT, INSURED_NAME FROM ELW.STORAGE_SETTLEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

}
