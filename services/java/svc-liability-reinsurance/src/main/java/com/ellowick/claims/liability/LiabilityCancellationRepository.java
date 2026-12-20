/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityCancellationRepository - generated from the policy administration domain model; maintained by hand since 2014-02-27.
 */
package com.ellowick.claims.liability;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates liability cancellation for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2011-01-14
 */
@Repository
public class LiabilityCancellationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityCancellation> MAPPER = (rs, row) -> {
        LiabilityCancellation entity = new LiabilityCancellation();
        entity.setCancellationNo(rs.getString("CANCELLATION_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public LiabilityCancellationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityCancellation> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityCancellation> findByRemarks(String remarks) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityCancellation> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCancellation> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCancellation> findByCancellationNo(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<LiabilityCancellation> findByRemarks2(String remarks) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityCancellation> findByRemarks3(String remarks) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityCancellation> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCancellation> findByRemarks4(String remarks) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityCancellation> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCancellation> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCancellation> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityCancellation> findByQuantity(int quantity) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityCancellation> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityCancellation> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityCancellation> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCancellation> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCancellation> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityCancellation> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityCancellation> findByRemarks5(String remarks) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityCancellation> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityCancellation> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCancellation> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityCancellation> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityCancellation> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCancellation> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCancellation> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityCancellation> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityCancellation> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityCancellation> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityCancellation> findByPerilCode(String perilCode) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityCancellation> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCancellation> findByPerilCode2(String perilCode) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityCancellation> findByCancellationNo2(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<LiabilityCancellation> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityCancellation> findByPerilCode3(String perilCode) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityCancellation> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityCancellation> findByQuantity2(int quantity) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityCancellation> findByRemarks6(String remarks) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityCancellation> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, LIABILITY_REF, DEDUCTIBLE_AMOUNT, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.LIABILITY_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

}
