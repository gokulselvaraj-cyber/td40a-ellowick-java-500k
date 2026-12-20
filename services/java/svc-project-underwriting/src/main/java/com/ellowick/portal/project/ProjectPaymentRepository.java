/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectPaymentRepository - generated from the policy administration domain model; maintained by hand since 1994-12-15.
 */
package com.ellowick.portal.project;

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
 * Component that allocates project payment so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2016-11-15
 */
@Repository
public class ProjectPaymentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectPayment> MAPPER = (rs, row) -> {
        ProjectPayment entity = new ProjectPayment();
        entity.setPaymentNo(rs.getString("PAYMENT_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        return entity;
    };

    public ProjectPaymentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectPayment> findByCargoClass(String cargoClass) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectPayment> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectPayment> findByProjectRef(String projectRef) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPayment> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectPayment> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectPayment> findByBrokerRef(String brokerRef) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectPayment> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectPayment> findByPaymentNo(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<ProjectPayment> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectPayment> findByProjectRef2(String projectRef) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPayment> findByCargoClass2(String cargoClass) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectPayment> findByProjectRef3(String projectRef) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPayment> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectPayment> findByProjectRef4(String projectRef) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPayment> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectPayment> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, PROJECT_REF, BROKER_REF, TAX_AMOUNT, EXPIRY_DATE FROM ELW.PROJECT_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
