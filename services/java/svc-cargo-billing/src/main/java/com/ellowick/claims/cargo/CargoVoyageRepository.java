/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoVoyageRepository - generated from the policy administration domain model; maintained by hand since 1998-03-07.
 */
package com.ellowick.claims.cargo;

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
 * Component that loads cargo voyage for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2015-02-16
 */
@Repository
public class CargoVoyageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoVoyage> MAPPER = (rs, row) -> {
        CargoVoyage entity = new CargoVoyage();
        entity.setVoyageNo(rs.getString("VOYAGE_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public CargoVoyageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoVoyage> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoVoyage> findByCreatedBy(String createdBy) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoVoyage> findByCargoRef(String cargoRef) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoVoyage> findByRemarks(String remarks) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoVoyage> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoVoyage> findByCreatedBy2(String createdBy) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoVoyage> findByContainerCount(int containerCount) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoVoyage> findByPerilCode(String perilCode) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoVoyage> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoVoyage> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoVoyage> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoVoyage> findByPerilCode2(String perilCode) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoVoyage> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoVoyage> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoVoyage> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoVoyage> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoVoyage> findByVoyageNo(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<CargoVoyage> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, CARGO_REF, CREATED_BY, APPROVED_FLAG, SUM_INSURED FROM ELW.CARGO_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

}
