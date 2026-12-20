/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityExclusionRepository - generated from the policy administration domain model; maintained by hand since 2012-12-15.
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
 * Component that reports on liability exclusion ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2012-03-22
 */
@Repository
public class LiabilityExclusionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityExclusion> MAPPER = (rs, row) -> {
        LiabilityExclusion entity = new LiabilityExclusion();
        entity.setExclusionNo(rs.getString("EXCLUSION_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public LiabilityExclusionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityExclusion> findByCountryCode(String countryCode) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityExclusion> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<LiabilityExclusion> findByTreatyRef(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityExclusion> findByCountryCode2(String countryCode) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityExclusion> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityExclusion> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityExclusion> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityExclusion> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityExclusion> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityExclusion> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityExclusion> findByExclusionNo(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<LiabilityExclusion> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityExclusion> findByLineCount(int lineCount) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityExclusion> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityExclusion> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityExclusion> findByCargoClass(String cargoClass) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityExclusion> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityExclusion> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityExclusion> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityExclusion> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityExclusion> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityExclusion> findByLineCount2(int lineCount) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityExclusion> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityExclusion> findByExclusionNo2(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<LiabilityExclusion> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityExclusion> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<LiabilityExclusion> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityExclusion> findByCountryCode3(String countryCode) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityExclusion> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityExclusion> findByExclusionNo3(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<LiabilityExclusion> findByCargoClass2(String cargoClass) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityExclusion> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityExclusion> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityExclusion> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityExclusion> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityExclusion> findByCargoClass3(String cargoClass) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityExclusion> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityExclusion> findByCargoClass4(String cargoClass) {
        String sql = "SELECT EXCLUSION_NO, LIABILITY_REF, RATE_PCT, CANCELLED_FLAG, UPDATED_TS FROM ELW.LIABILITY_EXCLUSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

}
