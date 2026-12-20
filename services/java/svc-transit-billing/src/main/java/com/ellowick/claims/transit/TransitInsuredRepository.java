/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitInsuredRepository - generated from the policy administration domain model; maintained by hand since 2008-08-08.
 */
package com.ellowick.claims.transit;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates transit insured for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2008-02-09
 */
@Repository
public class TransitInsuredRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitInsured> MAPPER = (rs, row) -> {
        TransitInsured entity = new TransitInsured();
        entity.setInsuredNo(rs.getString("INSURED_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public TransitInsuredRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitInsured> findByCreatedBy(String createdBy) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitInsured> findByCountryCode(String countryCode) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitInsured> findByTransitRef(String transitRef) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitInsured> findByTransitRef2(String transitRef) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitInsured> findByCreatedBy2(String createdBy) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitInsured> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitInsured> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitInsured> findByRemarks(String remarks) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<TransitInsured> findByInsuredNo(String insuredNo) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<TransitInsured> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitInsured> findByInsuredNo2(String insuredNo) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<TransitInsured> findByTransitRef3(String transitRef) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitInsured> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitInsured> findByInsuredNo3(String insuredNo) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<TransitInsured> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitInsured> findByInsuredNo4(String insuredNo) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<TransitInsured> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitInsured> findByTransitRef4(String transitRef) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitInsured> findByCountryCode2(String countryCode) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitInsured> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitInsured> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitInsured> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitInsured> findByRemarks2(String remarks) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<TransitInsured> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitInsured> findByInsuredNo5(String insuredNo) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<TransitInsured> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitInsured> findByRemarks3(String remarks) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<TransitInsured> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitInsured> findByInsuredNo6(String insuredNo) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<TransitInsured> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitInsured> findByCountryCode3(String countryCode) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitInsured> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitInsured> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitInsured> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitInsured> findByTransitRef5(String transitRef) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitInsured> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitInsured> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitInsured> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitInsured> findByInsuredNo7(String insuredNo) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<TransitInsured> findByInsuredNo8(String insuredNo) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<TransitInsured> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitInsured> findByLienFlag8(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitInsured> findByTransitRef6(String transitRef) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitInsured> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitInsured> findByInsuredNo9(String insuredNo) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<TransitInsured> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitInsured> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitInsured> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitInsured> findByInsuredNo10(String insuredNo) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<TransitInsured> findBySettlementDate8(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitInsured> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitInsured> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT INSURED_NO, TRANSIT_REF, REMARKS, EFFECTIVE_DATE, SETTLEMENT_DATE FROM ELW.TRANSIT_INSURED WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

}
