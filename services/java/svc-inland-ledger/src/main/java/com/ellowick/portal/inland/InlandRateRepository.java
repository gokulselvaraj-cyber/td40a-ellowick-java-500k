/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandRateRepository - generated from the policy administration domain model; maintained by hand since 2003-08-07.
 */
package com.ellowick.portal.inland;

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
 * Component that posts inland rate once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2025-07-15
 */
@Repository
public class InlandRateRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandRate> MAPPER = (rs, row) -> {
        InlandRate entity = new InlandRate();
        entity.setRateNo(rs.getString("RATE_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        return entity;
    };

    public InlandRateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandRate> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandRate> findByContactEmail(String contactEmail) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandRate> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandRate> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandRate> findByPriority(int priority) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandRate> findByInsuredName(String insuredName) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRate> findByPriority2(int priority) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandRate> findByInlandRef(String inlandRef) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRate> findByContactEmail2(String contactEmail) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandRate> findByPriority3(int priority) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandRate> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandRate> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandRate> findByInlandRef2(String inlandRef) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRate> findByContactEmail3(String contactEmail) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandRate> findByRateNo(String rateNo) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE RATE_NO = ?";
        return jdbc.query(sql, MAPPER, rateNo);
    }

    public List<InlandRate> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandRate> findByContactEmail4(String contactEmail) {
        String sql = "SELECT RATE_NO, INLAND_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PRIORITY FROM ELW.INLAND_RATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
