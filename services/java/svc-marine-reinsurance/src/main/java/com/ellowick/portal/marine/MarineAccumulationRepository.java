/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineAccumulationRepository - generated from the policy administration domain model; maintained by hand since 2019-08-13.
 */
package com.ellowick.portal.marine;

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
 * Component that loads marine accumulation once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2004-11-14
 */
@Repository
public class MarineAccumulationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineAccumulation> MAPPER = (rs, row) -> {
        MarineAccumulation entity = new MarineAccumulation();
        entity.setAccumulationNo(rs.getString("ACCUMULATION_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        return entity;
    };

    public MarineAccumulationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineAccumulation> findByAccumulationNo(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<MarineAccumulation> findByCountryCode(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineAccumulation> findByInsuredName(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineAccumulation> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineAccumulation> findByVesselName(String vesselName) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAccumulation> findByCountryCode2(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineAccumulation> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineAccumulation> findByCountryCode3(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineAccumulation> findByContactEmail(String contactEmail) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineAccumulation> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineAccumulation> findByContactEmail2(String contactEmail) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineAccumulation> findByVesselName2(String vesselName) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAccumulation> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineAccumulation> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineAccumulation> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineAccumulation> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineAccumulation> findByInsuredName2(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineAccumulation> findByInsuredName3(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineAccumulation> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineAccumulation> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAccumulation> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineAccumulation> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineAccumulation> findByInsuredName4(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineAccumulation> findByMarineRef(String marineRef) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAccumulation> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineAccumulation> findByCountryCode4(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineAccumulation> findByContactEmail3(String contactEmail) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineAccumulation> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineAccumulation> findByPerilCode(String perilCode) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineAccumulation> findByCreatedBy(String createdBy) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineAccumulation> findByInsuredName5(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineAccumulation> findByPerilCode2(String perilCode) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineAccumulation> findByContactEmail4(String contactEmail) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineAccumulation> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineAccumulation> findByCountryCode5(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineAccumulation> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineAccumulation> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineAccumulation> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineAccumulation> findByContactEmail5(String contactEmail) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineAccumulation> findByPerilCode3(String perilCode) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineAccumulation> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAccumulation> findByPerilCode4(String perilCode) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineAccumulation> findByCreatedBy2(String createdBy) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineAccumulation> findByCountryCode6(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineAccumulation> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineAccumulation> findByCreatedBy3(String createdBy) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineAccumulation> findByCountryCode7(String countryCode) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineAccumulation> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineAccumulation> findByContactEmail6(String contactEmail) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineAccumulation> findByInsuredName6(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineAccumulation> findByInsuredName7(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineAccumulation> findByPerilCode5(String perilCode) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineAccumulation> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineAccumulation> findByAccumulationNo2(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, MARINE_REF, SETTLEMENT_DATE, UPDATED_TS, COUNTRY_CODE FROM ELW.MARINE_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

}
