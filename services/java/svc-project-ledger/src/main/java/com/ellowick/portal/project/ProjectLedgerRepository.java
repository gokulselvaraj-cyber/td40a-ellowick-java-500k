/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectLedgerRepository - generated from the policy administration domain model; maintained by hand since 2020-03-22.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates project ledger for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2019-03-23
 */
@Repository
public class ProjectLedgerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectLedger> MAPPER = (rs, row) -> {
        ProjectLedger entity = new ProjectLedger();
        entity.setLedgerNo(rs.getString("LEDGER_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public ProjectLedgerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectLedger> findByCreatedBy(String createdBy) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectLedger> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectLedger> findByLineCount(int lineCount) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectLedger> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectLedger> findByRemarks(String remarks) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectLedger> findByRemarks2(String remarks) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectLedger> findByProjectRef(String projectRef) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectLedger> findByLineCount2(int lineCount) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectLedger> findByProjectRef2(String projectRef) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectLedger> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectLedger> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectLedger> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectLedger> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT LEDGER_NO, PROJECT_REF, CURRENCY_CODE, CARGO_CLASS, EFFECTIVE_DATE FROM ELW.PROJECT_LEDGER WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

}
