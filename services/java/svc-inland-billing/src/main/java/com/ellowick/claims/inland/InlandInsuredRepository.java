/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandInsuredRepository - generated from the policy administration domain model; maintained by hand since 2014-04-23.
 */
package com.ellowick.claims.inland;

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
 * Component that reconciles inland insured after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2009-02-16
 */
@Repository
public class InlandInsuredRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandInsured> MAPPER = (rs, row) -> {
        InlandInsured entity = new InlandInsured();
        entity.setInsuredNo(rs.getString("INSURED_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public InlandInsuredRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandInsured> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInsured> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInsured> findByContactEmail(String contactEmail) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandInsured> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandInsured> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInsured> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInsured> findByPriority(int priority) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandInsured> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandInsured> findByInsuredNo(String insuredNo) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<InlandInsured> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInsured> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInsured> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInsured> findByPriority2(int priority) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandInsured> findByInsuredNo2(String insuredNo) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<InlandInsured> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInsured> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandInsured> findByInsuredNo3(String insuredNo) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<InlandInsured> findByContactEmail2(String contactEmail) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandInsured> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandInsured> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInsured> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandInsured> findByPriority3(int priority) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandInsured> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandInsured> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandInsured> findByInsuredNo4(String insuredNo) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<InlandInsured> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInsured> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandInsured> findByPriority4(int priority) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandInsured> findByInlandRef(String inlandRef) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInsured> findByInsuredNo5(String insuredNo) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<InlandInsured> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandInsured> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandInsured> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandInsured> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandInsured> findByPortOfDischarge7(String portOfDischarge) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInsured> findByPortOfDischarge8(String portOfDischarge) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInsured> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandInsured> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandInsured> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandInsured> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandInsured> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandInsured> findByPortOfDischarge9(String portOfDischarge) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandInsured> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandInsured> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandInsured> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInsured> findByPriority5(int priority) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandInsured> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandInsured> findByInsuredNo6(String insuredNo) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<InlandInsured> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandInsured> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandInsured> findByInsuredNo7(String insuredNo) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<InlandInsured> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandInsured> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandInsured> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandInsured> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandInsured> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInsured> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandInsured> findByPriority6(int priority) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandInsured> findByPriority7(int priority) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandInsured> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandInsured> findByContactEmail3(String contactEmail) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandInsured> findByLienFlag8(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandInsured> findByInlandRef2(String inlandRef) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInsured> findByLienFlag9(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandInsured> findByInsuredNo8(String insuredNo) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<InlandInsured> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandInsured> findByInlandRef3(String inlandRef) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInsured> findByInlandRef4(String inlandRef) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInsured> findBySettlementDate8(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandInsured> findByInlandRef5(String inlandRef) {
        String sql = "SELECT INSURED_NO, INLAND_REF, PRIORITY, SETTLEMENT_DATE, CREATED_TS FROM ELW.INLAND_INSURED WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

}
