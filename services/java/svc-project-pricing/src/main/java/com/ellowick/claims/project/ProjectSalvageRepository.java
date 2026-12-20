/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectSalvageRepository - generated from the policy administration domain model; maintained by hand since 2007-03-03.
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
 * Component that allocates project salvage for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2008-06-27
 */
@Repository
public class ProjectSalvageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectSalvage> MAPPER = (rs, row) -> {
        ProjectSalvage entity = new ProjectSalvage();
        entity.setSalvageNo(rs.getString("SALVAGE_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public ProjectSalvageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectSalvage> findByStatusCode(String statusCode) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectSalvage> findByStatusCode2(String statusCode) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectSalvage> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSalvage> findByRemarks(String remarks) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectSalvage> findByProjectRef(String projectRef) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectSalvage> findBySalvageNo(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<ProjectSalvage> findByTreatyRef(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectSalvage> findByRemarks2(String remarks) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectSalvage> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectSalvage> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectSalvage> findByContactEmail(String contactEmail) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectSalvage> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectSalvage> findByProjectRef2(String projectRef) {
        String sql = "SELECT SALVAGE_NO, PROJECT_REF, SUM_INSURED, REMARKS, APPROVED_FLAG FROM ELW.PROJECT_SALVAGE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

}
