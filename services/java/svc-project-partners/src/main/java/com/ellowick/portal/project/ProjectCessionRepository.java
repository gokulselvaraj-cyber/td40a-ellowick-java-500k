/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectCessionRepository - generated from the policy administration domain model; maintained by hand since 2023-10-16.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates project cession once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 1995-01-19
 */
@Repository
public class ProjectCessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectCession> MAPPER = (rs, row) -> {
        ProjectCession entity = new ProjectCession();
        entity.setCessionNo(rs.getString("CESSION_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public ProjectCessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectCession> findByProjectRef(String projectRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCession> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectCession> findByProjectRef2(String projectRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCession> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCession> findByPriority(int priority) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCession> findByPriority2(int priority) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCession> findByPriority3(int priority) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCession> findByVesselName(String vesselName) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectCession> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectCession> findByVesselName2(String vesselName) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectCession> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCession> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectCession> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectCession> findByProjectRef3(String projectRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCession> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectCession> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectCession> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCession> findByRemarks(String remarks) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectCession> findByProjectRef4(String projectRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCession> findByProjectRef5(String projectRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCession> findByRemarks2(String remarks) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectCession> findByProjectRef6(String projectRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCession> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectCession> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectCession> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectCession> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectCession> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCession> findByRemarks3(String remarks) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectCession> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectCession> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectCession> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectCession> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCession> findByRemarks4(String remarks) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectCession> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectCession> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCession> findByCessionNo(String cessionNo) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<ProjectCession> findByRemarks5(String remarks) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectCession> findByInsuredName(String insuredName) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectCession> findByProjectRef7(String projectRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCession> findByVesselName3(String vesselName) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectCession> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectCession> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectCession> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCession> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectCession> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectCession> findByVesselName4(String vesselName) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectCession> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectCession> findByProjectRef8(String projectRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCession> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCession> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectCession> findByVesselName5(String vesselName) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectCession> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCession> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCession> findByPriority4(int priority) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCession> findByInsuredName2(String insuredName) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectCession> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectCession> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectCession> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCession> findByInsuredName3(String insuredName) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectCession> findByProjectRef9(String projectRef) {
        String sql = "SELECT CESSION_NO, PROJECT_REF, INSURED_NAME, EFFECTIVE_DATE, PRIORITY FROM ELW.PROJECT_CESSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

}
