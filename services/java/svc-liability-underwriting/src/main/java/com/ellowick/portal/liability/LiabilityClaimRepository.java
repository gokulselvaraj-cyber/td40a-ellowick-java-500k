/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityClaimRepository - generated from the policy administration domain model; maintained by hand since 2010-11-03.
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
 * Component that loads liability claim for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2005-02-13
 */
@Repository
public class LiabilityClaimRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityClaim> MAPPER = (rs, row) -> {
        LiabilityClaim entity = new LiabilityClaim();
        entity.setClaimNo(rs.getString("CLAIM_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public LiabilityClaimRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityClaim> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<LiabilityClaim> findByCreatedBy(String createdBy) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityClaim> findByClaimNo(String claimNo) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<LiabilityClaim> findByClaimNo2(String claimNo) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<LiabilityClaim> findByCountryCode(String countryCode) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityClaim> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<LiabilityClaim> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityClaim> findByCountryCode2(String countryCode) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityClaim> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityClaim> findByCountryCode3(String countryCode) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityClaim> findByCreatedBy3(String createdBy) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityClaim> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityClaim> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityClaim> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClaim> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilityClaim> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClaim> findByCountryCode4(String countryCode) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityClaim> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<LiabilityClaim> findByContactEmail(String contactEmail) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityClaim> findByCargoClass(String cargoClass) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityClaim> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityClaim> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityClaim> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilityClaim> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityClaim> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityClaim> findByInsuredName(String insuredName) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityClaim> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityClaim> findByCountryCode5(String countryCode) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityClaim> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<LiabilityClaim> findByInsuredName2(String insuredName) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityClaim> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityClaim> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityClaim> findByCargoClass3(String cargoClass) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityClaim> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClaim> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityClaim> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityClaim> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClaim> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityClaim> findByCreatedBy4(String createdBy) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityClaim> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityClaim> findByCountryCode6(String countryCode) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityClaim> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClaim> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilityClaim> findByInsuredName3(String insuredName) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityClaim> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilityClaim> findByClaimNo3(String claimNo) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<LiabilityClaim> findByLiabilityRef6(String liabilityRef) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClaim> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityClaim> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityClaim> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityClaim> findByInsuredName4(String insuredName) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityClaim> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityClaim> findByClaimNo4(String claimNo) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<LiabilityClaim> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityClaim> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityClaim> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityClaim> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityClaim> findByCreatedBy5(String createdBy) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityClaim> findByCreatedBy6(String createdBy) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityClaim> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityClaim> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityClaim> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityClaim> findByCreatedBy7(String createdBy) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityClaim> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilityClaim> findByCargoClass4(String cargoClass) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityClaim> findByLiabilityRef7(String liabilityRef) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClaim> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityClaim> findByCreatedBy8(String createdBy) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityClaim> findByInsuredName5(String insuredName) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityClaim> findByInsuredName6(String insuredName) {
        String sql = "SELECT CLAIM_NO, LIABILITY_REF, TAX_AMOUNT, CREATED_BY, PORT_OF_LOADING FROM ELW.LIABILITY_CLAIM WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

}
