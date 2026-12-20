/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullPremiumRepository - generated from the policy administration domain model; maintained by hand since 2020-01-20.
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
 * Component that approves hull premium for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2002-02-24
 */
@Repository
public class HullPremiumRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullPremium> MAPPER = (rs, row) -> {
        HullPremium entity = new HullPremium();
        entity.setPremiumNo(rs.getString("PREMIUM_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public HullPremiumRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullPremium> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullPremium> findByInsuredName(String insuredName) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullPremium> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullPremium> findByPremiumNo(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<HullPremium> findByContactEmail(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullPremium> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullPremium> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullPremium> findByContactEmail2(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullPremium> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullPremium> findByRemarks(String remarks) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullPremium> findByHullRef(String hullRef) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullPremium> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullPremium> findByRemarks2(String remarks) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullPremium> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullPremium> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullPremium> findByQuantity(int quantity) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullPremium> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullPremium> findByHullRef2(String hullRef) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullPremium> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullPremium> findByStatusCode(String statusCode) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullPremium> findByHullRef3(String hullRef) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullPremium> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullPremium> findByContactEmail3(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullPremium> findByQuantity2(int quantity) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullPremium> findByQuantity3(int quantity) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullPremium> findByInsuredName2(String insuredName) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullPremium> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullPremium> findByStatusCode2(String statusCode) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullPremium> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullPremium> findByPriority(int priority) {
        String sql = "SELECT PREMIUM_NO, HULL_REF, SURVEYOR_REF, CONTACT_EMAIL, REMARKS FROM ELW.HULL_PREMIUM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
