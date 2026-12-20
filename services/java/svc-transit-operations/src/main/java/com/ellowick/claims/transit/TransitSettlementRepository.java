/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitSettlementRepository - generated from the policy administration domain model; maintained by hand since 2005-01-15.
 */
package com.ellowick.claims.transit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles transit settlement ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2018-07-18
 */
@Repository
public class TransitSettlementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitSettlement> MAPPER = (rs, row) -> {
        TransitSettlement entity = new TransitSettlement();
        entity.setSettlementNo(rs.getString("SETTLEMENT_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public TransitSettlementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitSettlement> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitSettlement> findByCountryCode(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitSettlement> findByPriority(int priority) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitSettlement> findByPriority2(int priority) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitSettlement> findByCountryCode2(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitSettlement> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitSettlement> findByCountryCode3(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitSettlement> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitSettlement> findByVesselName(String vesselName) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitSettlement> findByCountryCode4(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitSettlement> findByVesselName2(String vesselName) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitSettlement> findByPriority3(int priority) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitSettlement> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitSettlement> findByPriority4(int priority) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitSettlement> findByCountryCode5(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitSettlement> findByCountryCode6(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitSettlement> findByPriority5(int priority) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitSettlement> findByPriority6(int priority) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitSettlement> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitSettlement> findByPriority7(int priority) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitSettlement> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitSettlement> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitSettlement> findByPriority8(int priority) {
        String sql = "SELECT SETTLEMENT_NO, TRANSIT_REF, DEDUCTIBLE_AMOUNT, REMARKS, BROKER_REF FROM ELW.TRANSIT_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
