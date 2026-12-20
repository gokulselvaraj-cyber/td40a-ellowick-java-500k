/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitBinderRepository - generated from the policy administration domain model; maintained by hand since 1998-05-18.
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
 * Component that allocates transit binder before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2005-04-24
 */
@Repository
public class TransitBinderRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitBinder> MAPPER = (rs, row) -> {
        TransitBinder entity = new TransitBinder();
        entity.setBinderNo(rs.getString("BINDER_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public TransitBinderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitBinder> findByContactEmail(String contactEmail) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitBinder> findByTransitRef(String transitRef) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitBinder> findByCargoClass(String cargoClass) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitBinder> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitBinder> findByTransitRef2(String transitRef) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitBinder> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitBinder> findByPriority(int priority) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitBinder> findByTransitRef3(String transitRef) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitBinder> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitBinder> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitBinder> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitBinder> findByBinderNo(String binderNo) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<TransitBinder> findByContactEmail2(String contactEmail) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitBinder> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitBinder> findByCargoClass2(String cargoClass) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitBinder> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitBinder> findByBinderNo2(String binderNo) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<TransitBinder> findByCargoClass3(String cargoClass) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitBinder> findByTreatyRef(String treatyRef) {
        String sql = "SELECT BINDER_NO, TRANSIT_REF, PRIORITY, GROSS_WEIGHT_KG, LINE_COUNT FROM ELW.TRANSIT_BINDER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

}
