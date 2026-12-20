/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsurancePremiumRepository - generated from the policy administration domain model; maintained by hand since 2014-09-09.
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
 * Component that flags reinsurance premium when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2015-03-12
 */
@Repository
public class ReinsurancePremiumRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsurancePremium> MAPPER = (rs, row) -> {
        ReinsurancePremium entity = new ReinsurancePremium();
        entity.setPremiumNo(rs.getString("PREMIUM_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public ReinsurancePremiumRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsurancePremium> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsurancePremium> findByBrokerRef(String brokerRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsurancePremium> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsurancePremium> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsurancePremium> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsurancePremium> findByPremiumNo(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<ReinsurancePremium> findByVoyageRef(String voyageRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ReinsurancePremium> findByInsuredName(String insuredName) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsurancePremium> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsurancePremium> findByInsuredName2(String insuredName) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsurancePremium> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsurancePremium> findByCountryCode(String countryCode) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsurancePremium> findByContactEmail(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsurancePremium> findByCreatedBy(String createdBy) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsurancePremium> findByCountryCode2(String countryCode) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsurancePremium> findByInsuredName3(String insuredName) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsurancePremium> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsurancePremium> findByContactEmail2(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsurancePremium> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsurancePremium> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsurancePremium> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ReinsurancePremium> findByContactEmail3(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsurancePremium> findByPremiumNo2(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<ReinsurancePremium> findByCountryCode3(String countryCode) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsurancePremium> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsurancePremium> findByCreatedBy2(String createdBy) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsurancePremium> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsurancePremium> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsurancePremium> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsurancePremium> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsurancePremium> findByContactEmail4(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsurancePremium> findByCreatedBy3(String createdBy) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsurancePremium> findByCreatedBy4(String createdBy) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsurancePremium> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsurancePremium> findByInsuredName4(String insuredName) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsurancePremium> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsurancePremium> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsurancePremium> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsurancePremium> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsurancePremium> findByContactEmail5(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsurancePremium> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ReinsurancePremium> findByCreatedBy5(String createdBy) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsurancePremium> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsurancePremium> findByCreatedBy6(String createdBy) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsurancePremium> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsurancePremium> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsurancePremium> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsurancePremium> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsurancePremium> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsurancePremium> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsurancePremium> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsurancePremium> findByPremiumNo3(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<ReinsurancePremium> findByInsuredName5(String insuredName) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsurancePremium> findByCountryCode4(String countryCode) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsurancePremium> findByPremiumNo4(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<ReinsurancePremium> findByInsuredName6(String insuredName) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsurancePremium> findByPerilCode(String perilCode) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsurancePremium> findByCountryCode5(String countryCode) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsurancePremium> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT PREMIUM_NO, REINSURANCE_REF, CONTACT_EMAIL, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.REINSURANCE_PREMIUM WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

}
