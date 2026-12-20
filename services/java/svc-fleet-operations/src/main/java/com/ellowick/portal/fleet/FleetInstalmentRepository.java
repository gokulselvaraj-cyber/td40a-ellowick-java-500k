/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetInstalmentRepository - generated from the policy administration domain model; maintained by hand since 2013-07-16.
 */
package com.ellowick.portal.fleet;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives fleet instalment for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2002-04-21
 */
@Repository
public class FleetInstalmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetInstalment> MAPPER = (rs, row) -> {
        FleetInstalment entity = new FleetInstalment();
        entity.setInstalmentNo(rs.getString("INSTALMENT_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public FleetInstalmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetInstalment> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetInstalment> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInstalment> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetInstalment> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetInstalment> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInstalment> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetInstalment> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetInstalment> findByContainerCount(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetInstalment> findByContainerCount2(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetInstalment> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetInstalment> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInstalment> findByQuantity(int quantity) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetInstalment> findByContainerCount3(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetInstalment> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetInstalment> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetInstalment> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInstalment> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetInstalment> findByQuantity2(int quantity) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetInstalment> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInstalment> findByVesselName(String vesselName) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetInstalment> findByContainerCount4(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetInstalment> findByContainerCount5(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetInstalment> findByQuantity3(int quantity) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetInstalment> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetInstalment> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetInstalment> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetInstalment> findByContainerCount6(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetInstalment> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetInstalment> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetInstalment> findByFleetRef(String fleetRef) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetInstalment> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, FLEET_REF, CANCELLED_FLAG, RESERVE_AMOUNT, UPDATED_TS FROM ELW.FLEET_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
