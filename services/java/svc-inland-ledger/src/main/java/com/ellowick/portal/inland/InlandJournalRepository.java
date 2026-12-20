/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandJournalRepository - generated from the policy administration domain model; maintained by hand since 2020-10-13.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves inland journal for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2013-11-02
 */
@Repository
public class InlandJournalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandJournal> MAPPER = (rs, row) -> {
        InlandJournal entity = new InlandJournal();
        entity.setJournalNo(rs.getString("JOURNAL_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        return entity;
    };

    public InlandJournalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandJournal> findByCargoClass(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandJournal> findByLineCount(int lineCount) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandJournal> findByCargoClass2(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandJournal> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandJournal> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandJournal> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandJournal> findByInlandRef(String inlandRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandJournal> findByCargoClass3(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandJournal> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandJournal> findByCreatedBy(String createdBy) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandJournal> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandJournal> findByBrokerRef(String brokerRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandJournal> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandJournal> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandJournal> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandJournal> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandJournal> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandJournal> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandJournal> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandJournal> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandJournal> findByTreatyRef(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandJournal> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandJournal> findByJournalNo(String journalNo) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<InlandJournal> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandJournal> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandJournal> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandJournal> findByInlandRef2(String inlandRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandJournal> findByCreatedBy2(String createdBy) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandJournal> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandJournal> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandJournal> findByCreatedBy3(String createdBy) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandJournal> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandJournal> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandJournal> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandJournal> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandJournal> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, INLAND_REF, EFFECTIVE_DATE, SURVEYOR_REF, CARGO_CLASS FROM ELW.INLAND_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
