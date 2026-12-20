/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectReconciliationRepository - generated from the policy administration domain model; maintained by hand since 2023-08-04.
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
 * Component that screens project reconciliation for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 1995-06-05
 */
@Repository
public class ProjectReconciliationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectReconciliation> MAPPER = (rs, row) -> {
        ProjectReconciliation entity = new ProjectReconciliation();
        entity.setReconciliationNo(rs.getString("RECONCILIATION_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public ProjectReconciliationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectReconciliation> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectReconciliation> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReconciliation> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectReconciliation> findByContainerCount(int containerCount) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectReconciliation> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectReconciliation> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectReconciliation> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectReconciliation> findByStatusCode(String statusCode) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectReconciliation> findByTreatyRef(String treatyRef) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectReconciliation> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectReconciliation> findByProjectRef(String projectRef) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectReconciliation> findByCountryCode(String countryCode) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectReconciliation> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectReconciliation> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectReconciliation> findByReconciliationNo(String reconciliationNo) {
        String sql = "SELECT RECONCILIATION_NO, PROJECT_REF, STATUS_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.PROJECT_RECONCILIATION WHERE RECONCILIATION_NO = ?";
        return jdbc.query(sql, MAPPER, reconciliationNo);
    }

}
