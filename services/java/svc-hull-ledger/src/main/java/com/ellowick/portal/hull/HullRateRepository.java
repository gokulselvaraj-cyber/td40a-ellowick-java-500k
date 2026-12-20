/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullRateRepository - generated from the policy administration domain model; maintained by hand since 2016-07-03.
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
 * Component that archives hull rate for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2018-03-06
 */
@Repository
public class HullRateRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullRate> MAPPER = (rs, row) -> {
        HullRate entity = new HullRate();
        entity.setRateNo(rs.getString("RATE_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        return entity;
    };

    public HullRateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullRate> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullRate> findByRateNo(String rateNo) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE RATE_NO = ?";
        return jdbc.query(sql, MAPPER, rateNo);
    }

    public List<HullRate> findByHullRef(String hullRef) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRate> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRate> findByHullRef2(String hullRef) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRate> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRate> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullRate> findByRateNo2(String rateNo) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE RATE_NO = ?";
        return jdbc.query(sql, MAPPER, rateNo);
    }

    public List<HullRate> findByCountryCode(String countryCode) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullRate> findByTreatyRef(String treatyRef) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullRate> findByRateNo3(String rateNo) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE RATE_NO = ?";
        return jdbc.query(sql, MAPPER, rateNo);
    }

    public List<HullRate> findByRateNo4(String rateNo) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE RATE_NO = ?";
        return jdbc.query(sql, MAPPER, rateNo);
    }

    public List<HullRate> findByRateNo5(String rateNo) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE RATE_NO = ?";
        return jdbc.query(sql, MAPPER, rateNo);
    }

    public List<HullRate> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullRate> findByRateNo6(String rateNo) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE RATE_NO = ?";
        return jdbc.query(sql, MAPPER, rateNo);
    }

    public List<HullRate> findByVesselName(String vesselName) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullRate> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullRate> findByVesselName2(String vesselName) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullRate> findByHullRef3(String hullRef) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRate> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullRate> findByCountryCode2(String countryCode) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullRate> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRate> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullRate> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRate> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRate> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullRate> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullRate> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullRate> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRate> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRate> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullRate> findByEffectiveDate8(LocalDate effectiveDate) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRate> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullRate> findByCountryCode3(String countryCode) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullRate> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullRate> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullRate> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullRate> findByCountryCode4(String countryCode) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullRate> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullRate> findByCountryCode5(String countryCode) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullRate> findByVesselName3(String vesselName) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullRate> findByHullRef4(String hullRef) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRate> findByEffectiveDate9(LocalDate effectiveDate) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRate> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullRate> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullRate> findByRateNo7(String rateNo) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE RATE_NO = ?";
        return jdbc.query(sql, MAPPER, rateNo);
    }

    public List<HullRate> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullRate> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullRate> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullRate> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullRate> findByGrossWeightKg7(BigDecimal grossWeightKg) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullRate> findByGrossWeightKg8(BigDecimal grossWeightKg) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullRate> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullRate> findByEffectiveDate10(LocalDate effectiveDate) {
        String sql = "SELECT RATE_NO, HULL_REF, TREATY_REF, COUNTRY_CODE, UPDATED_TS FROM ELW.HULL_RATE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

}
