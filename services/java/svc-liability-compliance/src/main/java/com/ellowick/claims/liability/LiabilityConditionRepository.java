/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityConditionRepository - generated from the policy administration domain model; maintained by hand since 1999-09-24.
 */
package com.ellowick.claims.liability;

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
 * Component that screens liability condition when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 1995-02-12
 */
@Repository
public class LiabilityConditionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityCondition> MAPPER = (rs, row) -> {
        LiabilityCondition entity = new LiabilityCondition();
        entity.setConditionNo(rs.getString("CONDITION_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public LiabilityConditionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityCondition> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityCondition> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCondition> findByPriority(int priority) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCondition> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityCondition> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityCondition> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityCondition> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityCondition> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityCondition> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCondition> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCondition> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityCondition> findByPriority2(int priority) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCondition> findByInsuredName(String insuredName) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCondition> findByInsuredName2(String insuredName) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCondition> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityCondition> findByPriority3(int priority) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCondition> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCondition> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityCondition> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityCondition> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityCondition> findByContactEmail(String contactEmail) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCondition> findByPriority4(int priority) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCondition> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityCondition> findByInsuredName3(String insuredName) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCondition> findByConditionNo(String conditionNo) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<LiabilityCondition> findByInsuredName4(String insuredName) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCondition> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityCondition> findByInsuredName5(String insuredName) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCondition> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCondition> findByInsuredName6(String insuredName) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCondition> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCondition> findByConditionNo2(String conditionNo) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<LiabilityCondition> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCondition> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityCondition> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCondition> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityCondition> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityCondition> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCondition> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityCondition> findByInsuredName7(String insuredName) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCondition> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCondition> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCondition> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCondition> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityCondition> findByLiabilityRef6(String liabilityRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCondition> findByPriority5(int priority) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCondition> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCondition> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityCondition> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityCondition> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCondition> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityCondition> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCondition> findByConditionNo3(String conditionNo) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<LiabilityCondition> findByPriority6(int priority) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCondition> findByPriority7(int priority) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCondition> findByBrokerRef8(String brokerRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCondition> findByExpiryDate8(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityCondition> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityCondition> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityCondition> findByContactEmail5(String contactEmail) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCondition> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityCondition> findByExpiryDate9(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityCondition> findByBrokerRef9(String brokerRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCondition> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT CONDITION_NO, LIABILITY_REF, BROKER_REF, APPROVED_FLAG, CREATED_TS FROM ELW.LIABILITY_CONDITION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

}
