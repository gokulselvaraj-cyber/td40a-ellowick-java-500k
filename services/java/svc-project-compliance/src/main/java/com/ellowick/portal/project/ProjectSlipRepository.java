/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectSlipRepository - generated from the policy administration domain model; maintained by hand since 2020-03-08.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses project slip ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2005-05-23
 */
@Repository
public class ProjectSlipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectSlip> MAPPER = (rs, row) -> {
        ProjectSlip entity = new ProjectSlip();
        entity.setSlipNo(rs.getString("SLIP_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public ProjectSlipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectSlip> findByProjectRef(String projectRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectSlip> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectSlip> findByContainerCount(int containerCount) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectSlip> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectSlip> findBySlipNo(String slipNo) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<ProjectSlip> findByInsuredName(String insuredName) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectSlip> findByProjectRef2(String projectRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectSlip> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectSlip> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectSlip> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectSlip> findBySlipNo2(String slipNo) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<ProjectSlip> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectSlip> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectSlip> findByContainerCount2(int containerCount) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectSlip> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSlip> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSlip> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectSlip> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectSlip> findByTreatyRef(String treatyRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectSlip> findByProjectRef3(String projectRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectSlip> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectSlip> findByInsuredName2(String insuredName) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectSlip> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectSlip> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectSlip> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectSlip> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSlip> findByContainerCount3(int containerCount) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectSlip> findByProjectRef4(String projectRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectSlip> findBySlipNo3(String slipNo) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<ProjectSlip> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSlip> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectSlip> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectSlip> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectSlip> findBySlipNo4(String slipNo) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<ProjectSlip> findByContainerCount4(int containerCount) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectSlip> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectSlip> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectSlip> findByProjectRef5(String projectRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectSlip> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectSlip> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectSlip> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectSlip> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectSlip> findByProjectRef6(String projectRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectSlip> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectSlip> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectSlip> findByProjectRef7(String projectRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectSlip> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectSlip> findByInsuredName3(String insuredName) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectSlip> findByContainerCount5(int containerCount) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectSlip> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectSlip> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSlip> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectSlip> findByProjectRef8(String projectRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectSlip> findByCurrencyCode7(String currencyCode) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectSlip> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSlip> findBySurveyorRef7(String surveyorRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectSlip> findByContainerCount6(int containerCount) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectSlip> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectSlip> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectSlip> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectSlip> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectSlip> findByContainerCount7(int containerCount) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectSlip> findBySlipNo5(String slipNo) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<ProjectSlip> findBySurveyorRef8(String surveyorRef) {
        String sql = "SELECT SLIP_NO, PROJECT_REF, CURRENCY_CODE, NET_AMOUNT, CONTAINER_COUNT FROM ELW.PROJECT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
