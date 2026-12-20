/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoExclusionRepository - generated from the policy administration domain model; maintained by hand since 1996-03-13.
 */
package com.ellowick.portal.cargo;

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
 * Component that reports on cargo exclusion when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 1998-11-07
 */
@Repository
public class CargoExclusionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoExclusion> MAPPER = (rs, row) -> {
        CargoExclusion entity = new CargoExclusion();
        entity.setExclusionNo(rs.getString("EXCLUSION_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public CargoExclusionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoExclusion> findByPerilCode(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoExclusion> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoExclusion> findByPerilCode2(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoExclusion> findByBrokerRef(String brokerRef) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoExclusion> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoExclusion> findByCargoRef(String cargoRef) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoExclusion> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoExclusion> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoExclusion> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoExclusion> findByPerilCode3(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoExclusion> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoExclusion> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoExclusion> findByPerilCode4(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoExclusion> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoExclusion> findByPerilCode5(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoExclusion> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoExclusion> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoExclusion> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoExclusion> findByPerilCode6(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoExclusion> findByExclusionNo(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<CargoExclusion> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoExclusion> findByExclusionNo2(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<CargoExclusion> findByCargoRef2(String cargoRef) {
        String sql = "SELECT EXCLUSION_NO, CARGO_REF, NET_AMOUNT, CREATED_TS, PERIL_CODE FROM ELW.CARGO_EXCLUSION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

}
