/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoPaymentRepository - generated from the policy administration domain model; maintained by hand since 1995-05-12.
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
 * Component that reconciles cargo payment when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2018-01-06
 */
@Repository
public class CargoPaymentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoPayment> MAPPER = (rs, row) -> {
        CargoPayment entity = new CargoPayment();
        entity.setPaymentNo(rs.getString("PAYMENT_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public CargoPaymentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoPayment> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoPayment> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoPayment> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoPayment> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoPayment> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoPayment> findByQuantity(int quantity) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoPayment> findByPaymentNo(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<CargoPayment> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoPayment> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoPayment> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoPayment> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoPayment> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoPayment> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoPayment> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoPayment> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoPayment> findByPerilCode(String perilCode) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoPayment> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoPayment> findByQuantity2(int quantity) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoPayment> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoPayment> findByRemarks(String remarks) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoPayment> findByCargoRef(String cargoRef) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoPayment> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoPayment> findByPriority(int priority) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoPayment> findByPerilCode2(String perilCode) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoPayment> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoPayment> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoPayment> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoPayment> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoPayment> findByQuantity3(int quantity) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoPayment> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoPayment> findByPriority2(int priority) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoPayment> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoPayment> findByRemarks2(String remarks) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoPayment> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoPayment> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT PAYMENT_NO, CARGO_REF, PORT_OF_LOADING, CREATED_TS, RATE_PCT FROM ELW.CARGO_PAYMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

}
