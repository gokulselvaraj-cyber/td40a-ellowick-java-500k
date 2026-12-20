/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetAllocationRepository - generated from the policy administration domain model; maintained by hand since 2016-07-15.
 */
package com.ellowick.portal.fleet;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches fleet allocation for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2024-02-04
 */
@Repository
public class FleetAllocationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetAllocation> MAPPER = (rs, row) -> {
        FleetAllocation entity = new FleetAllocation();
        entity.setAllocationNo(rs.getString("ALLOCATION_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public FleetAllocationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetAllocation> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetAllocation> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetAllocation> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetAllocation> findByCargoClass(String cargoClass) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetAllocation> findByLineCount(int lineCount) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetAllocation> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetAllocation> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetAllocation> findByFleetRef(String fleetRef) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetAllocation> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetAllocation> findByLineCount2(int lineCount) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetAllocation> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetAllocation> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetAllocation> findByFleetRef2(String fleetRef) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetAllocation> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetAllocation> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetAllocation> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetAllocation> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetAllocation> findByLineCount3(int lineCount) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetAllocation> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetAllocation> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetAllocation> findByContainerCount(int containerCount) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetAllocation> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetAllocation> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetAllocation> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetAllocation> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT ALLOCATION_NO, FLEET_REF, EFFECTIVE_DATE, CARGO_CLASS, CREATED_TS FROM ELW.FLEET_ALLOCATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
