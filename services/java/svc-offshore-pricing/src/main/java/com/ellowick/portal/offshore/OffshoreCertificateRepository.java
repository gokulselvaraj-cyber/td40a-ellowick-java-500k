/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreCertificateRepository - generated from the policy administration domain model; maintained by hand since 2008-06-24.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens offshore certificate after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2003-11-18
 */
@Repository
public class OffshoreCertificateRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreCertificate> MAPPER = (rs, row) -> {
        OffshoreCertificate entity = new OffshoreCertificate();
        entity.setCertificateNo(rs.getString("CERTIFICATE_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public OffshoreCertificateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreCertificate> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCertificate> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreCertificate> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCertificate> findByCargoClass(String cargoClass) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreCertificate> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCertificate> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreCertificate> findByVesselName(String vesselName) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreCertificate> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreCertificate> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreCertificate> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreCertificate> findByCertificateNo(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<OffshoreCertificate> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCertificate> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreCertificate> findByCertificateNo2(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<OffshoreCertificate> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreCertificate> findByCertificateNo3(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<OffshoreCertificate> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreCertificate> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreCertificate> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCertificate> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreCertificate> findByCargoClass3(String cargoClass) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreCertificate> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreCertificate> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreCertificate> findByOffshoreRef6(String offshoreRef) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCertificate> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreCertificate> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreCertificate> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreCertificate> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CERTIFICATE_NO, OFFSHORE_REF, BROKER_REF, TAX_AMOUNT, VESSEL_NAME FROM ELW.OFFSHORE_CERTIFICATE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

}
