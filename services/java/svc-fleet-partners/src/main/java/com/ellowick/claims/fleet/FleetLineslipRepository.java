/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetLineslipRepository - generated from the policy administration domain model; maintained by hand since 1997-06-09.
 */
package com.ellowick.claims.fleet;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses fleet lineslip for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2006-12-27
 */
@Repository
public class FleetLineslipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetLineslip> MAPPER = (rs, row) -> {
        FleetLineslip entity = new FleetLineslip();
        entity.setLineslipNo(rs.getString("LINESLIP_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public FleetLineslipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetLineslip> findByCountryCode(String countryCode) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetLineslip> findByStatusCode(String statusCode) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetLineslip> findByCountryCode2(String countryCode) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetLineslip> findByCountryCode3(String countryCode) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetLineslip> findByQuantity(int quantity) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetLineslip> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetLineslip> findByVoyageRef(String voyageRef) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetLineslip> findByLineslipNo(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<FleetLineslip> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetLineslip> findByStatusCode2(String statusCode) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetLineslip> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetLineslip> findByVesselName(String vesselName) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetLineslip> findByVesselName2(String vesselName) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetLineslip> findByCreatedBy(String createdBy) {
        String sql = "SELECT LINESLIP_NO, FLEET_REF, VOYAGE_REF, VESSEL_NAME, UPDATED_TS FROM ELW.FLEET_LINESLIP WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
