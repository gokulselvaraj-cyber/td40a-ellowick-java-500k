/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandPolicyRepository - generated from the policy administration domain model; maintained by hand since 2000-02-22.
 */
package com.ellowick.claims.inland;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates inland policy when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2025-07-03
 */
@Repository
public class InlandPolicyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandPolicy> MAPPER = (rs, row) -> {
        InlandPolicy entity = new InlandPolicy();
        entity.setPolicyNo(rs.getString("POLICY_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public InlandPolicyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandPolicy> findByPerilCode(String perilCode) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandPolicy> findByInlandRef(String inlandRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandPolicy> findByInlandRef2(String inlandRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandPolicy> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandPolicy> findByQuantity(int quantity) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandPolicy> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandPolicy> findByCreatedBy(String createdBy) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandPolicy> findByTreatyRef(String treatyRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandPolicy> findByPerilCode2(String perilCode) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandPolicy> findByPerilCode3(String perilCode) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandPolicy> findByPolicyNo(String policyNo) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<InlandPolicy> findByPolicyNo2(String policyNo) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<InlandPolicy> findByPerilCode4(String perilCode) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandPolicy> findByInlandRef3(String inlandRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandPolicy> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandPolicy> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandPolicy> findByQuantity2(int quantity) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandPolicy> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandPolicy> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandPolicy> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandPolicy> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandPolicy> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandPolicy> findByCreatedBy2(String createdBy) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandPolicy> findByPerilCode5(String perilCode) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandPolicy> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandPolicy> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandPolicy> findByPolicyNo3(String policyNo) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<InlandPolicy> findByQuantity3(int quantity) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandPolicy> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandPolicy> findByPerilCode6(String perilCode) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandPolicy> findByPerilCode7(String perilCode) {
        String sql = "SELECT POLICY_NO, INLAND_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.INLAND_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
