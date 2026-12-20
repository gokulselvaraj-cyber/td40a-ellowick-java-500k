/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullClaimRepository - generated from the policy administration domain model; maintained by hand since 2001-12-11.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates hull claim when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2001-11-25
 */
@Repository
public class HullClaimRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullClaim> MAPPER = (rs, row) -> {
        HullClaim entity = new HullClaim();
        entity.setClaimNo(rs.getString("CLAIM_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public HullClaimRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullClaim> findByPerilCode(String perilCode) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullClaim> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullClaim> findByLineCount(int lineCount) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullClaim> findByClaimNo(String claimNo) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<HullClaim> findByPriority(int priority) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullClaim> findByClaimNo2(String claimNo) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<HullClaim> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullClaim> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullClaim> findByHullRef(String hullRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullClaim> findByContactEmail(String contactEmail) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullClaim> findByLineCount2(int lineCount) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullClaim> findByLineCount3(int lineCount) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullClaim> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullClaim> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullClaim> findByHullRef2(String hullRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullClaim> findByLineCount4(int lineCount) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullClaim> findByHullRef3(String hullRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullClaim> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullClaim> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullClaim> findByHullRef4(String hullRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullClaim> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullClaim> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullClaim> findByPriority2(int priority) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullClaim> findByLineCount5(int lineCount) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullClaim> findByPriority3(int priority) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullClaim> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullClaim> findByLineCount6(int lineCount) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullClaim> findByPriority4(int priority) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullClaim> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullClaim> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullClaim> findByClaimNo3(String claimNo) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<HullClaim> findByClaimNo4(String claimNo) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<HullClaim> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullClaim> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullClaim> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullClaim> findByHullRef5(String hullRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullClaim> findByPerilCode2(String perilCode) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullClaim> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullClaim> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullClaim> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullClaim> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullClaim> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullClaim> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullClaim> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullClaim> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullClaim> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullClaim> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullClaim> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullClaim> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullClaim> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullClaim> findByLineCount7(int lineCount) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullClaim> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullClaim> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullClaim> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullClaim> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullClaim> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullClaim> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullClaim> findByPerilCode3(String perilCode) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullClaim> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullClaim> findByClaimNo5(String claimNo) {
        String sql = "SELECT CLAIM_NO, HULL_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.HULL_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

}
