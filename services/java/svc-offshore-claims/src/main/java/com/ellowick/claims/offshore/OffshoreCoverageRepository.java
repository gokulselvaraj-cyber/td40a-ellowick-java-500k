/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreCoverageRepository - generated from the policy administration domain model; maintained by hand since 2013-11-27.
 */
package com.ellowick.claims.offshore;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates offshore coverage for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2006-02-07
 */
@Repository
public class OffshoreCoverageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreCoverage> MAPPER = (rs, row) -> {
        OffshoreCoverage entity = new OffshoreCoverage();
        entity.setCoverageNo(rs.getString("COVERAGE_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public OffshoreCoverageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreCoverage> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreCoverage> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreCoverage> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreCoverage> findByContainerCount(int containerCount) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreCoverage> findByStatusCode(String statusCode) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreCoverage> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreCoverage> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreCoverage> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreCoverage> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreCoverage> findByStatusCode2(String statusCode) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreCoverage> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreCoverage> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreCoverage> findByStatusCode3(String statusCode) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreCoverage> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreCoverage> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreCoverage> findByStatusCode4(String statusCode) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreCoverage> findByStatusCode5(String statusCode) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreCoverage> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreCoverage> findByContainerCount2(int containerCount) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreCoverage> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreCoverage> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreCoverage> findByCoverageNo(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<OffshoreCoverage> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreCoverage> findByCountryCode(String countryCode) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreCoverage> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreCoverage> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCoverage> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreCoverage> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreCoverage> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreCoverage> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreCoverage> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreCoverage> findByCountryCode2(String countryCode) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreCoverage> findByContainerCount3(int containerCount) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreCoverage> findByCountryCode3(String countryCode) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreCoverage> findByCountryCode4(String countryCode) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreCoverage> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreCoverage> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreCoverage> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreCoverage> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCoverage> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCoverage> findByContainerCount4(int containerCount) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreCoverage> findByContainerCount5(int containerCount) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreCoverage> findByCoverageNo2(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<OffshoreCoverage> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreCoverage> findByCoverageNo3(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<OffshoreCoverage> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreCoverage> findByStatusCode6(String statusCode) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreCoverage> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreCoverage> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreCoverage> findBySumInsured8(BigDecimal sumInsured) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreCoverage> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreCoverage> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, OFFSHORE_REF, UPDATED_TS, CONTAINER_COUNT, LIEN_FLAG FROM ELW.OFFSHORE_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

}
