/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityTreatyRepository - generated from the policy administration domain model; maintained by hand since 2020-11-10.
 */
package com.ellowick.portal.liability;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates liability treaty ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2013-02-18
 */
@Repository
public class LiabilityTreatyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityTreaty> MAPPER = (rs, row) -> {
        LiabilityTreaty entity = new LiabilityTreaty();
        entity.setTreatyNo(rs.getString("TREATY_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        return entity;
    };

    public LiabilityTreatyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityTreaty> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityTreaty> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityTreaty> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityTreaty> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityTreaty> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityTreaty> findByContactEmail(String contactEmail) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityTreaty> findByQuantity(int quantity) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityTreaty> findByCreatedBy(String createdBy) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityTreaty> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityTreaty> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityTreaty> findByCreatedBy2(String createdBy) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityTreaty> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityTreaty> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityTreaty> findByContactEmail2(String contactEmail) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityTreaty> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityTreaty> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityTreaty> findByContactEmail3(String contactEmail) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityTreaty> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityTreaty> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityTreaty> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityTreaty> findByCreatedBy3(String createdBy) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityTreaty> findByTreatyNo(String treatyNo) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<LiabilityTreaty> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityTreaty> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilityTreaty> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityTreaty> findByTreatyNo2(String treatyNo) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<LiabilityTreaty> findByContactEmail4(String contactEmail) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityTreaty> findByTreatyNo3(String treatyNo) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<LiabilityTreaty> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilityTreaty> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityTreaty> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityTreaty> findByTreatyNo4(String treatyNo) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<LiabilityTreaty> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilityTreaty> findByTreatyNo5(String treatyNo) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<LiabilityTreaty> findByTreatyNo6(String treatyNo) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<LiabilityTreaty> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityTreaty> findByContactEmail5(String contactEmail) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityTreaty> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityTreaty> findByQuantity2(int quantity) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityTreaty> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityTreaty> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityTreaty> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityTreaty> findByContactEmail6(String contactEmail) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityTreaty> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityTreaty> findByQuantity3(int quantity) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityTreaty> findByCreatedBy4(String createdBy) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityTreaty> findByCreatedBy5(String createdBy) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityTreaty> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityTreaty> findByQuantity4(int quantity) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityTreaty> findByContactEmail7(String contactEmail) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityTreaty> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityTreaty> findByContactEmail8(String contactEmail) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityTreaty> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityTreaty> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityTreaty> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<LiabilityTreaty> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityTreaty> findByContactEmail9(String contactEmail) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityTreaty> findBySurveyorRef7(String surveyorRef) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityTreaty> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityTreaty> findByContactEmail10(String contactEmail) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityTreaty> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityTreaty> findByRatePct8(BigDecimal ratePct) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityTreaty> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT TREATY_NO, LIABILITY_REF, SURVEYOR_REF, QUANTITY, CREATED_BY FROM ELW.LIABILITY_TREATY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

}
