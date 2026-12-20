/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityDepotRepository - generated from the policy administration domain model; maintained by hand since 2009-09-05.
 */
package com.ellowick.claims.liability;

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
 * Component that enriches liability depot for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2005-11-11
 */
@Repository
public class LiabilityDepotRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityDepot> MAPPER = (rs, row) -> {
        LiabilityDepot entity = new LiabilityDepot();
        entity.setDepotNo(rs.getString("DEPOT_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public LiabilityDepotRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityDepot> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityDepot> findByPerilCode(String perilCode) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityDepot> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityDepot> findByPerilCode2(String perilCode) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityDepot> findByContactEmail(String contactEmail) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityDepot> findByPerilCode3(String perilCode) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityDepot> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityDepot> findByContactEmail2(String contactEmail) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityDepot> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityDepot> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityDepot> findByDepotNo(String depotNo) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<LiabilityDepot> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityDepot> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityDepot> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityDepot> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityDepot> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityDepot> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityDepot> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityDepot> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityDepot> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityDepot> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityDepot> findByContactEmail3(String contactEmail) {
        String sql = "SELECT DEPOT_NO, LIABILITY_REF, CONTACT_EMAIL, CURRENCY_CODE, PORT_OF_LOADING FROM ELW.LIABILITY_DEPOT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
