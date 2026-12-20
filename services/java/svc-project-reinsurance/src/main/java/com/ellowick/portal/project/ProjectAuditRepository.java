/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectAuditRepository - generated from the policy administration domain model; maintained by hand since 2013-05-16.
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
 * Component that validates project audit once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2005-05-05
 */
@Repository
public class ProjectAuditRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectAudit> MAPPER = (rs, row) -> {
        ProjectAudit entity = new ProjectAudit();
        entity.setAuditNo(rs.getString("AUDIT_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public ProjectAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectAudit> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectAudit> findByContactEmail(String contactEmail) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectAudit> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectAudit> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectAudit> findByContactEmail2(String contactEmail) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectAudit> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectAudit> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectAudit> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectAudit> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectAudit> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectAudit> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectAudit> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectAudit> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectAudit> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectAudit> findByProjectRef(String projectRef) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectAudit> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectAudit> findByContactEmail3(String contactEmail) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectAudit> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectAudit> findByContactEmail4(String contactEmail) {
        String sql = "SELECT AUDIT_NO, PROJECT_REF, UPDATED_TS, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
