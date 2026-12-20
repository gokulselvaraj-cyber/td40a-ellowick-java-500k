/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitRetrocessionRepository - generated from the policy administration domain model; maintained by hand since 2011-04-15.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags transit retrocession ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2009-11-28
 */
@Repository
public class TransitRetrocessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitRetrocession> MAPPER = (rs, row) -> {
        TransitRetrocession entity = new TransitRetrocession();
        entity.setRetrocessionNo(rs.getString("RETROCESSION_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        return entity;
    };

    public TransitRetrocessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitRetrocession> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitRetrocession> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitRetrocession> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitRetrocession> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitRetrocession> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitRetrocession> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitRetrocession> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitRetrocession> findByTransitRef(String transitRef) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitRetrocession> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitRetrocession> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitRetrocession> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitRetrocession> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitRetrocession> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitRetrocession> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitRetrocession> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitRetrocession> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitRetrocession> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitRetrocession> findByTransitRef2(String transitRef) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitRetrocession> findByTransitRef3(String transitRef) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitRetrocession> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitRetrocession> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitRetrocession> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitRetrocession> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT RETROCESSION_NO, TRANSIT_REF, SURVEYOR_REF, EXPIRY_DATE, GROSS_AMOUNT FROM ELW.TRANSIT_RETROCESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
