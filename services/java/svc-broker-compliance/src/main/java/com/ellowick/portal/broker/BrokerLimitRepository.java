/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerLimitRepository - generated from the policy administration domain model; maintained by hand since 2025-10-09.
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
 * Component that screens broker limit ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2017-03-03
 */
@Repository
public class BrokerLimitRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerLimit> MAPPER = (rs, row) -> {
        BrokerLimit entity = new BrokerLimit();
        entity.setLimitNo(rs.getString("LIMIT_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public BrokerLimitRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerLimit> findByVesselName(String vesselName) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerLimit> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerLimit> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerLimit> findByCountryCode(String countryCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerLimit> findByCountryCode2(String countryCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerLimit> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerLimit> findByLimitNo(String limitNo) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<BrokerLimit> findByLimitNo2(String limitNo) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<BrokerLimit> findByVesselName2(String vesselName) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerLimit> findByBrokerRef(String brokerRef) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerLimit> findByLimitNo3(String limitNo) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<BrokerLimit> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerLimit> findByCountryCode3(String countryCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerLimit> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerLimit> findByQuantity(int quantity) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerLimit> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerLimit> findByStatusCode(String statusCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerLimit> findByCountryCode4(String countryCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerLimit> findByLimitNo4(String limitNo) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<BrokerLimit> findByCountryCode5(String countryCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerLimit> findByPriority(int priority) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerLimit> findByQuantity2(int quantity) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerLimit> findByCountryCode6(String countryCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerLimit> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerLimit> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerLimit> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerLimit> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerLimit> findByPriority2(int priority) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerLimit> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerLimit> findByQuantity3(int quantity) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerLimit> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerLimit> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerLimit> findByStatusCode2(String statusCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerLimit> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerLimit> findByLimitNo5(String limitNo) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<BrokerLimit> findByCountryCode7(String countryCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerLimit> findByLimitNo6(String limitNo) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<BrokerLimit> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerLimit> findByVesselName3(String vesselName) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerLimit> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerLimit> findByStatusCode3(String statusCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerLimit> findByCountryCode8(String countryCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerLimit> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerLimit> findByCountryCode9(String countryCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerLimit> findByStatusCode4(String statusCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerLimit> findByStatusCode5(String statusCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerLimit> findByCargoClass(String cargoClass) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerLimit> findByLimitNo7(String limitNo) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<BrokerLimit> findByLimitNo8(String limitNo) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<BrokerLimit> findByQuantity4(int quantity) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerLimit> findByVesselName4(String vesselName) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerLimit> findByPriority3(int priority) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerLimit> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerLimit> findByVesselName5(String vesselName) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerLimit> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerLimit> findByCargoClass2(String cargoClass) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerLimit> findByQuantity5(int quantity) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerLimit> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerLimit> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerLimit> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerLimit> findByQuantity6(int quantity) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerLimit> findByCargoClass3(String cargoClass) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerLimit> findByCountryCode10(String countryCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerLimit> findByCountryCode11(String countryCode) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerLimit> findByVesselName6(String vesselName) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerLimit> findByVesselName7(String vesselName) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerLimit> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerLimit> findByLimitNo9(String limitNo) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<BrokerLimit> findByCargoClass4(String cargoClass) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerLimit> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerLimit> findByPriority4(int priority) {
        String sql = "SELECT LIMIT_NO, BROKER_REF, RESERVE_AMOUNT, RATE_PCT, TAX_AMOUNT FROM ELW.BROKER_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
