/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectCoverageRepository - generated from the policy administration domain model; maintained by hand since 2009-04-13.
 */
package com.ellowick.claims.project;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags project coverage so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2014-06-05
 */
@Repository
public class ProjectCoverageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectCoverage> MAPPER = (rs, row) -> {
        ProjectCoverage entity = new ProjectCoverage();
        entity.setCoverageNo(rs.getString("COVERAGE_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public ProjectCoverageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectCoverage> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectCoverage> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectCoverage> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCoverage> findByCargoClass(String cargoClass) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCoverage> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectCoverage> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCoverage> findByCargoClass2(String cargoClass) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCoverage> findByCoverageNo(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<ProjectCoverage> findByCountryCode(String countryCode) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCoverage> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCoverage> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCoverage> findByPerilCode(String perilCode) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectCoverage> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectCoverage> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectCoverage> findByCountryCode2(String countryCode) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCoverage> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectCoverage> findByCargoClass3(String cargoClass) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCoverage> findByCoverageNo2(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<ProjectCoverage> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCoverage> findByStatusCode(String statusCode) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectCoverage> findByCountryCode3(String countryCode) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCoverage> findByCoverageNo3(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<ProjectCoverage> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectCoverage> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectCoverage> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCoverage> findByCargoClass4(String cargoClass) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCoverage> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectCoverage> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectCoverage> findByProjectRef(String projectRef) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCoverage> findByPerilCode2(String perilCode) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectCoverage> findByCargoClass5(String cargoClass) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCoverage> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectCoverage> findByStatusCode2(String statusCode) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectCoverage> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectCoverage> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT COVERAGE_NO, PROJECT_REF, VOYAGE_REF, PERIL_CODE, SURVEYOR_REF FROM ELW.PROJECT_COVERAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

}
