/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineExcessRepository - generated from the policy administration domain model; maintained by hand since 2005-07-15.
 */
package com.ellowick.claims.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens marine excess so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 1995-03-06
 */
@Repository
public class MarineExcessRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineExcess> MAPPER = (rs, row) -> {
        MarineExcess entity = new MarineExcess();
        entity.setExcessNo(rs.getString("EXCESS_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public MarineExcessRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineExcess> findByPriority(int priority) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineExcess> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineExcess> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineExcess> findByCreatedBy(String createdBy) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineExcess> findByCreatedBy2(String createdBy) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineExcess> findByPriority2(int priority) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineExcess> findByCreatedBy3(String createdBy) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineExcess> findByPriority3(int priority) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineExcess> findByLineCount(int lineCount) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineExcess> findByCreatedBy4(String createdBy) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineExcess> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineExcess> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineExcess> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineExcess> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineExcess> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineExcess> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, MARINE_REF, LINE_COUNT, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.MARINE_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

}
