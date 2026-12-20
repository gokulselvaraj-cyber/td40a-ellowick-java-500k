/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceClauseRepository - generated from the policy administration domain model; maintained by hand since 2023-11-13.
 */
package com.ellowick.claims.reinsurance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens reinsurance clause before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2024-11-13
 */
@Repository
public class ReinsuranceClauseRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceClause> MAPPER = (rs, row) -> {
        ReinsuranceClause entity = new ReinsuranceClause();
        entity.setClauseNo(rs.getString("CLAUSE_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public ReinsuranceClauseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceClause> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceClause> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceClause> findByClauseNo(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<ReinsuranceClause> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceClause> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceClause> findByRemarks(String remarks) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceClause> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceClause> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ReinsuranceClause> findByRemarks2(String remarks) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceClause> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceClause> findByRemarks3(String remarks) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceClause> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceClause> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceClause> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceClause> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceClause> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceClause> findByClauseNo2(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<ReinsuranceClause> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceClause> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceClause> findByRemarks4(String remarks) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceClause> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, REINSURANCE_REF, SETTLEMENT_DATE, REMARKS, BROKER_REF FROM ELW.REINSURANCE_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

}
