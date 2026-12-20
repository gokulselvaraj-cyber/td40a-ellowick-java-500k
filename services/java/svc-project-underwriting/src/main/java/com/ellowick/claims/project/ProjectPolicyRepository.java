/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectPolicyRepository - generated from the policy administration domain model; maintained by hand since 2008-02-08.
 */
package com.ellowick.claims.project;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts project policy for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2000-10-06
 */
@Repository
public class ProjectPolicyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectPolicy> MAPPER = (rs, row) -> {
        ProjectPolicy entity = new ProjectPolicy();
        entity.setPolicyNo(rs.getString("POLICY_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public ProjectPolicyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectPolicy> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectPolicy> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectPolicy> findByPolicyNo(String policyNo) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<ProjectPolicy> findByInsuredName(String insuredName) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectPolicy> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectPolicy> findByVesselName(String vesselName) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectPolicy> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectPolicy> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectPolicy> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectPolicy> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectPolicy> findByProjectRef(String projectRef) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPolicy> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectPolicy> findByProjectRef2(String projectRef) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPolicy> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectPolicy> findByVesselName2(String vesselName) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectPolicy> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectPolicy> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectPolicy> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectPolicy> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT POLICY_NO, PROJECT_REF, EFFECTIVE_DATE, INSURED_NAME, PORT_OF_LOADING FROM ELW.PROJECT_POLICY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
