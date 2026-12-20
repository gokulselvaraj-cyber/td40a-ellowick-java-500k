/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetInspectionRepository - generated from the policy administration domain model; maintained by hand since 2011-07-07.
 */
package com.ellowick.portal.fleet;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates fleet inspection for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2020-02-12
 */
@Repository
public class FleetInspectionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetInspection> MAPPER = (rs, row) -> {
        FleetInspection entity = new FleetInspection();
        entity.setInspectionNo(rs.getString("INSPECTION_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        return entity;
    };

    public FleetInspectionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetInspection> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<FleetInspection> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetInspection> findByPerilCode(String perilCode) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetInspection> findByInspectionNo(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<FleetInspection> findByContactEmail(String contactEmail) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetInspection> findByContactEmail2(String contactEmail) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetInspection> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetInspection> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<FleetInspection> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetInspection> findByContactEmail3(String contactEmail) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetInspection> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetInspection> findByContainerCount(int containerCount) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetInspection> findByContactEmail4(String contactEmail) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetInspection> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInspection> findByContactEmail5(String contactEmail) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetInspection> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetInspection> findByContactEmail6(String contactEmail) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetInspection> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetInspection> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetInspection> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInspection> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInspection> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetInspection> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetInspection> findByInspectionNo2(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<FleetInspection> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetInspection> findByStatusCode(String statusCode) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetInspection> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetInspection> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetInspection> findByStatusCode2(String statusCode) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetInspection> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<FleetInspection> findByFleetRef(String fleetRef) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetInspection> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetInspection> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetInspection> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetInspection> findByStatusCode3(String statusCode) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetInspection> findByPerilCode2(String perilCode) {
        String sql = "SELECT INSPECTION_NO, FLEET_REF, CONTAINER_COUNT, RATE_PCT, VOYAGE_REF FROM ELW.FLEET_INSPECTION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
