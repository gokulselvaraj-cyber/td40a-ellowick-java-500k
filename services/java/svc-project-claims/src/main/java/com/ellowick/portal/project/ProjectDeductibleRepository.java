/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectDeductibleRepository - generated from the policy administration domain model; maintained by hand since 2010-03-07.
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
 * Component that archives project deductible ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2008-11-19
 */
@Repository
public class ProjectDeductibleRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectDeductible> MAPPER = (rs, row) -> {
        ProjectDeductible entity = new ProjectDeductible();
        entity.setDeductibleNo(rs.getString("DEDUCTIBLE_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        return entity;
    };

    public ProjectDeductibleRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectDeductible> findByCreatedBy(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectDeductible> findByLineCount(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectDeductible> findByLineCount2(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectDeductible> findByBrokerRef(String brokerRef) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectDeductible> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectDeductible> findByPriority(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectDeductible> findByPerilCode(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectDeductible> findByCreatedBy2(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectDeductible> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectDeductible> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectDeductible> findByQuantity(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectDeductible> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectDeductible> findByProjectRef(String projectRef) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectDeductible> findByVesselName(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectDeductible> findByCreatedBy3(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectDeductible> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectDeductible> findByQuantity2(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectDeductible> findByPerilCode2(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectDeductible> findByQuantity3(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectDeductible> findByCreatedBy4(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectDeductible> findByLineCount3(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectDeductible> findByDeductibleNo(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<ProjectDeductible> findByPriority2(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectDeductible> findByPriority3(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectDeductible> findByPerilCode3(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectDeductible> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDeductible> findByCountryCode(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectDeductible> findByVesselName2(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectDeductible> findByLineCount4(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectDeductible> findByLineCount5(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectDeductible> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectDeductible> findByCreatedBy5(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectDeductible> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectDeductible> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectDeductible> findByCountryCode2(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectDeductible> findByQuantity4(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectDeductible> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectDeductible> findByQuantity5(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectDeductible> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectDeductible> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectDeductible> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectDeductible> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDeductible> findByLineCount6(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectDeductible> findByLineCount7(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectDeductible> findByLineCount8(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectDeductible> findByPriority4(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectDeductible> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectDeductible> findByProjectRef2(String projectRef) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectDeductible> findByCountryCode3(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectDeductible> findByPriority5(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectDeductible> findByPerilCode4(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectDeductible> findByPriority6(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectDeductible> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectDeductible> findByVesselName3(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectDeductible> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDeductible> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectDeductible> findByVesselName4(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectDeductible> findByDeductibleNo2(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<ProjectDeductible> findByDeductibleNo3(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<ProjectDeductible> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectDeductible> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectDeductible> findByVesselName5(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, PROJECT_REF, BROKER_REF, GROSS_AMOUNT, VESSEL_NAME FROM ELW.PROJECT_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

}
