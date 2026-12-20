/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectTariffRepository - generated from the policy administration domain model; maintained by hand since 1996-03-04.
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
 * Component that screens project tariff for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 1996-06-11
 */
@Repository
public class ProjectTariffRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectTariff> MAPPER = (rs, row) -> {
        ProjectTariff entity = new ProjectTariff();
        entity.setTariffNo(rs.getString("TARIFF_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public ProjectTariffRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectTariff> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectTariff> findByLineCount(int lineCount) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectTariff> findByQuantity(int quantity) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectTariff> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectTariff> findByTariffNo(String tariffNo) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<ProjectTariff> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectTariff> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectTariff> findByPriority(int priority) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectTariff> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectTariff> findByPerilCode(String perilCode) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectTariff> findByQuantity2(int quantity) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectTariff> findByLineCount2(int lineCount) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectTariff> findByCreatedBy(String createdBy) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectTariff> findByPerilCode2(String perilCode) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectTariff> findByQuantity3(int quantity) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectTariff> findByPriority2(int priority) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectTariff> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectTariff> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectTariff> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectTariff> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectTariff> findByTariffNo2(String tariffNo) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<ProjectTariff> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectTariff> findByTariffNo3(String tariffNo) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<ProjectTariff> findByTariffNo4(String tariffNo) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<ProjectTariff> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectTariff> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectTariff> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectTariff> findByCreatedBy2(String createdBy) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectTariff> findByProjectRef(String projectRef) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectTariff> findByTaxAmount7(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectTariff> findByTaxAmount8(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectTariff> findByProjectRef2(String projectRef) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectTariff> findByProjectRef3(String projectRef) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectTariff> findByCreatedBy3(String createdBy) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectTariff> findByTariffNo5(String tariffNo) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<ProjectTariff> findByTariffNo6(String tariffNo) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<ProjectTariff> findByProjectRef4(String projectRef) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectTariff> findByTariffNo7(String tariffNo) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<ProjectTariff> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectTariff> findByPerilCode3(String perilCode) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectTariff> findByTariffNo8(String tariffNo) {
        String sql = "SELECT TARIFF_NO, PROJECT_REF, PERIL_CODE, SURVEYOR_REF, LINE_COUNT FROM ELW.PROJECT_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

}
