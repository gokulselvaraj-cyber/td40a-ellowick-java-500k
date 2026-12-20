/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandCancellationRepository - generated from the policy administration domain model; maintained by hand since 1998-10-16.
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
 * Component that posts inland cancellation so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2023-03-21
 */
@Repository
public class InlandCancellationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandCancellation> MAPPER = (rs, row) -> {
        InlandCancellation entity = new InlandCancellation();
        entity.setCancellationNo(rs.getString("CANCELLATION_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        return entity;
    };

    public InlandCancellationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandCancellation> findByContactEmail(String contactEmail) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCancellation> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandCancellation> findByLineCount(int lineCount) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandCancellation> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCancellation> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandCancellation> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCancellation> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCancellation> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCancellation> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandCancellation> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandCancellation> findByInlandRef(String inlandRef) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCancellation> findByLineCount2(int lineCount) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandCancellation> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandCancellation> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCancellation> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandCancellation> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandCancellation> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandCancellation> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCancellation> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandCancellation> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCancellation> findByInsuredName(String insuredName) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandCancellation> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandCancellation> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandCancellation> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandCancellation> findByCancellationNo(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<InlandCancellation> findByInsuredName2(String insuredName) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandCancellation> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCancellation> findByLineCount3(int lineCount) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandCancellation> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandCancellation> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandCancellation> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandCancellation> findByLineCount4(int lineCount) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandCancellation> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandCancellation> findByLineCount5(int lineCount) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandCancellation> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandCancellation> findByCancellationNo2(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<InlandCancellation> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandCancellation> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCancellation> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandCancellation> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandCancellation> findByInsuredName3(String insuredName) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandCancellation> findByInlandRef2(String inlandRef) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCancellation> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCancellation> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandCancellation> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandCancellation> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandCancellation> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandCancellation> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandCancellation> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandCancellation> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandCancellation> findByContactEmail5(String contactEmail) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCancellation> findByInsuredName4(String insuredName) {
        String sql = "SELECT CANCELLATION_NO, INLAND_REF, CREATED_TS, INSURED_NAME, LINE_COUNT FROM ELW.INLAND_CANCELLATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

}
