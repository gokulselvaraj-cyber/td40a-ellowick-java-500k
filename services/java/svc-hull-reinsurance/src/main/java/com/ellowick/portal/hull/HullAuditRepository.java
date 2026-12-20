/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullAuditRepository - generated from the policy administration domain model; maintained by hand since 2020-07-17.
 */
package com.ellowick.portal.hull;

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
 * Component that loads hull audit for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2017-02-11
 */
@Repository
public class HullAuditRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullAudit> MAPPER = (rs, row) -> {
        HullAudit entity = new HullAudit();
        entity.setAuditNo(rs.getString("AUDIT_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public HullAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullAudit> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullAudit> findByVoyageRef(String voyageRef) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullAudit> findByAuditNo(String auditNo) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<HullAudit> findByLineCount(int lineCount) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullAudit> findByAuditNo2(String auditNo) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<HullAudit> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullAudit> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullAudit> findByVesselName(String vesselName) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullAudit> findByCargoClass(String cargoClass) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullAudit> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullAudit> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullAudit> findByCargoClass2(String cargoClass) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullAudit> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullAudit> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullAudit> findByAuditNo3(String auditNo) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<HullAudit> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullAudit> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullAudit> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullAudit> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullAudit> findByAuditNo4(String auditNo) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<HullAudit> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullAudit> findByVesselName2(String vesselName) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullAudit> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullAudit> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullAudit> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT AUDIT_NO, HULL_REF, CARGO_CLASS, LINE_COUNT, CREATED_TS FROM ELW.HULL_AUDIT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

}
