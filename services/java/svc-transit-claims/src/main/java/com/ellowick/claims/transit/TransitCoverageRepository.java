/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitCoverageRepository - generated from the policy administration domain model; maintained by hand since 2022-12-02.
 */
package com.ellowick.claims.transit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates transit coverage so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 1994-06-08
 */
@Repository
public class TransitCoverageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitCoverage> MAPPER = (rs, row) -> {
        TransitCoverage entity = new TransitCoverage();
        entity.setCoverageNo(rs.getString("COVERAGE_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public TransitCoverageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitCoverage> findByVesselName(String vesselName) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitCoverage> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCoverage> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCoverage> findByContactEmail(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitCoverage> findByTransitRef(String transitRef) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitCoverage> findByCoverageNo(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<TransitCoverage> findByVesselName2(String vesselName) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitCoverage> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitCoverage> findByContactEmail2(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitCoverage> findByCoverageNo2(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<TransitCoverage> findByVesselName3(String vesselName) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitCoverage> findByPriority(int priority) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitCoverage> findByTransitRef2(String transitRef) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitCoverage> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCoverage> findByVesselName4(String vesselName) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitCoverage> findByTransitRef3(String transitRef) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitCoverage> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCoverage> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCoverage> findByPriority2(int priority) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitCoverage> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitCoverage> findByVesselName5(String vesselName) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitCoverage> findByPriority3(int priority) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitCoverage> findByPriority4(int priority) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitCoverage> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCoverage> findByPriority5(int priority) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitCoverage> findByVesselName6(String vesselName) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitCoverage> findByPriority6(int priority) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitCoverage> findByCoverageNo3(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<TransitCoverage> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitCoverage> findByPriority7(int priority) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitCoverage> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitCoverage> findByContactEmail3(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitCoverage> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCoverage> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCoverage> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCoverage> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCoverage> findByVesselName7(String vesselName) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitCoverage> findByVesselName8(String vesselName) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitCoverage> findByVesselName9(String vesselName) {
        String sql = "SELECT COVERAGE_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.TRANSIT_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

}
