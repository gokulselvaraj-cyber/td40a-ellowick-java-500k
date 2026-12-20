/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitShipmentRepository - generated from the policy administration domain model; maintained by hand since 2007-07-20.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates transit shipment once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2021-11-28
 */
@Repository
public class TransitShipmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitShipment> MAPPER = (rs, row) -> {
        TransitShipment entity = new TransitShipment();
        entity.setShipmentNo(rs.getString("SHIPMENT_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        return entity;
    };

    public TransitShipmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitShipment> findByVesselName(String vesselName) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitShipment> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitShipment> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitShipment> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitShipment> findByVesselName2(String vesselName) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitShipment> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitShipment> findByShipmentNo(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<TransitShipment> findByCargoClass(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitShipment> findByShipmentNo2(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<TransitShipment> findByTransitRef(String transitRef) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitShipment> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitShipment> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitShipment> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitShipment> findByTransitRef2(String transitRef) {
        String sql = "SELECT SHIPMENT_NO, TRANSIT_REF, VESSEL_NAME, SUM_INSURED, EXPIRY_DATE FROM ELW.TRANSIT_SHIPMENT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

}
