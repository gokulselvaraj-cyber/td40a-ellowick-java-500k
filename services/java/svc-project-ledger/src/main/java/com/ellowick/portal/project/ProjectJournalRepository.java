/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectJournalRepository - generated from the policy administration domain model; maintained by hand since 2002-05-19.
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
 * Component that re-rates project journal when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 1994-03-20
 */
@Repository
public class ProjectJournalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectJournal> MAPPER = (rs, row) -> {
        ProjectJournal entity = new ProjectJournal();
        entity.setJournalNo(rs.getString("JOURNAL_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setRemarks(rs.getString("REMARKS"));
        return entity;
    };

    public ProjectJournalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectJournal> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectJournal> findByBrokerRef(String brokerRef) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectJournal> findByJournalNo(String journalNo) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<ProjectJournal> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectJournal> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectJournal> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectJournal> findByJournalNo2(String journalNo) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<ProjectJournal> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectJournal> findByJournalNo3(String journalNo) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<ProjectJournal> findByCountryCode(String countryCode) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectJournal> findByProjectRef(String projectRef) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectJournal> findByCountryCode2(String countryCode) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectJournal> findByProjectRef2(String projectRef) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectJournal> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectJournal> findByRemarks(String remarks) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectJournal> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectJournal> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectJournal> findByContactEmail(String contactEmail) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectJournal> findByCountryCode3(String countryCode) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectJournal> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectJournal> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectJournal> findByCountryCode4(String countryCode) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectJournal> findByContactEmail2(String contactEmail) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectJournal> findByRemarks2(String remarks) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectJournal> findByRemarks3(String remarks) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectJournal> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectJournal> findByCreatedBy(String createdBy) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectJournal> findByCreatedBy2(String createdBy) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectJournal> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectJournal> findByCountryCode5(String countryCode) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectJournal> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectJournal> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectJournal> findByCountryCode6(String countryCode) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectJournal> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectJournal> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectJournal> findByProjectRef3(String projectRef) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectJournal> findByRemarks4(String remarks) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectJournal> findByRemarks5(String remarks) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectJournal> findByCountryCode7(String countryCode) {
        String sql = "SELECT JOURNAL_NO, PROJECT_REF, CREATED_BY, NET_AMOUNT, REMARKS FROM ELW.PROJECT_JOURNAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
