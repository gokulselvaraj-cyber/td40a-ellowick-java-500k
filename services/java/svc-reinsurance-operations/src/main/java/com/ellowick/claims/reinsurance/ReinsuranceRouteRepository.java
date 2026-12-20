/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceRouteRepository - generated from the policy administration domain model; maintained by hand since 2014-11-14.
 */
package com.ellowick.claims.reinsurance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on reinsurance route for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 1999-01-06
 */
@Repository
public class ReinsuranceRouteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceRoute> MAPPER = (rs, row) -> {
        ReinsuranceRoute entity = new ReinsuranceRoute();
        entity.setRouteNo(rs.getString("ROUTE_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public ReinsuranceRouteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceRoute> findByCreatedBy(String createdBy) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceRoute> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceRoute> findByCreatedBy2(String createdBy) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceRoute> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceRoute> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceRoute> findByQuantity(int quantity) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceRoute> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceRoute> findByQuantity2(int quantity) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceRoute> findByRouteNo(String routeNo) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<ReinsuranceRoute> findByCreatedBy3(String createdBy) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceRoute> findByQuantity3(int quantity) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceRoute> findByVesselName(String vesselName) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRoute> findByRouteNo2(String routeNo) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<ReinsuranceRoute> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceRoute> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ReinsuranceRoute> findByCreatedBy4(String createdBy) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceRoute> findByCreatedBy5(String createdBy) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceRoute> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceRoute> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceRoute> findByQuantity4(int quantity) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceRoute> findByVesselName2(String vesselName) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRoute> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceRoute> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceRoute> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceRoute> findByQuantity5(int quantity) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceRoute> findByVesselName3(String vesselName) {
        String sql = "SELECT ROUTE_NO, REINSURANCE_REF, CREATED_BY, TAX_AMOUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_ROUTE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

}
