/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandPaymentRepository - generated from the policy administration domain model; maintained by hand since 2022-10-11.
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
 * Component that screens inland payment for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 1994-08-04
 */
@Repository
public class InlandPaymentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandPayment> MAPPER = (rs, row) -> {
        InlandPayment entity = new InlandPayment();
        entity.setPaymentNo(rs.getString("PAYMENT_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public InlandPaymentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandPayment> findByStatusCode(String statusCode) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandPayment> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandPayment> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandPayment> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandPayment> findByPriority(int priority) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandPayment> findByInlandRef(String inlandRef) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandPayment> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandPayment> findByPriority2(int priority) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandPayment> findByStatusCode2(String statusCode) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandPayment> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandPayment> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandPayment> findByTreatyRef(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandPayment> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandPayment> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandPayment> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandPayment> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandPayment> findByPaymentNo(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<InlandPayment> findByPaymentNo2(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<InlandPayment> findByPaymentNo3(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<InlandPayment> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandPayment> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandPayment> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandPayment> findByInlandRef2(String inlandRef) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandPayment> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandPayment> findByPriority3(int priority) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandPayment> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandPayment> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandPayment> findByPaymentNo4(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<InlandPayment> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandPayment> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandPayment> findByPaymentNo5(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<InlandPayment> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandPayment> findByPaymentNo6(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<InlandPayment> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandPayment> findByPriority4(int priority) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandPayment> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandPayment> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandPayment> findByPaymentNo7(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<InlandPayment> findByInlandRef3(String inlandRef) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandPayment> findByStatusCode3(String statusCode) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandPayment> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandPayment> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandPayment> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandPayment> findByPriority5(int priority) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandPayment> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandPayment> findByPriority6(int priority) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandPayment> findByInlandRef4(String inlandRef) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandPayment> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandPayment> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandPayment> findByPaymentNo8(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<InlandPayment> findByInlandRef5(String inlandRef) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandPayment> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandPayment> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandPayment> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, INLAND_REF, CREATED_TS, PORT_OF_LOADING, GROSS_WEIGHT_KG FROM ELW.INLAND_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

}
