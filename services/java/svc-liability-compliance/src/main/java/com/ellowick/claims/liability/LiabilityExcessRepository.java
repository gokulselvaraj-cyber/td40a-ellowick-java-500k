/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityExcessRepository - generated from the policy administration domain model; maintained by hand since 1999-06-09.
 */
package com.ellowick.claims.liability;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives liability excess for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2015-01-22
 */
@Repository
public class LiabilityExcessRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityExcess> MAPPER = (rs, row) -> {
        LiabilityExcess entity = new LiabilityExcess();
        entity.setExcessNo(rs.getString("EXCESS_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public LiabilityExcessRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityExcess> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityExcess> findByQuantity(int quantity) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityExcess> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityExcess> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityExcess> findByStatusCode(String statusCode) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityExcess> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityExcess> findByInsuredName(String insuredName) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityExcess> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityExcess> findByBrokerRef(String brokerRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityExcess> findByExcessNo(String excessNo) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<LiabilityExcess> findByVoyageRef(String voyageRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityExcess> findByInsuredName2(String insuredName) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityExcess> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityExcess> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityExcess> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityExcess> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityExcess> findByPriority(int priority) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityExcess> findByQuantity2(int quantity) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityExcess> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityExcess> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityExcess> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityExcess> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityExcess> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityExcess> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityExcess> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityExcess> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityExcess> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityExcess> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityExcess> findByExcessNo2(String excessNo) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<LiabilityExcess> findByLienFlag8(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityExcess> findByExcessNo3(String excessNo) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<LiabilityExcess> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityExcess> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityExcess> findByPriority2(int priority) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityExcess> findByQuantity3(int quantity) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityExcess> findByStatusCode2(String statusCode) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityExcess> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityExcess> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityExcess> findByLienFlag9(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityExcess> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityExcess> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityExcess> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityExcess> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityExcess> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityExcess> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityExcess> findByLienFlag10(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityExcess> findByStatusCode3(String statusCode) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityExcess> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityExcess> findByExcessNo4(String excessNo) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<LiabilityExcess> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityExcess> findByExcessNo5(String excessNo) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<LiabilityExcess> findByStatusCode4(String statusCode) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityExcess> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityExcess> findByExcessNo6(String excessNo) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<LiabilityExcess> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT EXCESS_NO, LIABILITY_REF, VOYAGE_REF, SURVEYOR_REF, STATUS_CODE FROM ELW.LIABILITY_EXCESS WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
