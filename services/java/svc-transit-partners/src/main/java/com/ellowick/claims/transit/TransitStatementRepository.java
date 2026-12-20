/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitStatementRepository - generated from the policy administration domain model; maintained by hand since 2014-11-18.
 */
package com.ellowick.claims.transit;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads transit statement before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2005-04-26
 */
@Repository
public class TransitStatementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitStatement> MAPPER = (rs, row) -> {
        TransitStatement entity = new TransitStatement();
        entity.setStatementNo(rs.getString("STATEMENT_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public TransitStatementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitStatement> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitStatement> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitStatement> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitStatement> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitStatement> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitStatement> findByCountryCode(String countryCode) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitStatement> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitStatement> findByStatusCode(String statusCode) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitStatement> findByStatementNo(String statementNo) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<TransitStatement> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitStatement> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitStatement> findByBrokerRef(String brokerRef) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitStatement> findByTransitRef(String transitRef) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitStatement> findByVesselName(String vesselName) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitStatement> findByPerilCode(String perilCode) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitStatement> findByVesselName2(String vesselName) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitStatement> findByCountryCode2(String countryCode) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitStatement> findByPerilCode2(String perilCode) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitStatement> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitStatement> findByStatusCode2(String statusCode) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitStatement> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitStatement> findByPerilCode3(String perilCode) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitStatement> findByTransitRef2(String transitRef) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitStatement> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitStatement> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitStatement> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitStatement> findByTransitRef3(String transitRef) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitStatement> findByPerilCode4(String perilCode) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitStatement> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitStatement> findByContainerCount(int containerCount) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitStatement> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitStatement> findByPerilCode5(String perilCode) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitStatement> findByStatementNo2(String statementNo) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<TransitStatement> findByStatusCode3(String statusCode) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitStatement> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitStatement> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitStatement> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitStatement> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitStatement> findByVesselName3(String vesselName) {
        String sql = "SELECT STATEMENT_NO, TRANSIT_REF, PORT_OF_DISCHARGE, COUNTRY_CODE, BROKER_REF FROM ELW.TRANSIT_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

}
