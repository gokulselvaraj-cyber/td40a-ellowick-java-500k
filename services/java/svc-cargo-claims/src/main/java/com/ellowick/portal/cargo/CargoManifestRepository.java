/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoManifestRepository - generated from the policy administration domain model; maintained by hand since 2006-10-23.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates cargo manifest once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2006-04-14
 */
@Repository
public class CargoManifestRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoManifest> MAPPER = (rs, row) -> {
        CargoManifest entity = new CargoManifest();
        entity.setManifestNo(rs.getString("MANIFEST_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public CargoManifestRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoManifest> findByQuantity(int quantity) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoManifest> findByCountryCode(String countryCode) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoManifest> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoManifest> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoManifest> findByContainerCount(int containerCount) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoManifest> findByLineCount(int lineCount) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoManifest> findByQuantity2(int quantity) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoManifest> findByQuantity3(int quantity) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoManifest> findByCountryCode2(String countryCode) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoManifest> findByManifestNo(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<CargoManifest> findByContainerCount2(int containerCount) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoManifest> findByManifestNo2(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<CargoManifest> findByCreatedBy(String createdBy) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoManifest> findByCargoRef(String cargoRef) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoManifest> findByQuantity4(int quantity) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoManifest> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoManifest> findByCountryCode3(String countryCode) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoManifest> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoManifest> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoManifest> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<CargoManifest> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoManifest> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoManifest> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoManifest> findByQuantity5(int quantity) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoManifest> findByCreatedBy2(String createdBy) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoManifest> findByLineCount2(int lineCount) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoManifest> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoManifest> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoManifest> findByLineCount3(int lineCount) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoManifest> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoManifest> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT MANIFEST_NO, CARGO_REF, CONTAINER_COUNT, COUNTRY_CODE, QUANTITY FROM ELW.CARGO_MANIFEST WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
