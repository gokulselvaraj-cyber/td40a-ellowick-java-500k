/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageAccumulationRepository - generated from the policy administration domain model; maintained by hand since 1995-07-07.
 */
package com.ellowick.portal.storage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches storage accumulation when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 1998-09-08
 */
@Repository
public class StorageAccumulationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageAccumulation> MAPPER = (rs, row) -> {
        StorageAccumulation entity = new StorageAccumulation();
        entity.setAccumulationNo(rs.getString("ACCUMULATION_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public StorageAccumulationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageAccumulation> findByCountryCode(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageAccumulation> findByPerilCode(String perilCode) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageAccumulation> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageAccumulation> findByCountryCode2(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageAccumulation> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageAccumulation> findByCountryCode3(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageAccumulation> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageAccumulation> findByAccumulationNo(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<StorageAccumulation> findByStorageRef(String storageRef) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAccumulation> findByInsuredName(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageAccumulation> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageAccumulation> findByStorageRef2(String storageRef) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAccumulation> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageAccumulation> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageAccumulation> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageAccumulation> findByStorageRef3(String storageRef) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAccumulation> findByCountryCode4(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageAccumulation> findByInsuredName2(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageAccumulation> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageAccumulation> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageAccumulation> findByCountryCode5(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageAccumulation> findByAccumulationNo2(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<StorageAccumulation> findByInsuredName3(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageAccumulation> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageAccumulation> findByStorageRef4(String storageRef) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAccumulation> findByAccumulationNo3(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<StorageAccumulation> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageAccumulation> findByCountryCode6(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageAccumulation> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageAccumulation> findByStorageRef5(String storageRef) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAccumulation> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageAccumulation> findByInsuredName4(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageAccumulation> findByPerilCode2(String perilCode) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageAccumulation> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageAccumulation> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageAccumulation> findByInsuredName5(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageAccumulation> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageAccumulation> findByStorageRef6(String storageRef) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAccumulation> findByStorageRef7(String storageRef) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAccumulation> findByInsuredName6(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageAccumulation> findByPerilCode3(String perilCode) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageAccumulation> findByAccumulationNo4(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<StorageAccumulation> findByStorageRef8(String storageRef) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAccumulation> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT ACCUMULATION_NO, STORAGE_REF, INSURED_NAME, RATE_PCT, GROSS_WEIGHT_KG FROM ELW.STORAGE_ACCUMULATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
