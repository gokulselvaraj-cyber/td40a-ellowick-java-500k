/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreManifestRepository - generated from the policy administration domain model; maintained by hand since 2011-01-20.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts offshore manifest for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2005-02-18
 */
@Repository
public class OffshoreManifestRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreManifest> MAPPER = (rs, row) -> {
        OffshoreManifest entity = new OffshoreManifest();
        entity.setManifestNo(rs.getString("MANIFEST_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public OffshoreManifestRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreManifest> findByStatusCode(String statusCode) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreManifest> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreManifest> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreManifest> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreManifest> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreManifest> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreManifest> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreManifest> findByStatusCode2(String statusCode) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreManifest> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreManifest> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreManifest> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreManifest> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreManifest> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreManifest> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreManifest> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreManifest> findByCountryCode(String countryCode) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreManifest> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreManifest> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreManifest> findByManifestNo(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<OffshoreManifest> findByStatusCode3(String statusCode) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreManifest> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreManifest> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreManifest> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreManifest> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreManifest> findByManifestNo2(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<OffshoreManifest> findByCountryCode2(String countryCode) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreManifest> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreManifest> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT MANIFEST_NO, OFFSHORE_REF, SURVEYOR_REF, LIEN_FLAG, GROSS_AMOUNT FROM ELW.OFFSHORE_MANIFEST WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

}
