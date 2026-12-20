/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullRecoveryRepository - generated from the policy administration domain model; maintained by hand since 2012-06-15.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates hull recovery when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2002-04-03
 */
@Repository
public class HullRecoveryRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullRecovery> MAPPER = (rs, row) -> {
        HullRecovery entity = new HullRecovery();
        entity.setRecoveryNo(rs.getString("RECOVERY_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        return entity;
    };

    public HullRecoveryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullRecovery> findByStatusCode(String statusCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullRecovery> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRecovery> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRecovery> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRecovery> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRecovery> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRecovery> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullRecovery> findByCountryCode(String countryCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullRecovery> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRecovery> findByRecoveryNo(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<HullRecovery> findByCountryCode2(String countryCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullRecovery> findByPriority(int priority) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRecovery> findByPriority2(int priority) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRecovery> findByBrokerRef(String brokerRef) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullRecovery> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRecovery> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullRecovery> findByCountryCode3(String countryCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullRecovery> findByHullRef(String hullRef) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRecovery> findByStatusCode2(String statusCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullRecovery> findByCountryCode4(String countryCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullRecovery> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullRecovery> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRecovery> findByPerilCode(String perilCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullRecovery> findByStatusCode3(String statusCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullRecovery> findByStatusCode4(String statusCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullRecovery> findByCountryCode5(String countryCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullRecovery> findByCurrencyCode7(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRecovery> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRecovery> findByHullRef2(String hullRef) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRecovery> findByPriority3(int priority) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRecovery> findByCountryCode6(String countryCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullRecovery> findByStatusCode5(String statusCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullRecovery> findByPerilCode2(String perilCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullRecovery> findByCountryCode7(String countryCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullRecovery> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullRecovery> findByStatusCode6(String statusCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullRecovery> findByCurrencyCode8(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRecovery> findByPriority4(int priority) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRecovery> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRecovery> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullRecovery> findByCurrencyCode9(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRecovery> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullRecovery> findByCurrencyCode10(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRecovery> findByStatusCode7(String statusCode) {
        String sql = "SELECT RECOVERY_NO, HULL_REF, STATUS_CODE, PERIL_CODE, RATE_PCT FROM ELW.HULL_RECOVERY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

}
