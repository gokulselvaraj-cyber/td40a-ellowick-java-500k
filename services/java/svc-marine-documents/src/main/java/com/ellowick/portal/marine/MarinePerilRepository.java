/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarinePerilRepository - generated from the policy administration domain model; maintained by hand since 1995-02-21.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates marine peril after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2023-11-15
 */
@Repository
public class MarinePerilRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarinePeril> MAPPER = (rs, row) -> {
        MarinePeril entity = new MarinePeril();
        entity.setPerilNo(rs.getString("PERIL_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public MarinePerilRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarinePeril> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarinePeril> findByPriority(int priority) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarinePeril> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarinePeril> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarinePeril> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarinePeril> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarinePeril> findByPerilNo(String perilNo) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<MarinePeril> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarinePeril> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarinePeril> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarinePeril> findByPerilNo2(String perilNo) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<MarinePeril> findByLineCount(int lineCount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePeril> findByLineCount2(int lineCount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePeril> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarinePeril> findByLineCount3(int lineCount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePeril> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarinePeril> findByVesselName(String vesselName) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarinePeril> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarinePeril> findByPriority2(int priority) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarinePeril> findByLineCount4(int lineCount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePeril> findByPerilNo3(String perilNo) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<MarinePeril> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarinePeril> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarinePeril> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarinePeril> findByMarineRef(String marineRef) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarinePeril> findByPerilNo4(String perilNo) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<MarinePeril> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarinePeril> findByLineCount5(int lineCount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePeril> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarinePeril> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarinePeril> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarinePeril> findByTreatyRef(String treatyRef) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarinePeril> findByLineCount6(int lineCount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePeril> findByMarineRef2(String marineRef) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarinePeril> findByPerilNo5(String perilNo) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<MarinePeril> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarinePeril> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT PERIL_NO, MARINE_REF, RATE_PCT, SETTLEMENT_DATE, VESSEL_NAME FROM ELW.MARINE_PERIL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
