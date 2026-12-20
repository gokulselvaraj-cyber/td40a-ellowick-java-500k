/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceReconciliationRepository - generated from the policy administration domain model; maintained by hand since 2012-04-28.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses reinsurance reconciliation once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2008-06-15
 */
@Repository
public class ReinsuranceReconciliationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceReconciliation> MAPPER = (rs, row) -> {
        ReinsuranceReconciliation entity = new ReinsuranceReconciliation();
        entity.setReconciliationNo(rs.getString("RECONCILIATION_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public ReinsuranceReconciliationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceReconciliation> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceReconciliation> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceReconciliation> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceReconciliation> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceReconciliation> findByInsuredName(String insuredName) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceReconciliation> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceReconciliation> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceReconciliation> findByStatusCode(String statusCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceReconciliation> findByPerilCode(String perilCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceReconciliation> findByStatusCode2(String statusCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceReconciliation> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceReconciliation> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceReconciliation> findByStatusCode3(String statusCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceReconciliation> findByLineCount(int lineCount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceReconciliation> findByLineCount2(int lineCount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceReconciliation> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceReconciliation> findByStatusCode4(String statusCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceReconciliation> findByStatusCode5(String statusCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceReconciliation> findByStatusCode6(String statusCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceReconciliation> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceReconciliation> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceReconciliation> findByInsuredName2(String insuredName) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceReconciliation> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceReconciliation> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceReconciliation> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceReconciliation> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceReconciliation> findByPerilCode2(String perilCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceReconciliation> findByInsuredName3(String insuredName) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceReconciliation> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceReconciliation> findByLineCount3(int lineCount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceReconciliation> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceReconciliation> findByLineCount4(int lineCount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceReconciliation> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceReconciliation> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceReconciliation> findByPerilCode3(String perilCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceReconciliation> findByLineCount5(int lineCount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceReconciliation> findByStatusCode7(String statusCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceReconciliation> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceReconciliation> findByPerilCode4(String perilCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceReconciliation> findByPerilCode5(String perilCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceReconciliation> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceReconciliation> findByLineCount6(int lineCount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceReconciliation> findByInsuredName4(String insuredName) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceReconciliation> findByLineCount7(int lineCount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceReconciliation> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceReconciliation> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceReconciliation> findByReconciliationNo(String reconciliationNo) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE RECONCILIATION_NO = ?";
        return jdbc.query(sql, MAPPER, reconciliationNo);
    }

    public List<ReinsuranceReconciliation> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceReconciliation> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceReconciliation> findByLineCount8(int lineCount) {
        String sql = "SELECT RECONCILIATION_NO, REINSURANCE_REF, INSURED_NAME, GROSS_AMOUNT, UPDATED_TS FROM ELW.REINSURANCE_RECONCILIATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

}
