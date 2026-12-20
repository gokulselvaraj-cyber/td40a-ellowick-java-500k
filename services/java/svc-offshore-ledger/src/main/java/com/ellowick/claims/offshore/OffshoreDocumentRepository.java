/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreDocumentRepository - generated from the policy administration domain model; maintained by hand since 1998-07-16.
 */
package com.ellowick.claims.offshore;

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
 * Component that posts offshore document for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2012-06-19
 */
@Repository
public class OffshoreDocumentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreDocument> MAPPER = (rs, row) -> {
        OffshoreDocument entity = new OffshoreDocument();
        entity.setDocumentNo(rs.getString("DOCUMENT_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public OffshoreDocumentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreDocument> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT DOCUMENT_NO, OFFSHORE_REF, LINE_COUNT, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_DOCUMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreDocument> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT DOCUMENT_NO, OFFSHORE_REF, LINE_COUNT, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_DOCUMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreDocument> findByPerilCode(String perilCode) {
        String sql = "SELECT DOCUMENT_NO, OFFSHORE_REF, LINE_COUNT, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_DOCUMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreDocument> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT DOCUMENT_NO, OFFSHORE_REF, LINE_COUNT, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_DOCUMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreDocument> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT DOCUMENT_NO, OFFSHORE_REF, LINE_COUNT, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_DOCUMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreDocument> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT DOCUMENT_NO, OFFSHORE_REF, LINE_COUNT, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_DOCUMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreDocument> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT DOCUMENT_NO, OFFSHORE_REF, LINE_COUNT, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_DOCUMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreDocument> findByPerilCode2(String perilCode) {
        String sql = "SELECT DOCUMENT_NO, OFFSHORE_REF, LINE_COUNT, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_DOCUMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreDocument> findByDocumentNo(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, OFFSHORE_REF, LINE_COUNT, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<OffshoreDocument> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT DOCUMENT_NO, OFFSHORE_REF, LINE_COUNT, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_DOCUMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreDocument> findByCreatedBy(String createdBy) {
        String sql = "SELECT DOCUMENT_NO, OFFSHORE_REF, LINE_COUNT, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_DOCUMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreDocument> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT DOCUMENT_NO, OFFSHORE_REF, LINE_COUNT, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_DOCUMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

}
