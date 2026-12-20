/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetTreatyRepository - generated from the policy administration domain model; maintained by hand since 1994-05-18.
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
 * Component that recalculates fleet treaty when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2020-01-06
 */
@Repository
public class FleetTreatyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetTreaty> MAPPER = (rs, row) -> {
        FleetTreaty entity = new FleetTreaty();
        entity.setTreatyNo(rs.getString("TREATY_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public FleetTreatyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetTreaty> findByPriority(int priority) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetTreaty> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetTreaty> findByTreatyNo(String treatyNo) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<FleetTreaty> findByTreatyNo2(String treatyNo) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<FleetTreaty> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetTreaty> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetTreaty> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetTreaty> findByRemarks(String remarks) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetTreaty> findByCargoClass(String cargoClass) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetTreaty> findByCargoClass2(String cargoClass) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetTreaty> findByPriority2(int priority) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetTreaty> findByStatusCode(String statusCode) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetTreaty> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetTreaty> findByRemarks2(String remarks) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetTreaty> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetTreaty> findByStatusCode2(String statusCode) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetTreaty> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetTreaty> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetTreaty> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetTreaty> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT TREATY_NO, FLEET_REF, PRIORITY, UPDATED_TS, STATUS_CODE FROM ELW.FLEET_TREATY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
