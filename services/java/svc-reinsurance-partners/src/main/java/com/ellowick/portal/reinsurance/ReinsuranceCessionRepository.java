/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceCessionRepository - generated from the policy administration domain model; maintained by hand since 1998-05-18.
 */
package com.ellowick.portal.reinsurance;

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
 * Component that recalculates reinsurance cession when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2023-10-09
 */
@Repository
public class ReinsuranceCessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceCession> MAPPER = (rs, row) -> {
        ReinsuranceCession entity = new ReinsuranceCession();
        entity.setCessionNo(rs.getString("CESSION_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public ReinsuranceCessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceCession> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceCession> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceCession> findByContactEmail(String contactEmail) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceCession> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsuranceCession> findByLineCount(int lineCount) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceCession> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceCession> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceCession> findByCessionNo(String cessionNo) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<ReinsuranceCession> findByStatusCode(String statusCode) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceCession> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceCession> findByCountryCode(String countryCode) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceCession> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceCession> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceCession> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsuranceCession> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceCession> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceCession> findByStatusCode2(String statusCode) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceCession> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceCession> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceCession> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CESSION_NO, REINSURANCE_REF, COUNTRY_CODE, CONTACT_EMAIL, PORT_OF_DISCHARGE FROM ELW.REINSURANCE_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
