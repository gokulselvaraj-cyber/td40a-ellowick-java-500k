/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoSettlementRepository - generated from the policy administration domain model; maintained by hand since 2022-05-14.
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
 * Component that loads cargo settlement ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 1998-12-10
 */
@Repository
public class CargoSettlementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoSettlement> MAPPER = (rs, row) -> {
        CargoSettlement entity = new CargoSettlement();
        entity.setSettlementNo(rs.getString("SETTLEMENT_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public CargoSettlementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoSettlement> findByTreatyRef(String treatyRef) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoSettlement> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoSettlement> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoSettlement> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoSettlement> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoSettlement> findBySettlementNo(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<CargoSettlement> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoSettlement> findByCargoRef(String cargoRef) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoSettlement> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoSettlement> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoSettlement> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoSettlement> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoSettlement> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoSettlement> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoSettlement> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoSettlement> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoSettlement> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoSettlement> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoSettlement> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoSettlement> findByCargoRef2(String cargoRef) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoSettlement> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoSettlement> findBySettlementNo2(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<CargoSettlement> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoSettlement> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoSettlement> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoSettlement> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoSettlement> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoSettlement> findBySettlementNo3(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<CargoSettlement> findBySettlementNo4(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, CARGO_REF, SUM_INSURED, VOYAGE_REF, TAX_AMOUNT FROM ELW.CARGO_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

}
