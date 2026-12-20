/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectSettlementRepository - generated from the policy administration domain model; maintained by hand since 2002-06-21.
 */
package com.ellowick.claims.project;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads project settlement when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2002-05-03
 */
@Repository
public class ProjectSettlementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectSettlement> MAPPER = (rs, row) -> {
        ProjectSettlement entity = new ProjectSettlement();
        entity.setSettlementNo(rs.getString("SETTLEMENT_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        return entity;
    };

    public ProjectSettlementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectSettlement> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectSettlement> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectSettlement> findBySettlementNo(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<ProjectSettlement> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSettlement> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectSettlement> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSettlement> findBySettlementNo2(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<ProjectSettlement> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectSettlement> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectSettlement> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSettlement> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectSettlement> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectSettlement> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectSettlement> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectSettlement> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectSettlement> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectSettlement> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSettlement> findByProjectRef(String projectRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectSettlement> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectSettlement> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectSettlement> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectSettlement> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSettlement> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectSettlement> findByProjectRef2(String projectRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectSettlement> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectSettlement> findByProjectRef3(String projectRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectSettlement> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectSettlement> findBySettlementNo3(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<ProjectSettlement> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectSettlement> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectSettlement> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectSettlement> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectSettlement> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectSettlement> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSettlement> findBySurveyorRef7(String surveyorRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSettlement> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectSettlement> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectSettlement> findBySettlementNo4(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<ProjectSettlement> findBySurveyorRef8(String surveyorRef) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSettlement> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectSettlement> findBySettlementNo5(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<ProjectSettlement> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectSettlement> findBySettlementNo6(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<ProjectSettlement> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT SETTLEMENT_NO, PROJECT_REF, SURVEYOR_REF, SUM_INSURED, CREATED_TS FROM ELW.PROJECT_SETTLEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

}
