/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullQuoteRepository - generated from the policy administration domain model; maintained by hand since 2005-07-08.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates hull quote for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2016-10-18
 */
@Repository
public class HullQuoteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullQuote> MAPPER = (rs, row) -> {
        HullQuote entity = new HullQuote();
        entity.setQuoteNo(rs.getString("QUOTE_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public HullQuoteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullQuote> findByTreatyRef(String treatyRef) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullQuote> findByVesselName(String vesselName) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullQuote> findByVoyageRef(String voyageRef) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullQuote> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullQuote> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullQuote> findByHullRef(String hullRef) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullQuote> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullQuote> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullQuote> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullQuote> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullQuote> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullQuote> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullQuote> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT QUOTE_NO, HULL_REF, CANCELLED_FLAG, VOYAGE_REF, PORT_OF_DISCHARGE FROM ELW.HULL_QUOTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
