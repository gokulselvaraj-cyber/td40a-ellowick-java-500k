/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectHoldRepository - generated from the policy administration domain model; maintained by hand since 2017-02-14.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts project hold before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 1999-10-01
 */
@Repository
public class ProjectHoldRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectHold> MAPPER = (rs, row) -> {
        ProjectHold entity = new ProjectHold();
        entity.setHoldNo(rs.getString("HOLD_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public ProjectHoldRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectHold> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectHold> findByVesselName(String vesselName) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectHold> findByVesselName2(String vesselName) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectHold> findByPriority(int priority) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectHold> findByInsuredName(String insuredName) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectHold> findByVesselName3(String vesselName) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectHold> findByProjectRef(String projectRef) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectHold> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectHold> findByInsuredName2(String insuredName) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectHold> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectHold> findByVesselName4(String vesselName) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectHold> findByInsuredName3(String insuredName) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectHold> findByHoldNo(String holdNo) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<ProjectHold> findByHoldNo2(String holdNo) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<ProjectHold> findByProjectRef2(String projectRef) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectHold> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectHold> findByLineCount(int lineCount) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectHold> findByVesselName5(String vesselName) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectHold> findByLineCount2(int lineCount) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectHold> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectHold> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectHold> findByInsuredName4(String insuredName) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectHold> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectHold> findByHoldNo3(String holdNo) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<ProjectHold> findByPriority2(int priority) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectHold> findByHoldNo4(String holdNo) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<ProjectHold> findByVesselName6(String vesselName) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectHold> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectHold> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectHold> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectHold> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectHold> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectHold> findByLineCount3(int lineCount) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectHold> findByInsuredName5(String insuredName) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectHold> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectHold> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectHold> findByProjectRef3(String projectRef) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectHold> findByHoldNo5(String holdNo) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<ProjectHold> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT HOLD_NO, PROJECT_REF, SETTLEMENT_DATE, PRIORITY, LINE_COUNT FROM ELW.PROJECT_HOLD WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

}
