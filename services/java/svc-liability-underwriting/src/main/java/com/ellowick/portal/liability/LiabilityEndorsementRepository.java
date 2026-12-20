/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityEndorsementRepository - generated from the policy administration domain model; maintained by hand since 2005-02-03.
 */
package com.ellowick.portal.liability;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves liability endorsement before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 1998-01-16
 */
@Repository
public class LiabilityEndorsementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityEndorsement> MAPPER = (rs, row) -> {
        LiabilityEndorsement entity = new LiabilityEndorsement();
        entity.setEndorsementNo(rs.getString("ENDORSEMENT_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        return entity;
    };

    public LiabilityEndorsementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityEndorsement> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityEndorsement> findByStatusCode(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityEndorsement> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityEndorsement> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityEndorsement> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityEndorsement> findByStatusCode2(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityEndorsement> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<LiabilityEndorsement> findByCreatedBy(String createdBy) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityEndorsement> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityEndorsement> findByInsuredName(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityEndorsement> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityEndorsement> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityEndorsement> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityEndorsement> findByStatusCode3(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityEndorsement> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityEndorsement> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityEndorsement> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityEndorsement> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityEndorsement> findByCountryCode(String countryCode) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityEndorsement> findByInsuredName2(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityEndorsement> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityEndorsement> findByCountryCode2(String countryCode) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityEndorsement> findByStatusCode4(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityEndorsement> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityEndorsement> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityEndorsement> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityEndorsement> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityEndorsement> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityEndorsement> findByStatusCode5(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityEndorsement> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityEndorsement> findByRemarks(String remarks) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityEndorsement> findByInsuredName3(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityEndorsement> findByCountryCode3(String countryCode) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityEndorsement> findByCreatedBy2(String createdBy) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityEndorsement> findByCreatedBy3(String createdBy) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityEndorsement> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityEndorsement> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<LiabilityEndorsement> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityEndorsement> findByRemarks2(String remarks) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityEndorsement> findByRemarks3(String remarks) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityEndorsement> findByCountryCode4(String countryCode) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityEndorsement> findByInsuredName4(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityEndorsement> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityEndorsement> findByCreatedBy4(String createdBy) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityEndorsement> findByRemarks4(String remarks) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityEndorsement> findByEndorsementNo(String endorsementNo) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE ENDORSEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, endorsementNo);
    }

    public List<LiabilityEndorsement> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityEndorsement> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityEndorsement> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityEndorsement> findByRemarks5(String remarks) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityEndorsement> findByPortOfDischarge7(String portOfDischarge) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityEndorsement> findByEndorsementNo2(String endorsementNo) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE ENDORSEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, endorsementNo);
    }

    public List<LiabilityEndorsement> findByEndorsementNo3(String endorsementNo) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE ENDORSEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, endorsementNo);
    }

    public List<LiabilityEndorsement> findByCreatedBy5(String createdBy) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityEndorsement> findByCreatedBy6(String createdBy) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityEndorsement> findByInsuredName5(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityEndorsement> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityEndorsement> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityEndorsement> findByRemarks6(String remarks) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityEndorsement> findByCountryCode5(String countryCode) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityEndorsement> findByCreatedBy7(String createdBy) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityEndorsement> findByStatusCode6(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityEndorsement> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityEndorsement> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT ENDORSEMENT_NO, LIABILITY_REF, INSURED_NAME, REMARKS, CREATED_BY FROM ELW.LIABILITY_ENDORSEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

}
