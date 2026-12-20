/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoPremiumRepository - generated from the policy administration domain model; maintained by hand since 2017-12-13.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches cargo premium before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2011-04-21
 */
@Repository
public class CargoPremiumRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoPremium> MAPPER = (rs, row) -> {
        CargoPremium entity = new CargoPremium();
        entity.setPremiumNo(rs.getString("PREMIUM_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public CargoPremiumRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoPremium> findByPremiumNo(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<CargoPremium> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoPremium> findByPriority(int priority) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoPremium> findByPremiumNo2(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<CargoPremium> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoPremium> findByContactEmail(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoPremium> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoPremium> findByContactEmail2(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoPremium> findByLineCount(int lineCount) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoPremium> findByQuantity(int quantity) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoPremium> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoPremium> findByContactEmail3(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoPremium> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoPremium> findByLineCount2(int lineCount) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoPremium> findByContactEmail4(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoPremium> findByPriority2(int priority) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoPremium> findByQuantity2(int quantity) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoPremium> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT PREMIUM_NO, CARGO_REF, CREATED_TS, PRIORITY, LINE_COUNT FROM ELW.CARGO_PREMIUM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

}
