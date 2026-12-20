/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilitySlipRepository - generated from the policy administration domain model; maintained by hand since 2021-04-26.
 */
package com.ellowick.portal.liability;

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
 * Component that re-rates liability slip so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2004-11-13
 */
@Repository
public class LiabilitySlipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilitySlip> MAPPER = (rs, row) -> {
        LiabilitySlip entity = new LiabilitySlip();
        entity.setSlipNo(rs.getString("SLIP_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public LiabilitySlipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilitySlip> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilitySlip> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilitySlip> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilitySlip> findByCreatedBy(String createdBy) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilitySlip> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilitySlip> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilitySlip> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilitySlip> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilitySlip> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilitySlip> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilitySlip> findByLineCount(int lineCount) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilitySlip> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilitySlip> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilitySlip> findByInsuredName(String insuredName) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilitySlip> findBySlipNo(String slipNo) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<LiabilitySlip> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilitySlip> findByInsuredName2(String insuredName) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilitySlip> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilitySlip> findByInsuredName3(String insuredName) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilitySlip> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilitySlip> findByInsuredName4(String insuredName) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilitySlip> findByInsuredName5(String insuredName) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilitySlip> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilitySlip> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilitySlip> findByCreatedBy2(String createdBy) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilitySlip> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilitySlip> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilitySlip> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilitySlip> findBySlipNo2(String slipNo) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<LiabilitySlip> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilitySlip> findByUpdatedTs8(Instant updatedTs) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilitySlip> findByCreatedBy3(String createdBy) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilitySlip> findByInsuredName6(String insuredName) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilitySlip> findBySlipNo3(String slipNo) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<LiabilitySlip> findBySlipNo4(String slipNo) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<LiabilitySlip> findByLineCount2(int lineCount) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilitySlip> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilitySlip> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilitySlip> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilitySlip> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilitySlip> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilitySlip> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilitySlip> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilitySlip> findByCreatedBy4(String createdBy) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilitySlip> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilitySlip> findByInsuredName7(String insuredName) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilitySlip> findByCreatedBy5(String createdBy) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilitySlip> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilitySlip> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilitySlip> findBySlipNo5(String slipNo) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<LiabilitySlip> findByInsuredName8(String insuredName) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilitySlip> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilitySlip> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilitySlip> findByInsuredName9(String insuredName) {
        String sql = "SELECT SLIP_NO, LIABILITY_REF, RESERVE_AMOUNT, EXPIRY_DATE, RATE_PCT FROM ELW.LIABILITY_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

}
