/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerSurveyorRepository - generated from the policy administration domain model; maintained by hand since 1996-10-06.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives broker surveyor when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2004-10-17
 */
@Repository
public class BrokerSurveyorRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerSurveyor> MAPPER = (rs, row) -> {
        BrokerSurveyor entity = new BrokerSurveyor();
        entity.setSurveyorNo(rs.getString("SURVEYOR_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public BrokerSurveyorRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerSurveyor> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerSurveyor> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerSurveyor> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerSurveyor> findByCreatedBy(String createdBy) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerSurveyor> findByPerilCode(String perilCode) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerSurveyor> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerSurveyor> findByRemarks(String remarks) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerSurveyor> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerSurveyor> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerSurveyor> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerSurveyor> findByCountryCode(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerSurveyor> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerSurveyor> findByRemarks2(String remarks) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerSurveyor> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerSurveyor> findByRemarks3(String remarks) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerSurveyor> findByPerilCode2(String perilCode) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerSurveyor> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerSurveyor> findBySurveyorNo(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<BrokerSurveyor> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerSurveyor> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT SURVEYOR_NO, BROKER_REF, GROSS_WEIGHT_KG, RATE_PCT, COUNTRY_CODE FROM ELW.BROKER_SURVEYOR WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
