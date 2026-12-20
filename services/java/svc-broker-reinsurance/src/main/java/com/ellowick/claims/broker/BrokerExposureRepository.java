/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerExposureRepository - generated from the policy administration domain model; maintained by hand since 2025-02-06.
 */
package com.ellowick.claims.broker;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens broker exposure when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2020-02-15
 */
@Repository
public class BrokerExposureRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerExposure> MAPPER = (rs, row) -> {
        BrokerExposure entity = new BrokerExposure();
        entity.setExposureNo(rs.getString("EXPOSURE_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public BrokerExposureRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerExposure> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerExposure> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerExposure> findByRemarks(String remarks) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerExposure> findByPerilCode(String perilCode) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerExposure> findByBrokerRef(String brokerRef) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExposure> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerExposure> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerExposure> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerExposure> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExposure> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExposure> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerExposure> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExposure> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExposure> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerExposure> findByRemarks2(String remarks) {
        String sql = "SELECT EXPOSURE_NO, BROKER_REF, REMARKS, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.BROKER_EXPOSURE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
