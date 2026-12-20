/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullRetrocessionRepository - generated from the policy administration domain model; maintained by hand since 2012-03-19.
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
 * Component that recalculates hull retrocession so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2008-10-10
 */
@Repository
public class HullRetrocessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullRetrocession> MAPPER = (rs, row) -> {
        HullRetrocession entity = new HullRetrocession();
        entity.setRetrocessionNo(rs.getString("RETROCESSION_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        return entity;
    };

    public HullRetrocessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullRetrocession> findByRemarks(String remarks) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullRetrocession> findByRetrocessionNo(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<HullRetrocession> findByCargoClass(String cargoClass) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullRetrocession> findByCargoClass2(String cargoClass) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullRetrocession> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullRetrocession> findByRemarks2(String remarks) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullRetrocession> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRetrocession> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullRetrocession> findByPriority(int priority) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRetrocession> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullRetrocession> findByRemarks3(String remarks) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullRetrocession> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullRetrocession> findByCreatedBy(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullRetrocession> findByCargoClass3(String cargoClass) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullRetrocession> findByRemarks4(String remarks) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullRetrocession> findByHullRef(String hullRef) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRetrocession> findByCreatedBy2(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullRetrocession> findByPriority2(int priority) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRetrocession> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullRetrocession> findByCargoClass4(String cargoClass) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullRetrocession> findByCreatedBy3(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullRetrocession> findByPriority3(int priority) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRetrocession> findByCreatedBy4(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullRetrocession> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullRetrocession> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullRetrocession> findByRetrocessionNo2(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<HullRetrocession> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullRetrocession> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRetrocession> findByCreatedBy5(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullRetrocession> findByRemarks5(String remarks) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullRetrocession> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullRetrocession> findByCreatedBy6(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullRetrocession> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullRetrocession> findByPriority4(int priority) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRetrocession> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT RETROCESSION_NO, HULL_REF, CARGO_CLASS, EXPIRY_DATE, REMARKS FROM ELW.HULL_RETROCESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

}
