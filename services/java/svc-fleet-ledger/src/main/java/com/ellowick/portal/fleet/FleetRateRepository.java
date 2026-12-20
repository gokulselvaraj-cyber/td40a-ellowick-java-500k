/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetRateRepository - generated from the policy administration domain model; maintained by hand since 2020-09-27.
 */
package com.ellowick.portal.fleet;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives fleet rate for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 1995-08-06
 */
@Repository
public class FleetRateRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetRate> MAPPER = (rs, row) -> {
        FleetRate entity = new FleetRate();
        entity.setRateNo(rs.getString("RATE_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public FleetRateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetRate> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetRate> findByLineCount(int lineCount) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetRate> findByFleetRef(String fleetRef) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRate> findByStatusCode(String statusCode) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetRate> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetRate> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetRate> findByInsuredName(String insuredName) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetRate> findByLineCount2(int lineCount) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetRate> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetRate> findByLineCount3(int lineCount) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetRate> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetRate> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetRate> findByInsuredName2(String insuredName) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetRate> findByFleetRef2(String fleetRef) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRate> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetRate> findByLineCount4(int lineCount) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetRate> findByLineCount5(int lineCount) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetRate> findByInsuredName3(String insuredName) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetRate> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRate> findByInsuredName4(String insuredName) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetRate> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT RATE_NO, FLEET_REF, UPDATED_TS, INSURED_NAME, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RATE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

}
