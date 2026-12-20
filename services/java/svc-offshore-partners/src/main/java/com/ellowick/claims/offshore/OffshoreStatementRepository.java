/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreStatementRepository - generated from the policy administration domain model; maintained by hand since 1999-02-12.
 */
package com.ellowick.claims.offshore;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates offshore statement before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2006-06-24
 */
@Repository
public class OffshoreStatementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreStatement> MAPPER = (rs, row) -> {
        OffshoreStatement entity = new OffshoreStatement();
        entity.setStatementNo(rs.getString("STATEMENT_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public OffshoreStatementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreStatement> findByPriority(int priority) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreStatement> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreStatement> findByLineCount(int lineCount) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreStatement> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreStatement> findByStatementNo(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreStatement> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreStatement> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreStatement> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreStatement> findByStatementNo2(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByPriority2(int priority) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreStatement> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreStatement> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreStatement> findByStatementNo3(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByPriority3(int priority) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreStatement> findByStatementNo4(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByStatementNo5(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreStatement> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreStatement> findByStatementNo6(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByStatementNo7(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreStatement> findByRemarks(String remarks) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreStatement> findByStatementNo8(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByLineCount2(int lineCount) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreStatement> findByStatementNo9(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByRemarks2(String remarks) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreStatement> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreStatement> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreStatement> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreStatement> findByLineCount3(int lineCount) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreStatement> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreStatement> findByRemarks3(String remarks) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreStatement> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreStatement> findByStatementNo10(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreStatement> findByStatementNo11(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreStatement> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreStatement> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreStatement> findByStatementNo12(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByPriority4(int priority) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreStatement> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreStatement> findByOffshoreRef6(String offshoreRef) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreStatement> findByStatementNo13(String statementNo) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<OffshoreStatement> findByPriority5(int priority) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreStatement> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreStatement> findByOffshoreRef7(String offshoreRef) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreStatement> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreStatement> findByPriority6(int priority) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreStatement> findByOffshoreRef8(String offshoreRef) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreStatement> findByPriority7(int priority) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreStatement> findByLineCount4(int lineCount) {
        String sql = "SELECT STATEMENT_NO, OFFSHORE_REF, UPDATED_TS, REMARKS, CREATED_TS FROM ELW.OFFSHORE_STATEMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

}
