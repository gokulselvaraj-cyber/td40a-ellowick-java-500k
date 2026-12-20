/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerRecoveryRepository - generated from the policy administration domain model; maintained by hand since 2014-01-01.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates broker recovery for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2018-03-06
 */
@Repository
public class BrokerRecoveryRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerRecovery> MAPPER = (rs, row) -> {
        BrokerRecovery entity = new BrokerRecovery();
        entity.setRecoveryNo(rs.getString("RECOVERY_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        return entity;
    };

    public BrokerRecoveryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerRecovery> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerRecovery> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerRecovery> findByRecoveryNo(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<BrokerRecovery> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerRecovery> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerRecovery> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerRecovery> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerRecovery> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerRecovery> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerRecovery> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerRecovery> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerRecovery> findByRemarks(String remarks) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerRecovery> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerRecovery> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerRecovery> findByRecoveryNo2(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<BrokerRecovery> findByBrokerRef(String brokerRef) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerRecovery> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerRecovery> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerRecovery> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerRecovery> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerRecovery> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerRecovery> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerRecovery> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerRecovery> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerRecovery> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerRecovery> findByRemarks2(String remarks) {
        String sql = "SELECT RECOVERY_NO, BROKER_REF, RATE_PCT, SURVEYOR_REF, EFFECTIVE_DATE FROM ELW.BROKER_RECOVERY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
