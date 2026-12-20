/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoVesselRepository - generated from the policy administration domain model; maintained by hand since 2001-02-17.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates cargo vessel for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2009-08-10
 */
@Repository
public class CargoVesselRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoVessel> MAPPER = (rs, row) -> {
        CargoVessel entity = new CargoVessel();
        entity.setVesselNo(rs.getString("VESSEL_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        return entity;
    };

    public CargoVesselRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoVessel> findByCargoRef(String cargoRef) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoVessel> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoVessel> findByVesselName(String vesselName) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoVessel> findByPerilCode(String perilCode) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoVessel> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoVessel> findByVesselName2(String vesselName) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoVessel> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoVessel> findByVoyageRef(String voyageRef) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoVessel> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoVessel> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoVessel> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoVessel> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoVessel> findByVesselName3(String vesselName) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoVessel> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoVessel> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoVessel> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoVessel> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoVessel> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoVessel> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoVessel> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoVessel> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoVessel> findByCargoRef2(String cargoRef) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoVessel> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoVessel> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoVessel> findByPerilCode2(String perilCode) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoVessel> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoVessel> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoVessel> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoVessel> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoVessel> findByCargoRef3(String cargoRef) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoVessel> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoVessel> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoVessel> findByPerilCode3(String perilCode) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoVessel> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoVessel> findByCargoRef4(String cargoRef) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoVessel> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoVessel> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoVessel> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoVessel> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoVessel> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoVessel> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT VESSEL_NO, CARGO_REF, PERIL_CODE, NET_AMOUNT, CREATED_TS FROM ELW.CARGO_VESSEL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
