/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitRouteRepository - generated from the policy administration domain model; maintained by hand since 2021-11-11.
 */
package com.ellowick.claims.transit;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives transit route for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 1994-04-24
 */
@Repository
public class TransitRouteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitRoute> MAPPER = (rs, row) -> {
        TransitRoute entity = new TransitRoute();
        entity.setRouteNo(rs.getString("ROUTE_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public TransitRouteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitRoute> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitRoute> findByLineCount(int lineCount) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<TransitRoute> findByPriority(int priority) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitRoute> findByTransitRef(String transitRef) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitRoute> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitRoute> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitRoute> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitRoute> findByTransitRef2(String transitRef) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitRoute> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitRoute> findByPriority2(int priority) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitRoute> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitRoute> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitRoute> findByPriority3(int priority) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitRoute> findByLineCount2(int lineCount) {
        String sql = "SELECT ROUTE_NO, TRANSIT_REF, RATE_PCT, BROKER_REF, PRIORITY FROM ELW.TRANSIT_ROUTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

}
