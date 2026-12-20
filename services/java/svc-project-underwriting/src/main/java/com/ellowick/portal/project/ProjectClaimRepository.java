/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectClaimRepository - generated from the policy administration domain model; maintained by hand since 2010-09-26.
 */
package com.ellowick.portal.project;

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
 * Component that loads project claim once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2005-11-04
 */
@Repository
public class ProjectClaimRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectClaim> MAPPER = (rs, row) -> {
        ProjectClaim entity = new ProjectClaim();
        entity.setClaimNo(rs.getString("CLAIM_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public ProjectClaimRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectClaim> findByProjectRef(String projectRef) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectClaim> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectClaim> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectClaim> findByCountryCode(String countryCode) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectClaim> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectClaim> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectClaim> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectClaim> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectClaim> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectClaim> findByContactEmail(String contactEmail) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectClaim> findByProjectRef2(String projectRef) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectClaim> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectClaim> findByStatusCode(String statusCode) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectClaim> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectClaim> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectClaim> findByCountryCode2(String countryCode) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectClaim> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectClaim> findByCountryCode3(String countryCode) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectClaim> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectClaim> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectClaim> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CLAIM_NO, PROJECT_REF, BROKER_REF, VESSEL_NAME, UPDATED_TS FROM ELW.PROJECT_CLAIM WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

}
