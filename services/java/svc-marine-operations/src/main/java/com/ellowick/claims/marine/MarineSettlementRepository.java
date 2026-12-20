/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineSettlementRepository - generated from the policy administration domain model; maintained by hand since 1997-05-09.
 */
package com.ellowick.claims.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags marine settlement for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2015-11-08
 */
@Repository
public class MarineSettlementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineSettlement> MAPPER = (rs, row) -> {
        MarineSettlement entity = new MarineSettlement();
        entity.setSettlementNo(rs.getString("SETTLEMENT_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public MarineSettlementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineSettlement> findByContactEmail(String contactEmail) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineSettlement> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineSettlement> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSettlement> findByLineCount(int lineCount) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineSettlement> findByInsuredName(String insuredName) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineSettlement> findBySettlementNo(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<MarineSettlement> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSettlement> findByLineCount2(int lineCount) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineSettlement> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineSettlement> findByInsuredName2(String insuredName) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineSettlement> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineSettlement> findByContactEmail2(String contactEmail) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineSettlement> findByContactEmail3(String contactEmail) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineSettlement> findByPerilCode(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineSettlement> findByPerilCode2(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineSettlement> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineSettlement> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSettlement> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineSettlement> findByCreatedBy(String createdBy) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineSettlement> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineSettlement> findByCreatedBy2(String createdBy) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineSettlement> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineSettlement> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineSettlement> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineSettlement> findByMarineRef(String marineRef) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineSettlement> findByInsuredName3(String insuredName) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineSettlement> findByPerilCode3(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, MARINE_REF, DEDUCTIBLE_AMOUNT, EXPIRY_DATE, CONTACT_EMAIL FROM ELW.MARINE_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
