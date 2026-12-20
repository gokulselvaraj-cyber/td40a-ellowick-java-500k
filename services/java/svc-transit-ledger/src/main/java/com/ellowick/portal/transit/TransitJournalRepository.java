/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitJournalRepository - generated from the policy administration domain model; maintained by hand since 1995-10-20.
 */
package com.ellowick.portal.transit;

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
 * Component that flags transit journal when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2013-10-12
 */
@Repository
public class TransitJournalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitJournal> MAPPER = (rs, row) -> {
        TransitJournal entity = new TransitJournal();
        entity.setJournalNo(rs.getString("JOURNAL_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setRemarks(rs.getString("REMARKS"));
        return entity;
    };

    public TransitJournalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitJournal> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitJournal> findByInsuredName(String insuredName) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitJournal> findByJournalNo(String journalNo) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<TransitJournal> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitJournal> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitJournal> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitJournal> findByInsuredName2(String insuredName) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitJournal> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitJournal> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitJournal> findByJournalNo2(String journalNo) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<TransitJournal> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitJournal> findByTransitRef(String transitRef) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitJournal> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitJournal> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitJournal> findByInsuredName3(String insuredName) {
        String sql = "SELECT JOURNAL_NO, TRANSIT_REF, SETTLEMENT_DATE, INSURED_NAME, REMARKS FROM ELW.TRANSIT_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

}
