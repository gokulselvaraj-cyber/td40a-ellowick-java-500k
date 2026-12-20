/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandQuoteRepository - generated from the policy administration domain model; maintained by hand since 2010-08-14.
 */
package com.ellowick.portal.inland;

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
 * Component that enriches inland quote for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2011-12-14
 */
@Repository
public class InlandQuoteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandQuote> MAPPER = (rs, row) -> {
        InlandQuote entity = new InlandQuote();
        entity.setQuoteNo(rs.getString("QUOTE_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public InlandQuoteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandQuote> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandQuote> findByInlandRef(String inlandRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandQuote> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandQuote> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandQuote> findByTreatyRef(String treatyRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandQuote> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandQuote> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandQuote> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandQuote> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandQuote> findByInlandRef2(String inlandRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandQuote> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandQuote> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandQuote> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandQuote> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandQuote> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandQuote> findByLineCount(int lineCount) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandQuote> findByQuoteNo(String quoteNo) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE QUOTE_NO = ?";
        return jdbc.query(sql, MAPPER, quoteNo);
    }

    public List<InlandQuote> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandQuote> findByPerilCode(String perilCode) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandQuote> findByInlandRef3(String inlandRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandQuote> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandQuote> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandQuote> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandQuote> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandQuote> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandQuote> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandQuote> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandQuote> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandQuote> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandQuote> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandQuote> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandQuote> findByLineCount2(int lineCount) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandQuote> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandQuote> findByPerilCode2(String perilCode) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandQuote> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandQuote> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandQuote> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandQuote> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandQuote> findBySurveyorRef7(String surveyorRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandQuote> findByPerilCode3(String perilCode) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandQuote> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandQuote> findBySurveyorRef8(String surveyorRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandQuote> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandQuote> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandQuote> findByInlandRef4(String inlandRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandQuote> findByLineCount3(int lineCount) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandQuote> findByInlandRef5(String inlandRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandQuote> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandQuote> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandQuote> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandQuote> findByPerilCode4(String perilCode) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandQuote> findByInlandRef6(String inlandRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandQuote> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandQuote> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandQuote> findBySurveyorRef9(String surveyorRef) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandQuote> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandQuote> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandQuote> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandQuote> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandQuote> findByPerilCode5(String perilCode) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandQuote> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandQuote> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandQuote> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT QUOTE_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, TREATY_REF FROM ELW.INLAND_QUOTE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

}
