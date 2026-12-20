/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityLedgerRepository - generated from the policy administration domain model; maintained by hand since 2008-06-21.
 */
package com.ellowick.portal.liability;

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
 * Component that validates liability ledger for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2015-06-13
 */
@Repository
public class LiabilityLedgerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityLedger> MAPPER = (rs, row) -> {
        LiabilityLedger entity = new LiabilityLedger();
        entity.setLedgerNo(rs.getString("LEDGER_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public LiabilityLedgerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityLedger> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityLedger> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityLedger> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityLedger> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilityLedger> findByContactEmail(String contactEmail) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityLedger> findByLedgerNo(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<LiabilityLedger> findByContactEmail2(String contactEmail) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityLedger> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityLedger> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityLedger> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityLedger> findByCountryCode(String countryCode) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityLedger> findByLedgerNo2(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<LiabilityLedger> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityLedger> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityLedger> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityLedger> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityLedger> findByContactEmail3(String contactEmail) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityLedger> findByRemarks(String remarks) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityLedger> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilityLedger> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityLedger> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityLedger> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityLedger> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityLedger> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilityLedger> findByTreatyRef(String treatyRef) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityLedger> findByRemarks2(String remarks) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityLedger> findByContactEmail4(String contactEmail) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityLedger> findByLedgerNo3(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<LiabilityLedger> findByContactEmail5(String contactEmail) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityLedger> findByRemarks3(String remarks) {
        String sql = "SELECT LEDGER_NO, LIABILITY_REF, REMARKS, SURVEYOR_REF, EXPIRY_DATE FROM ELW.LIABILITY_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
