/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullSettlementRepository - generated from the policy administration domain model; maintained by hand since 2022-03-08.
 */
package com.ellowick.claims.hull;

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
 * Component that validates hull settlement so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2023-03-09
 */
@Repository
public class HullSettlementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullSettlement> MAPPER = (rs, row) -> {
        HullSettlement entity = new HullSettlement();
        entity.setSettlementNo(rs.getString("SETTLEMENT_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        return entity;
    };

    public HullSettlementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullSettlement> findByCargoClass(String cargoClass) {
        String sql = "SELECT SETTLEMENT_NO, HULL_REF, VESSEL_NAME, RATE_PCT, EFFECTIVE_DATE FROM ELW.HULL_SETTLEMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullSettlement> findByVesselName(String vesselName) {
        String sql = "SELECT SETTLEMENT_NO, HULL_REF, VESSEL_NAME, RATE_PCT, EFFECTIVE_DATE FROM ELW.HULL_SETTLEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullSettlement> findByVesselName2(String vesselName) {
        String sql = "SELECT SETTLEMENT_NO, HULL_REF, VESSEL_NAME, RATE_PCT, EFFECTIVE_DATE FROM ELW.HULL_SETTLEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullSettlement> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT SETTLEMENT_NO, HULL_REF, VESSEL_NAME, RATE_PCT, EFFECTIVE_DATE FROM ELW.HULL_SETTLEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullSettlement> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, HULL_REF, VESSEL_NAME, RATE_PCT, EFFECTIVE_DATE FROM ELW.HULL_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullSettlement> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, HULL_REF, VESSEL_NAME, RATE_PCT, EFFECTIVE_DATE FROM ELW.HULL_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullSettlement> findByTreatyRef(String treatyRef) {
        String sql = "SELECT SETTLEMENT_NO, HULL_REF, VESSEL_NAME, RATE_PCT, EFFECTIVE_DATE FROM ELW.HULL_SETTLEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullSettlement> findByVesselName3(String vesselName) {
        String sql = "SELECT SETTLEMENT_NO, HULL_REF, VESSEL_NAME, RATE_PCT, EFFECTIVE_DATE FROM ELW.HULL_SETTLEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullSettlement> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT SETTLEMENT_NO, HULL_REF, VESSEL_NAME, RATE_PCT, EFFECTIVE_DATE FROM ELW.HULL_SETTLEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullSettlement> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT SETTLEMENT_NO, HULL_REF, VESSEL_NAME, RATE_PCT, EFFECTIVE_DATE FROM ELW.HULL_SETTLEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullSettlement> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT SETTLEMENT_NO, HULL_REF, VESSEL_NAME, RATE_PCT, EFFECTIVE_DATE FROM ELW.HULL_SETTLEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullSettlement> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, HULL_REF, VESSEL_NAME, RATE_PCT, EFFECTIVE_DATE FROM ELW.HULL_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

}
