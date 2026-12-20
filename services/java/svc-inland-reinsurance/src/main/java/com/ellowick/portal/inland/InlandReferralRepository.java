/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandReferralRepository - generated from the policy administration domain model; maintained by hand since 2014-11-26.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives inland referral for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2014-05-16
 */
@Repository
public class InlandReferralRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandReferral> MAPPER = (rs, row) -> {
        InlandReferral entity = new InlandReferral();
        entity.setReferralNo(rs.getString("REFERRAL_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public InlandReferralRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandReferral> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandReferral> findByVesselName(String vesselName) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandReferral> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandReferral> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandReferral> findByPerilCode(String perilCode) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandReferral> findByVesselName2(String vesselName) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandReferral> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandReferral> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandReferral> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandReferral> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandReferral> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandReferral> findByVoyageRef(String voyageRef) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandReferral> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandReferral> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandReferral> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandReferral> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandReferral> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandReferral> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandReferral> findByReferralNo(String referralNo) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<InlandReferral> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandReferral> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandReferral> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandReferral> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandReferral> findByReferralNo2(String referralNo) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<InlandReferral> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandReferral> findByReferralNo3(String referralNo) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<InlandReferral> findByVesselName3(String vesselName) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandReferral> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandReferral> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandReferral> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandReferral> findByReferralNo4(String referralNo) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<InlandReferral> findByPerilCode2(String perilCode) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandReferral> findByPerilCode3(String perilCode) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandReferral> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandReferral> findByVesselName4(String vesselName) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandReferral> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandReferral> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandReferral> findByInlandRef(String inlandRef) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandReferral> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandReferral> findByVesselName5(String vesselName) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandReferral> findByVesselName6(String vesselName) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandReferral> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandReferral> findByVesselName7(String vesselName) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandReferral> findByReferralNo5(String referralNo) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<InlandReferral> findByPerilCode4(String perilCode) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandReferral> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandReferral> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandReferral> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandReferral> findByVoyageRef7(String voyageRef) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandReferral> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandReferral> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandReferral> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandReferral> findByReferralNo6(String referralNo) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<InlandReferral> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandReferral> findByPerilCode5(String perilCode) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandReferral> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandReferral> findByReferralNo7(String referralNo) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<InlandReferral> findByVesselName8(String vesselName) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandReferral> findByInlandRef2(String inlandRef) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandReferral> findBySettlementDate8(LocalDate settlementDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandReferral> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandReferral> findByInlandRef3(String inlandRef) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandReferral> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandReferral> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandReferral> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandReferral> findBySettlementDate9(LocalDate settlementDate) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandReferral> findByReferralNo8(String referralNo) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<InlandReferral> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT REFERRAL_NO, INLAND_REF, VESSEL_NAME, VOYAGE_REF, SETTLEMENT_DATE FROM ELW.INLAND_REFERRAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

}
