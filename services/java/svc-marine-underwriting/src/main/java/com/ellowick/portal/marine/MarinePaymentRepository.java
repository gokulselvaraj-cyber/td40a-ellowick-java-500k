/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarinePaymentRepository - generated from the policy administration domain model; maintained by hand since 1998-10-14.
 */
package com.ellowick.portal.marine;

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
 * Component that flags marine payment after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2025-10-14
 */
@Repository
public class MarinePaymentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarinePayment> MAPPER = (rs, row) -> {
        MarinePayment entity = new MarinePayment();
        entity.setPaymentNo(rs.getString("PAYMENT_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public MarinePaymentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarinePayment> findByLineCount(int lineCount) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePayment> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarinePayment> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarinePayment> findByCargoClass(String cargoClass) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarinePayment> findByLineCount2(int lineCount) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePayment> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarinePayment> findByMarineRef(String marineRef) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarinePayment> findByMarineRef2(String marineRef) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarinePayment> findByMarineRef3(String marineRef) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarinePayment> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarinePayment> findByStatusCode(String statusCode) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarinePayment> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarinePayment> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarinePayment> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarinePayment> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarinePayment> findByStatusCode2(String statusCode) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarinePayment> findByMarineRef4(String marineRef) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarinePayment> findByStatusCode3(String statusCode) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarinePayment> findByMarineRef5(String marineRef) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarinePayment> findByPaymentNo(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<MarinePayment> findByCargoClass2(String cargoClass) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarinePayment> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarinePayment> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarinePayment> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarinePayment> findByCargoClass3(String cargoClass) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarinePayment> findByLineCount3(int lineCount) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePayment> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarinePayment> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarinePayment> findByCargoClass4(String cargoClass) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarinePayment> findByCargoClass5(String cargoClass) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarinePayment> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarinePayment> findByStatusCode4(String statusCode) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarinePayment> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarinePayment> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarinePayment> findByStatusCode5(String statusCode) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarinePayment> findByLineCount4(int lineCount) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePayment> findByMarineRef6(String marineRef) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarinePayment> findByLineCount5(int lineCount) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePayment> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarinePayment> findByLineCount6(int lineCount) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePayment> findByMarineRef7(String marineRef) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarinePayment> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarinePayment> findByGrossWeightKg7(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarinePayment> findByPaymentNo2(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<MarinePayment> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarinePayment> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarinePayment> findByUpdatedTs8(Instant updatedTs) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarinePayment> findByPaymentNo3(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<MarinePayment> findByPaymentNo4(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<MarinePayment> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarinePayment> findByGrossWeightKg8(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarinePayment> findByLineCount7(int lineCount) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarinePayment> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarinePayment> findByUpdatedTs9(Instant updatedTs) {
        String sql = "SELECT PAYMENT_NO, MARINE_REF, PORT_OF_DISCHARGE, GROSS_WEIGHT_KG, EXPIRY_DATE FROM ELW.MARINE_PAYMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
