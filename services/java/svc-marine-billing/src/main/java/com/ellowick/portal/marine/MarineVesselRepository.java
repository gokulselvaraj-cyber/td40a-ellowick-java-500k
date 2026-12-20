/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineVesselRepository - generated from the policy administration domain model; maintained by hand since 2005-03-14.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles marine vessel for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2019-12-18
 */
@Repository
public class MarineVesselRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineVessel> MAPPER = (rs, row) -> {
        MarineVessel entity = new MarineVessel();
        entity.setVesselNo(rs.getString("VESSEL_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        return entity;
    };

    public MarineVesselRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineVessel> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineVessel> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineVessel> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineVessel> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineVessel> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineVessel> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineVessel> findByVesselName(String vesselName) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineVessel> findByCreatedBy(String createdBy) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineVessel> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineVessel> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineVessel> findByRemarks(String remarks) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineVessel> findByRemarks2(String remarks) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineVessel> findByVoyageRef(String voyageRef) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineVessel> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineVessel> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineVessel> findByVesselNo(String vesselNo) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<MarineVessel> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineVessel> findByVesselName2(String vesselName) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineVessel> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT VESSEL_NO, MARINE_REF, REMARKS, VOYAGE_REF, CONTAINER_COUNT FROM ELW.MARINE_VESSEL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
