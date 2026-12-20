/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceQuoteRepository - generated from the policy administration domain model; maintained by hand since 2023-01-10.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts reinsurance quote when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2022-03-19
 */
@Repository
public class ReinsuranceQuoteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceQuote> MAPPER = (rs, row) -> {
        ReinsuranceQuote entity = new ReinsuranceQuote();
        entity.setQuoteNo(rs.getString("QUOTE_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public ReinsuranceQuoteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceQuote> findByLineCount(int lineCount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceQuote> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceQuote> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceQuote> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceQuote> findByLineCount2(int lineCount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceQuote> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceQuote> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceQuote> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsuranceQuote> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceQuote> findByLineCount3(int lineCount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceQuote> findByStatusCode(String statusCode) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceQuote> findByStatusCode2(String statusCode) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceQuote> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsuranceQuote> findByStatusCode3(String statusCode) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceQuote> findByCargoClass(String cargoClass) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceQuote> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceQuote> findByStatusCode4(String statusCode) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceQuote> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsuranceQuote> findByContainerCount(int containerCount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceQuote> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceQuote> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceQuote> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceQuote> findByCargoClass2(String cargoClass) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceQuote> findByStatusCode5(String statusCode) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceQuote> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceQuote> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceQuote> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceQuote> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceQuote> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceQuote> findByCargoClass3(String cargoClass) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceQuote> findByStatusCode6(String statusCode) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceQuote> findByLineCount4(int lineCount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceQuote> findByCargoClass4(String cargoClass) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceQuote> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceQuote> findByQuoteNo(String quoteNo) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE QUOTE_NO = ?";
        return jdbc.query(sql, MAPPER, quoteNo);
    }

    public List<ReinsuranceQuote> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsuranceQuote> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsuranceQuote> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceQuote> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceQuote> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceQuote> findByStatusCode7(String statusCode) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceQuote> findByContainerCount2(int containerCount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceQuote> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceQuote> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceQuote> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceQuote> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsuranceQuote> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceQuote> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceQuote> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceQuote> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT QUOTE_NO, REINSURANCE_REF, EXPIRY_DATE, LIEN_FLAG, CONTAINER_COUNT FROM ELW.REINSURANCE_QUOTE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

}
