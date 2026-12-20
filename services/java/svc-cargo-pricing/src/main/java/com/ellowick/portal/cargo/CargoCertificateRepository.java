/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoCertificateRepository - generated from the policy administration domain model; maintained by hand since 2019-08-01.
 */
package com.ellowick.portal.cargo;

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
 * Component that posts cargo certificate for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2001-01-17
 */
@Repository
public class CargoCertificateRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoCertificate> MAPPER = (rs, row) -> {
        CargoCertificate entity = new CargoCertificate();
        entity.setCertificateNo(rs.getString("CERTIFICATE_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public CargoCertificateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoCertificate> findByCountryCode(String countryCode) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoCertificate> findByLineCount(int lineCount) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoCertificate> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCertificate> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoCertificate> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoCertificate> findByPriority(int priority) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoCertificate> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCertificate> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoCertificate> findByContainerCount(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoCertificate> findByContactEmail(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoCertificate> findByCountryCode2(String countryCode) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoCertificate> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoCertificate> findByCargoClass(String cargoClass) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoCertificate> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoCertificate> findByCountryCode3(String countryCode) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoCertificate> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoCertificate> findByCountryCode4(String countryCode) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoCertificate> findByCargoRef(String cargoRef) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCertificate> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoCertificate> findByLineCount2(int lineCount) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoCertificate> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoCertificate> findByPriority2(int priority) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoCertificate> findByCargoRef2(String cargoRef) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCertificate> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoCertificate> findByCargoClass3(String cargoClass) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoCertificate> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoCertificate> findByCargoRef3(String cargoRef) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCertificate> findByCertificateNo(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<CargoCertificate> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoCertificate> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoCertificate> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoCertificate> findByCountryCode5(String countryCode) {
        String sql = "SELECT CERTIFICATE_NO, CARGO_REF, COUNTRY_CODE, PRIORITY, CARGO_CLASS FROM ELW.CARGO_CERTIFICATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
