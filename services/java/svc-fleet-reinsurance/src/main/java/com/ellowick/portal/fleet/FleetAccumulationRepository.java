/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetAccumulationRepository - generated from the policy administration domain model; maintained by hand since 2001-02-14.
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
 * Component that extracts fleet accumulation for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2013-06-25
 */
@Repository
public class FleetAccumulationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetAccumulation> MAPPER = (rs, row) -> {
        FleetAccumulation entity = new FleetAccumulation();
        entity.setAccumulationNo(rs.getString("ACCUMULATION_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public FleetAccumulationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetAccumulation> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetAccumulation> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetAccumulation> findByVoyageRef(String voyageRef) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetAccumulation> findByCountryCode(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetAccumulation> findByQuantity(int quantity) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetAccumulation> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetAccumulation> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetAccumulation> findByAccumulationNo(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<FleetAccumulation> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetAccumulation> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetAccumulation> findByFleetRef(String fleetRef) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetAccumulation> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetAccumulation> findByQuantity2(int quantity) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetAccumulation> findByFleetRef2(String fleetRef) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetAccumulation> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetAccumulation> findByQuantity3(int quantity) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetAccumulation> findByAccumulationNo2(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<FleetAccumulation> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetAccumulation> findByPerilCode(String perilCode) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetAccumulation> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetAccumulation> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetAccumulation> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetAccumulation> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetAccumulation> findByQuantity4(int quantity) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetAccumulation> findByFleetRef3(String fleetRef) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetAccumulation> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetAccumulation> findByFleetRef4(String fleetRef) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetAccumulation> findByAccumulationNo3(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<FleetAccumulation> findByLineCount(int lineCount) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetAccumulation> findByPerilCode2(String perilCode) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetAccumulation> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetAccumulation> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetAccumulation> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetAccumulation> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetAccumulation> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetAccumulation> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetAccumulation> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetAccumulation> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetAccumulation> findByCancelledFlag8(boolean cancelledFlag) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetAccumulation> findByAccumulationNo4(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CREATED_TS FROM ELW.FLEET_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

}
