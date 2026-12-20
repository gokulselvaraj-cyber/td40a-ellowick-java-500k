/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreQuoteRepository - generated from the policy administration domain model; maintained by hand since 2015-10-24.
 */
package com.ellowick.portal.offshore;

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
 * Component that reconciles offshore quote for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2001-06-04
 */
@Repository
public class OffshoreQuoteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreQuote> MAPPER = (rs, row) -> {
        OffshoreQuote entity = new OffshoreQuote();
        entity.setQuoteNo(rs.getString("QUOTE_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public OffshoreQuoteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreQuote> findByQuantity(int quantity) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreQuote> findByQuoteNo(String quoteNo) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE QUOTE_NO = ?";
        return jdbc.query(sql, MAPPER, quoteNo);
    }

    public List<OffshoreQuote> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreQuote> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreQuote> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreQuote> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreQuote> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreQuote> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreQuote> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreQuote> findByQuantity2(int quantity) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreQuote> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreQuote> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreQuote> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreQuote> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreQuote> findByVesselName(String vesselName) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreQuote> findByQuantity3(int quantity) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreQuote> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreQuote> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreQuote> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreQuote> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreQuote> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreQuote> findByQuantity4(int quantity) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreQuote> findByQuantity5(int quantity) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreQuote> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreQuote> findByVesselName2(String vesselName) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreQuote> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreQuote> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreQuote> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreQuote> findByInsuredName(String insuredName) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreQuote> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreQuote> findByQuantity6(int quantity) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreQuote> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreQuote> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreQuote> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreQuote> findByQuoteNo2(String quoteNo) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE QUOTE_NO = ?";
        return jdbc.query(sql, MAPPER, quoteNo);
    }

    public List<OffshoreQuote> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreQuote> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreQuote> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreQuote> findByVesselName3(String vesselName) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreQuote> findByQuantity7(int quantity) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreQuote> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreQuote> findByVesselName4(String vesselName) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreQuote> findByQuoteNo3(String quoteNo) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE QUOTE_NO = ?";
        return jdbc.query(sql, MAPPER, quoteNo);
    }

    public List<OffshoreQuote> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreQuote> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreQuote> findByQuoteNo4(String quoteNo) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE QUOTE_NO = ?";
        return jdbc.query(sql, MAPPER, quoteNo);
    }

    public List<OffshoreQuote> findByQuoteNo5(String quoteNo) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE QUOTE_NO = ?";
        return jdbc.query(sql, MAPPER, quoteNo);
    }

    public List<OffshoreQuote> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, VESSEL_NAME, INSURED_NAME FROM ELW.OFFSHORE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

}
