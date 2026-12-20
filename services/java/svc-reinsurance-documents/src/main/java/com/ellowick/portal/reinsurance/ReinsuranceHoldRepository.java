/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceHoldRepository - generated from the policy administration domain model; maintained by hand since 2004-09-20.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads reinsurance hold for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 1999-01-01
 */
@Repository
public class ReinsuranceHoldRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceHold> MAPPER = (rs, row) -> {
        ReinsuranceHold entity = new ReinsuranceHold();
        entity.setHoldNo(rs.getString("HOLD_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public ReinsuranceHoldRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceHold> findByBrokerRef(String brokerRef) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceHold> findByPriority(int priority) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceHold> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceHold> findByCargoClass(String cargoClass) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceHold> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceHold> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceHold> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceHold> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceHold> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceHold> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceHold> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceHold> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceHold> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceHold> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceHold> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceHold> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceHold> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceHold> findByPriority2(int priority) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceHold> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceHold> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceHold> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceHold> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceHold> findByCountryCode(String countryCode) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceHold> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceHold> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceHold> findByHoldNo(String holdNo) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<ReinsuranceHold> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceHold> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceHold> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceHold> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceHold> findByPriority3(int priority) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceHold> findByPriority4(int priority) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceHold> findByPriority5(int priority) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceHold> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceHold> findByHoldNo2(String holdNo) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<ReinsuranceHold> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceHold> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceHold> findByStatusCode(String statusCode) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceHold> findByRatePct8(BigDecimal ratePct) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceHold> findByCountryCode2(String countryCode) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceHold> findByStatusCode2(String statusCode) {
        String sql = "SELECT HOLD_NO, REINSURANCE_REF, CARGO_CLASS, COUNTRY_CODE, GROSS_AMOUNT FROM ELW.REINSURANCE_HOLD WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

}
