/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerReserveRepository - generated from the policy administration domain model; maintained by hand since 2006-05-09.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens broker reserve for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2021-08-22
 */
@Repository
public class BrokerReserveRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerReserve> MAPPER = (rs, row) -> {
        BrokerReserve entity = new BrokerReserve();
        entity.setReserveNo(rs.getString("RESERVE_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public BrokerReserveRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerReserve> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerReserve> findByContactEmail(String contactEmail) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerReserve> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerReserve> findByPerilCode(String perilCode) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerReserve> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerReserve> findByVesselName(String vesselName) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerReserve> findByQuantity(int quantity) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerReserve> findByVoyageRef(String voyageRef) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerReserve> findByBrokerRef(String brokerRef) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerReserve> findByVesselName2(String vesselName) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerReserve> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerReserve> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerReserve> findByVesselName3(String vesselName) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerReserve> findByQuantity2(int quantity) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerReserve> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerReserve> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT RESERVE_NO, BROKER_REF, GROSS_WEIGHT_KG, VOYAGE_REF, PERIL_CODE FROM ELW.BROKER_RESERVE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
