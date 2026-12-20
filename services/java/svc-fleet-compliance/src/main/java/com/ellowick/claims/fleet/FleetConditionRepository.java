/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetConditionRepository - generated from the policy administration domain model; maintained by hand since 2001-03-24.
 */
package com.ellowick.claims.fleet;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on fleet condition after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2014-09-22
 */
@Repository
public class FleetConditionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetCondition> MAPPER = (rs, row) -> {
        FleetCondition entity = new FleetCondition();
        entity.setConditionNo(rs.getString("CONDITION_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public FleetConditionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetCondition> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetCondition> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetCondition> findByRemarks(String remarks) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetCondition> findByQuantity(int quantity) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetCondition> findByConditionNo(String conditionNo) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<FleetCondition> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetCondition> findByQuantity2(int quantity) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetCondition> findByQuantity3(int quantity) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetCondition> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetCondition> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetCondition> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetCondition> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetCondition> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetCondition> findByConditionNo2(String conditionNo) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<FleetCondition> findByFleetRef(String fleetRef) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCondition> findByFleetRef2(String fleetRef) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCondition> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT CONDITION_NO, FLEET_REF, EFFECTIVE_DATE, QUANTITY, RESERVE_AMOUNT FROM ELW.FLEET_CONDITION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

}
