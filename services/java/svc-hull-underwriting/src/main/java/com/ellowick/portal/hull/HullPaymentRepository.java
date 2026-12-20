/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullPaymentRepository - generated from the policy administration domain model; maintained by hand since 2023-08-08.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts hull payment when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2017-04-27
 */
@Repository
public class HullPaymentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullPayment> MAPPER = (rs, row) -> {
        HullPayment entity = new HullPayment();
        entity.setPaymentNo(rs.getString("PAYMENT_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public HullPaymentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullPayment> findByPaymentNo(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<HullPayment> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullPayment> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullPayment> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullPayment> findByLineCount(int lineCount) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullPayment> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullPayment> findByLineCount2(int lineCount) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullPayment> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullPayment> findByHullRef(String hullRef) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullPayment> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullPayment> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullPayment> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullPayment> findByLineCount3(int lineCount) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullPayment> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullPayment> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullPayment> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullPayment> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullPayment> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullPayment> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullPayment> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullPayment> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullPayment> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullPayment> findByHullRef2(String hullRef) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullPayment> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullPayment> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullPayment> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, HULL_REF, PORT_OF_DISCHARGE, LINE_COUNT, LIEN_FLAG FROM ELW.HULL_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

}
