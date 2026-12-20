/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitCertificateRepository - generated from the policy administration domain model; maintained by hand since 2014-01-12.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles transit certificate so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2004-10-09
 */
@Repository
public class TransitCertificateRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitCertificate> MAPPER = (rs, row) -> {
        TransitCertificate entity = new TransitCertificate();
        entity.setCertificateNo(rs.getString("CERTIFICATE_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public TransitCertificateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitCertificate> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitCertificate> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCertificate> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitCertificate> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitCertificate> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCertificate> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCertificate> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitCertificate> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitCertificate> findByCertificateNo(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<TransitCertificate> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitCertificate> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCertificate> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCertificate> findByStatusCode(String statusCode) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitCertificate> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCertificate> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCertificate> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitCertificate> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitCertificate> findBySurveyorRef7(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCertificate> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitCertificate> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitCertificate> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitCertificate> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitCertificate> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCertificate> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitCertificate> findByStatusCode2(String statusCode) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitCertificate> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitCertificate> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitCertificate> findByStatusCode3(String statusCode) {
        String sql = "SELECT CERTIFICATE_NO, TRANSIT_REF, STATUS_CODE, COUNTRY_CODE, SURVEYOR_REF FROM ELW.TRANSIT_CERTIFICATE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

}
