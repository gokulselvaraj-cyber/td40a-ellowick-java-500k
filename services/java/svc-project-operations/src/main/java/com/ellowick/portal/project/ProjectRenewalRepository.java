/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectRenewalRepository - generated from the policy administration domain model; maintained by hand since 2023-08-19.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates project renewal before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2009-07-08
 */
@Repository
public class ProjectRenewalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectRenewal> MAPPER = (rs, row) -> {
        ProjectRenewal entity = new ProjectRenewal();
        entity.setRenewalNo(rs.getString("RENEWAL_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public ProjectRenewalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectRenewal> findByProjectRef(String projectRef) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectRenewal> findByStatusCode(String statusCode) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectRenewal> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectRenewal> findByRenewalNo(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<ProjectRenewal> findByContainerCount(int containerCount) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectRenewal> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectRenewal> findByRenewalNo2(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<ProjectRenewal> findByContainerCount2(int containerCount) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectRenewal> findByContainerCount3(int containerCount) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectRenewal> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectRenewal> findByContactEmail(String contactEmail) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectRenewal> findByRenewalNo3(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<ProjectRenewal> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectRenewal> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectRenewal> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectRenewal> findByProjectRef2(String projectRef) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectRenewal> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectRenewal> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectRenewal> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectRenewal> findByContactEmail2(String contactEmail) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectRenewal> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectRenewal> findByRenewalNo4(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<ProjectRenewal> findByStatusCode2(String statusCode) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectRenewal> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectRenewal> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectRenewal> findByRenewalNo5(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<ProjectRenewal> findByContainerCount4(int containerCount) {
        String sql = "SELECT RENEWAL_NO, PROJECT_REF, APPROVED_FLAG, GROSS_WEIGHT_KG, CONTAINER_COUNT FROM ELW.PROJECT_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

}
