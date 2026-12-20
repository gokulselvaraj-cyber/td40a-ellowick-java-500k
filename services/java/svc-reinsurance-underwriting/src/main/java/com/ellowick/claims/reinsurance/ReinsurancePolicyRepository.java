/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsurancePolicyRepository - generated from the policy administration domain model; maintained by hand since 2003-11-19.
 */
package com.ellowick.claims.reinsurance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts reinsurance policy when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2014-08-18
 */
@Repository
public class ReinsurancePolicyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsurancePolicy> MAPPER = (rs, row) -> {
        ReinsurancePolicy entity = new ReinsurancePolicy();
        entity.setPolicyNo(rs.getString("POLICY_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        return entity;
    };

    public ReinsurancePolicyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsurancePolicy> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsurancePolicy> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsurancePolicy> findByTreatyRef(String treatyRef) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsurancePolicy> findByCreatedBy(String createdBy) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsurancePolicy> findByPolicyNo(String policyNo) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<ReinsurancePolicy> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsurancePolicy> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsurancePolicy> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsurancePolicy> findByQuantity(int quantity) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsurancePolicy> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsurancePolicy> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsurancePolicy> findByQuantity2(int quantity) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsurancePolicy> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsurancePolicy> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsurancePolicy> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsurancePolicy> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsurancePolicy> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsurancePolicy> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsurancePolicy> findByPolicyNo2(String policyNo) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<ReinsurancePolicy> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsurancePolicy> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsurancePolicy> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsurancePolicy> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsurancePolicy> findByPolicyNo3(String policyNo) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<ReinsurancePolicy> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsurancePolicy> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ReinsurancePolicy> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsurancePolicy> findByCreatedBy2(String createdBy) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsurancePolicy> findByCreatedBy3(String createdBy) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsurancePolicy> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsurancePolicy> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsurancePolicy> findByPolicyNo4(String policyNo) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<ReinsurancePolicy> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsurancePolicy> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsurancePolicy> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsurancePolicy> findByCreatedBy4(String createdBy) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsurancePolicy> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsurancePolicy> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsurancePolicy> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT POLICY_NO, REINSURANCE_REF, SETTLEMENT_DATE, APPROVED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_POLICY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

}
