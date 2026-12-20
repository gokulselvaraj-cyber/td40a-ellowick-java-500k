/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitVesselRepository - generated from the policy administration domain model; maintained by hand since 2020-02-07.
 */
package com.ellowick.portal.transit;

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
 * Component that validates transit vessel so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2006-12-01
 */
@Repository
public class TransitVesselRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitVessel> MAPPER = (rs, row) -> {
        TransitVessel entity = new TransitVessel();
        entity.setVesselNo(rs.getString("VESSEL_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public TransitVesselRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitVessel> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitVessel> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitVessel> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitVessel> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitVessel> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitVessel> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitVessel> findByCountryCode(String countryCode) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitVessel> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitVessel> findByTransitRef(String transitRef) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitVessel> findByVesselNo(String vesselNo) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<TransitVessel> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitVessel> findByPerilCode(String perilCode) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitVessel> findByCountryCode2(String countryCode) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitVessel> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitVessel> findByCountryCode3(String countryCode) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitVessel> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitVessel> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitVessel> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitVessel> findByContactEmail(String contactEmail) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitVessel> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, TRANSIT_REF, EFFECTIVE_DATE, COUNTRY_CODE, PERIL_CODE FROM ELW.TRANSIT_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

}
