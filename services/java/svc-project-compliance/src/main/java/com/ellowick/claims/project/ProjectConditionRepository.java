/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectConditionRepository - generated from the policy administration domain model; maintained by hand since 1995-11-06.
 */
package com.ellowick.claims.project;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses project condition once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2019-12-05
 */
@Repository
public class ProjectConditionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectCondition> MAPPER = (rs, row) -> {
        ProjectCondition entity = new ProjectCondition();
        entity.setConditionNo(rs.getString("CONDITION_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public ProjectConditionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectCondition> findByPriority(int priority) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCondition> findByStatusCode(String statusCode) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectCondition> findByLineCount(int lineCount) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectCondition> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCondition> findByStatusCode2(String statusCode) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectCondition> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectCondition> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectCondition> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCondition> findByInsuredName(String insuredName) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectCondition> findByConditionNo(String conditionNo) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<ProjectCondition> findByStatusCode3(String statusCode) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectCondition> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCondition> findByPerilCode(String perilCode) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectCondition> findByConditionNo2(String conditionNo) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<ProjectCondition> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectCondition> findByInsuredName2(String insuredName) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectCondition> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCondition> findByPriority2(int priority) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCondition> findByProjectRef(String projectRef) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCondition> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectCondition> findByStatusCode4(String statusCode) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectCondition> findByProjectRef2(String projectRef) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCondition> findByPriority3(int priority) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCondition> findByCreatedBy(String createdBy) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectCondition> findByConditionNo3(String conditionNo) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<ProjectCondition> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectCondition> findByConditionNo4(String conditionNo) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<ProjectCondition> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCondition> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCondition> findByStatusCode5(String statusCode) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectCondition> findByStatusCode6(String statusCode) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectCondition> findByStatusCode7(String statusCode) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectCondition> findByLineCount2(int lineCount) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectCondition> findByPerilCode2(String perilCode) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectCondition> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectCondition> findByProjectRef3(String projectRef) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCondition> findByLineCount3(int lineCount) {
        String sql = "SELECT CONDITION_NO, PROJECT_REF, STATUS_CODE, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.PROJECT_CONDITION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

}
