/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerTreatyRepository - generated from the policy administration domain model; maintained by hand since 1996-03-24.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches broker treaty ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2023-02-04
 */
@Repository
public class BrokerTreatyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerTreaty> MAPPER = (rs, row) -> {
        BrokerTreaty entity = new BrokerTreaty();
        entity.setTreatyNo(rs.getString("TREATY_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public BrokerTreatyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerTreaty> findByBrokerRef(String brokerRef) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerTreaty> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerTreaty> findByVesselName(String vesselName) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerTreaty> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerTreaty> findByVesselName2(String vesselName) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerTreaty> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerTreaty> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerTreaty> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerTreaty> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerTreaty> findByLineCount(int lineCount) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerTreaty> findByTreatyNo(String treatyNo) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<BrokerTreaty> findByVesselName3(String vesselName) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerTreaty> findByCreatedBy(String createdBy) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerTreaty> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerTreaty> findByCreatedBy2(String createdBy) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerTreaty> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerTreaty> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerTreaty> findByLineCount2(int lineCount) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerTreaty> findByQuantity(int quantity) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerTreaty> findByTreatyNo2(String treatyNo) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<BrokerTreaty> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerTreaty> findByVesselName4(String vesselName) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerTreaty> findByLineCount3(int lineCount) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerTreaty> findByQuantity2(int quantity) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerTreaty> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerTreaty> findByCreatedBy3(String createdBy) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerTreaty> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerTreaty> findByTreatyNo3(String treatyNo) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<BrokerTreaty> findByVesselName5(String vesselName) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerTreaty> findByTreatyNo4(String treatyNo) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<BrokerTreaty> findByLineCount4(int lineCount) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerTreaty> findByPriority(int priority) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerTreaty> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerTreaty> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerTreaty> findByQuantity3(int quantity) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerTreaty> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerTreaty> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerTreaty> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerTreaty> findByQuantity4(int quantity) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerTreaty> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerTreaty> findByTreatyNo5(String treatyNo) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<BrokerTreaty> findByCreatedBy4(String createdBy) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerTreaty> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerTreaty> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerTreaty> findByPriority2(int priority) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerTreaty> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerTreaty> findByVesselName6(String vesselName) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerTreaty> findByPriority3(int priority) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerTreaty> findByLineCount5(int lineCount) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerTreaty> findByCreatedBy5(String createdBy) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerTreaty> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerTreaty> findByQuantity5(int quantity) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerTreaty> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerTreaty> findByLineCount6(int lineCount) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerTreaty> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerTreaty> findByCreatedBy6(String createdBy) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerTreaty> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerTreaty> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerTreaty> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT TREATY_NO, BROKER_REF, CREATED_BY, SURVEYOR_REF, CREATED_TS FROM ELW.BROKER_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

}
