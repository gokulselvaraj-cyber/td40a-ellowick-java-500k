/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsurancePaymentRepository - generated from the policy administration domain model; maintained by hand since 2012-01-13.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads reinsurance payment for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2020-06-26
 */
@Repository
public class ReinsurancePaymentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsurancePayment> MAPPER = (rs, row) -> {
        ReinsurancePayment entity = new ReinsurancePayment();
        entity.setPaymentNo(rs.getString("PAYMENT_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        return entity;
    };

    public ReinsurancePaymentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsurancePayment> findByPerilCode(String perilCode) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsurancePayment> findByQuantity(int quantity) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsurancePayment> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsurancePayment> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsurancePayment> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsurancePayment> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsurancePayment> findByCargoClass(String cargoClass) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsurancePayment> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsurancePayment> findByPaymentNo(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<ReinsurancePayment> findByPerilCode2(String perilCode) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsurancePayment> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsurancePayment> findByCreatedBy(String createdBy) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsurancePayment> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsurancePayment> findByPerilCode3(String perilCode) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsurancePayment> findByQuantity2(int quantity) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsurancePayment> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsurancePayment> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsurancePayment> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsurancePayment> findByPaymentNo2(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<ReinsurancePayment> findByPerilCode4(String perilCode) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsurancePayment> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsurancePayment> findByPerilCode5(String perilCode) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsurancePayment> findByPaymentNo3(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<ReinsurancePayment> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsurancePayment> findByQuantity3(int quantity) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsurancePayment> findByCreatedBy2(String createdBy) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsurancePayment> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsurancePayment> findByCargoClass2(String cargoClass) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsurancePayment> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsurancePayment> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, REINSURANCE_REF, PERIL_CODE, RESERVE_AMOUNT, CREATED_BY FROM ELW.REINSURANCE_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

}
