/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshorePolicyRepository - generated from the policy administration domain model; maintained by hand since 1999-09-19.
 */
package com.ellowick.claims.offshore;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives offshore policy once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2003-03-04
 */
@Repository
public class OffshorePolicyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshorePolicy> MAPPER = (rs, row) -> {
        OffshorePolicy entity = new OffshorePolicy();
        entity.setPolicyNo(rs.getString("POLICY_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public OffshorePolicyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshorePolicy> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePolicy> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshorePolicy> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshorePolicy> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePolicy> findByContainerCount(int containerCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePolicy> findByContainerCount2(int containerCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePolicy> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshorePolicy> findByRemarks(String remarks) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshorePolicy> findByRemarks2(String remarks) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshorePolicy> findByRemarks3(String remarks) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshorePolicy> findByStatusCode(String statusCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshorePolicy> findByStatusCode2(String statusCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshorePolicy> findByLineCount(int lineCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshorePolicy> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePolicy> findByPolicyNo(String policyNo) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<OffshorePolicy> findByPolicyNo2(String policyNo) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<OffshorePolicy> findByLineCount2(int lineCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshorePolicy> findByContainerCount3(int containerCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePolicy> findByRemarks4(String remarks) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshorePolicy> findByRemarks5(String remarks) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshorePolicy> findByContainerCount4(int containerCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePolicy> findByPerilCode(String perilCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshorePolicy> findByRemarks6(String remarks) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshorePolicy> findByLineCount3(int lineCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshorePolicy> findByRemarks7(String remarks) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshorePolicy> findByStatusCode3(String statusCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshorePolicy> findByPerilCode2(String perilCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshorePolicy> findByLineCount4(int lineCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshorePolicy> findByContainerCount5(int containerCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePolicy> findByContainerCount6(int containerCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePolicy> findByPolicyNo3(String policyNo) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<OffshorePolicy> findByStatusCode4(String statusCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshorePolicy> findByRemarks8(String remarks) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshorePolicy> findByPerilCode3(String perilCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshorePolicy> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePolicy> findByLineCount5(int lineCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshorePolicy> findByContainerCount7(int containerCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePolicy> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshorePolicy> findByRemarks9(String remarks) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshorePolicy> findByStatusCode5(String statusCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshorePolicy> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePolicy> findByContainerCount8(int containerCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePolicy> findByPolicyNo4(String policyNo) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<OffshorePolicy> findByRemarks10(String remarks) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshorePolicy> findByPolicyNo5(String policyNo) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<OffshorePolicy> findByContainerCount9(int containerCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePolicy> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshorePolicy> findByPolicyNo6(String policyNo) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<OffshorePolicy> findByStatusCode6(String statusCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshorePolicy> findByOffshoreRef6(String offshoreRef) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePolicy> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshorePolicy> findByPerilCode4(String perilCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshorePolicy> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshorePolicy> findByContainerCount10(int containerCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePolicy> findByPerilCode5(String perilCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshorePolicy> findByPerilCode6(String perilCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshorePolicy> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshorePolicy> findByLineCount6(int lineCount) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshorePolicy> findByPerilCode7(String perilCode) {
        String sql = "SELECT POLICY_NO, OFFSHORE_REF, REMARKS, SURVEYOR_REF, CONTAINER_COUNT FROM ELW.OFFSHORE_POLICY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
