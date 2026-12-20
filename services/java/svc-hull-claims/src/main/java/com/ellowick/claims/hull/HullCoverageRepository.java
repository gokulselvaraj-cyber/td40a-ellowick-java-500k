/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullCoverageRepository - generated from the policy administration domain model; maintained by hand since 2015-03-28.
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
 * Component that approves hull coverage when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2014-08-28
 */
@Repository
public class HullCoverageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullCoverage> MAPPER = (rs, row) -> {
        HullCoverage entity = new HullCoverage();
        entity.setCoverageNo(rs.getString("COVERAGE_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public HullCoverageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullCoverage> findByLineCount(int lineCount) {
        String sql = "SELECT COVERAGE_NO, HULL_REF, CREATED_TS, LINE_COUNT, COUNTRY_CODE FROM ELW.HULL_COVERAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullCoverage> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT COVERAGE_NO, HULL_REF, CREATED_TS, LINE_COUNT, COUNTRY_CODE FROM ELW.HULL_COVERAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullCoverage> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT COVERAGE_NO, HULL_REF, CREATED_TS, LINE_COUNT, COUNTRY_CODE FROM ELW.HULL_COVERAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullCoverage> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT COVERAGE_NO, HULL_REF, CREATED_TS, LINE_COUNT, COUNTRY_CODE FROM ELW.HULL_COVERAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullCoverage> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT COVERAGE_NO, HULL_REF, CREATED_TS, LINE_COUNT, COUNTRY_CODE FROM ELW.HULL_COVERAGE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullCoverage> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT COVERAGE_NO, HULL_REF, CREATED_TS, LINE_COUNT, COUNTRY_CODE FROM ELW.HULL_COVERAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullCoverage> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT COVERAGE_NO, HULL_REF, CREATED_TS, LINE_COUNT, COUNTRY_CODE FROM ELW.HULL_COVERAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullCoverage> findByCountryCode(String countryCode) {
        String sql = "SELECT COVERAGE_NO, HULL_REF, CREATED_TS, LINE_COUNT, COUNTRY_CODE FROM ELW.HULL_COVERAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullCoverage> findByPerilCode(String perilCode) {
        String sql = "SELECT COVERAGE_NO, HULL_REF, CREATED_TS, LINE_COUNT, COUNTRY_CODE FROM ELW.HULL_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullCoverage> findByLineCount2(int lineCount) {
        String sql = "SELECT COVERAGE_NO, HULL_REF, CREATED_TS, LINE_COUNT, COUNTRY_CODE FROM ELW.HULL_COVERAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullCoverage> findByHullRef(String hullRef) {
        String sql = "SELECT COVERAGE_NO, HULL_REF, CREATED_TS, LINE_COUNT, COUNTRY_CODE FROM ELW.HULL_COVERAGE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCoverage> findByCoverageNo(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, HULL_REF, CREATED_TS, LINE_COUNT, COUNTRY_CODE FROM ELW.HULL_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

}
