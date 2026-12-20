/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreJournalRepository - generated from the policy administration domain model; maintained by hand since 2002-07-05.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses offshore journal when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2002-10-15
 */
@Repository
public class OffshoreJournalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreJournal> MAPPER = (rs, row) -> {
        OffshoreJournal entity = new OffshoreJournal();
        entity.setJournalNo(rs.getString("JOURNAL_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public OffshoreJournalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreJournal> findByQuantity(int quantity) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreJournal> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreJournal> findByPriority(int priority) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreJournal> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreJournal> findByContactEmail(String contactEmail) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreJournal> findByPriority2(int priority) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreJournal> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreJournal> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreJournal> findByContainerCount(int containerCount) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreJournal> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreJournal> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreJournal> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreJournal> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT JOURNAL_NO, OFFSHORE_REF, RATE_PCT, DEDUCTIBLE_AMOUNT, EXPIRY_DATE FROM ELW.OFFSHORE_JOURNAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

}
