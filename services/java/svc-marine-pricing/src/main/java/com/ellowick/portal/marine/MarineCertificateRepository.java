/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineCertificateRepository - generated from the policy administration domain model; maintained by hand since 2016-12-26.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates marine certificate ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2013-07-23
 */
@Repository
public class MarineCertificateRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineCertificate> MAPPER = (rs, row) -> {
        MarineCertificate entity = new MarineCertificate();
        entity.setCertificateNo(rs.getString("CERTIFICATE_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public MarineCertificateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineCertificate> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineCertificate> findByMarineRef(String marineRef) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCertificate> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineCertificate> findByCertificateNo(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<MarineCertificate> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineCertificate> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineCertificate> findByMarineRef2(String marineRef) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCertificate> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineCertificate> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineCertificate> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineCertificate> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineCertificate> findByCertificateNo2(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<MarineCertificate> findByInsuredName(String insuredName) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineCertificate> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineCertificate> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineCertificate> findByRemarks(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineCertificate> findByCertificateNo3(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<MarineCertificate> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CERTIFICATE_NO, MARINE_REF, REMARKS, EXPIRY_DATE, GROSS_WEIGHT_KG FROM ELW.MARINE_CERTIFICATE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

}
