/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineEndorsementRepository - generated from the policy administration domain model; maintained by hand since 2000-12-15.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves marine endorsement after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2018-03-23
 */
@Repository
public class MarineEndorsementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineEndorsement> MAPPER = (rs, row) -> {
        MarineEndorsement entity = new MarineEndorsement();
        entity.setEndorsementNo(rs.getString("ENDORSEMENT_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        return entity;
    };

    public MarineEndorsementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineEndorsement> findByTreatyRef(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineEndorsement> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByBrokerRef(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineEndorsement> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineEndorsement> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineEndorsement> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineEndorsement> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineEndorsement> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineEndorsement> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineEndorsement> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineEndorsement> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineEndorsement> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineEndorsement> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineEndorsement> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineEndorsement> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineEndorsement> findByLineCount(int lineCount) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineEndorsement> findByTreatyRef8(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineEndorsement> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineEndorsement> findByEndorsementNo(String endorsementNo) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE ENDORSEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, endorsementNo);
    }

    public List<MarineEndorsement> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineEndorsement> findByTreatyRef9(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByLineCount2(int lineCount) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineEndorsement> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineEndorsement> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineEndorsement> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineEndorsement> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineEndorsement> findByMarineRef(String marineRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineEndorsement> findByTreatyRef10(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineEndorsement> findByTreatyRef11(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByTreatyRef12(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByTreatyRef13(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByTreatyRef14(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineEndorsement> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineEndorsement> findByEndorsementNo2(String endorsementNo) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE ENDORSEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, endorsementNo);
    }

    public List<MarineEndorsement> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineEndorsement> findByLineCount3(int lineCount) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineEndorsement> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT ENDORSEMENT_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, TREATY_REF FROM ELW.MARINE_ENDORSEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

}
