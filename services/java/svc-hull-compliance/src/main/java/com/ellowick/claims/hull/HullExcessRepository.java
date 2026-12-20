/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullExcessRepository - generated from the policy administration domain model; maintained by hand since 2009-12-11.
 */
package com.ellowick.claims.hull;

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
 * Component that reconciles hull excess once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2018-10-22
 */
@Repository
public class HullExcessRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullExcess> MAPPER = (rs, row) -> {
        HullExcess entity = new HullExcess();
        entity.setExcessNo(rs.getString("EXCESS_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        return entity;
    };

    public HullExcessRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullExcess> findByHullRef(String hullRef) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullExcess> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullExcess> findByExcessNo(String excessNo) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<HullExcess> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullExcess> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullExcess> findByPriority(int priority) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullExcess> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullExcess> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullExcess> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullExcess> findByCountryCode(String countryCode) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullExcess> findByPriority2(int priority) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullExcess> findByExcessNo2(String excessNo) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<HullExcess> findByCountryCode2(String countryCode) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullExcess> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullExcess> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullExcess> findByCountryCode3(String countryCode) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullExcess> findByCountryCode4(String countryCode) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullExcess> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullExcess> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullExcess> findByCountryCode5(String countryCode) {
        String sql = "SELECT EXCESS_NO, HULL_REF, TAX_AMOUNT, CARGO_CLASS, RATE_PCT FROM ELW.HULL_EXCESS WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
