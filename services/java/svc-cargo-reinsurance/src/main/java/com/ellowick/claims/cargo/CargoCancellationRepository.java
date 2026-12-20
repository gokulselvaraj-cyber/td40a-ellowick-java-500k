/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoCancellationRepository - generated from the policy administration domain model; maintained by hand since 1995-05-13.
 */
package com.ellowick.claims.cargo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives cargo cancellation for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2024-06-11
 */
@Repository
public class CargoCancellationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoCancellation> MAPPER = (rs, row) -> {
        CargoCancellation entity = new CargoCancellation();
        entity.setCancellationNo(rs.getString("CANCELLATION_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public CargoCancellationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoCancellation> findByCountryCode(String countryCode) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoCancellation> findByCancellationNo(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<CargoCancellation> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoCancellation> findByPriority(int priority) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoCancellation> findByCancellationNo2(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<CargoCancellation> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoCancellation> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoCancellation> findByCancellationNo3(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<CargoCancellation> findByQuantity(int quantity) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoCancellation> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoCancellation> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoCancellation> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoCancellation> findByCountryCode2(String countryCode) {
        String sql = "SELECT CANCELLATION_NO, CARGO_REF, SURVEYOR_REF, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.CARGO_CANCELLATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
