/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceJournalRepository - generated from the policy administration domain model; maintained by hand since 1999-04-16.
 */
package com.ellowick.portal.reinsurance;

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
 * Component that allocates reinsurance journal when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2018-06-20
 */
@Repository
public class ReinsuranceJournalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceJournal> MAPPER = (rs, row) -> {
        ReinsuranceJournal entity = new ReinsuranceJournal();
        entity.setJournalNo(rs.getString("JOURNAL_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        return entity;
    };

    public ReinsuranceJournalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceJournal> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceJournal> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceJournal> findByJournalNo(String journalNo) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<ReinsuranceJournal> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceJournal> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceJournal> findByTreatyRef(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceJournal> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceJournal> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceJournal> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceJournal> findByJournalNo2(String journalNo) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<ReinsuranceJournal> findByInsuredName(String insuredName) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceJournal> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceJournal> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceJournal> findByContainerCount(int containerCount) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceJournal> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceJournal> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceJournal> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceJournal> findByJournalNo3(String journalNo) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<ReinsuranceJournal> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceJournal> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT JOURNAL_NO, REINSURANCE_REF, UPDATED_TS, DEDUCTIBLE_AMOUNT, GROSS_AMOUNT FROM ELW.REINSURANCE_JOURNAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

}
