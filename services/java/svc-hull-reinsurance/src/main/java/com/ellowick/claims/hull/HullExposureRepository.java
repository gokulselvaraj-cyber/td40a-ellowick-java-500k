/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullExposureRepository - generated from the policy administration domain model; maintained by hand since 2005-04-19.
 */
package com.ellowick.claims.hull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts hull exposure for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 1996-01-10
 */
@Repository
public class HullExposureRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullExposure> MAPPER = (rs, row) -> {
        HullExposure entity = new HullExposure();
        entity.setExposureNo(rs.getString("EXPOSURE_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public HullExposureRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullExposure> findByCountryCode(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullExposure> findByHullRef(String hullRef) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullExposure> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullExposure> findByCreatedBy(String createdBy) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullExposure> findByCreatedBy2(String createdBy) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullExposure> findByCreatedBy3(String createdBy) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullExposure> findByCreatedBy4(String createdBy) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullExposure> findByRemarks(String remarks) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullExposure> findByStatusCode(String statusCode) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullExposure> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullExposure> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullExposure> findByCountryCode2(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullExposure> findByLineCount(int lineCount) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullExposure> findByExposureNo(String exposureNo) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE EXPOSURE_NO = ?";
        return jdbc.query(sql, MAPPER, exposureNo);
    }

    public List<HullExposure> findByExposureNo2(String exposureNo) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE EXPOSURE_NO = ?";
        return jdbc.query(sql, MAPPER, exposureNo);
    }

    public List<HullExposure> findByExposureNo3(String exposureNo) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE EXPOSURE_NO = ?";
        return jdbc.query(sql, MAPPER, exposureNo);
    }

    public List<HullExposure> findByStatusCode2(String statusCode) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullExposure> findByHullRef2(String hullRef) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullExposure> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullExposure> findByStatusCode3(String statusCode) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullExposure> findByVesselName(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullExposure> findByCreatedBy5(String createdBy) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullExposure> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT EXPOSURE_NO, HULL_REF, GROSS_AMOUNT, LINE_COUNT, VESSEL_NAME FROM ELW.HULL_EXPOSURE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
