/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullExclusionRepository - generated from the policy administration domain model; maintained by hand since 1994-12-23.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads hull exclusion for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2024-11-01
 */
@Repository
public class HullExclusionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullExclusion> MAPPER = (rs, row) -> {
        HullExclusion entity = new HullExclusion();
        entity.setExclusionNo(rs.getString("EXCLUSION_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public HullExclusionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullExclusion> findByStatusCode(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullExclusion> findByTreatyRef(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullExclusion> findByCreatedBy(String createdBy) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullExclusion> findByCreatedBy2(String createdBy) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullExclusion> findByStatusCode2(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullExclusion> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullExclusion> findByStatusCode3(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullExclusion> findByStatusCode4(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullExclusion> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullExclusion> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullExclusion> findByStatusCode5(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullExclusion> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullExclusion> findByCountryCode(String countryCode) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullExclusion> findByVoyageRef(String voyageRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullExclusion> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullExclusion> findByExclusionNo(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<HullExclusion> findByCountryCode2(String countryCode) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullExclusion> findByHullRef(String hullRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullExclusion> findByCreatedBy3(String createdBy) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullExclusion> findByHullRef2(String hullRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullExclusion> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullExclusion> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullExclusion> findByHullRef3(String hullRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullExclusion> findByExclusionNo2(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<HullExclusion> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullExclusion> findByExclusionNo3(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<HullExclusion> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullExclusion> findByCreatedBy4(String createdBy) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullExclusion> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullExclusion> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullExclusion> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullExclusion> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullExclusion> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullExclusion> findByHullRef4(String hullRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullExclusion> findByCountryCode3(String countryCode) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullExclusion> findByStatusCode6(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullExclusion> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullExclusion> findByCountryCode4(String countryCode) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullExclusion> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullExclusion> findByCreatedBy5(String createdBy) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullExclusion> findByExclusionNo4(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<HullExclusion> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullExclusion> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullExclusion> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullExclusion> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullExclusion> findByCountryCode5(String countryCode) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullExclusion> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullExclusion> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullExclusion> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullExclusion> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullExclusion> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullExclusion> findByExclusionNo5(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, HULL_REF, EFFECTIVE_DATE, LIEN_FLAG, TAX_AMOUNT FROM ELW.HULL_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

}
