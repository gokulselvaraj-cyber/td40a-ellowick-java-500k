/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectExclusionRepository - generated from the policy administration domain model; maintained by hand since 2024-07-15.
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
 * Component that archives project exclusion when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2018-08-10
 */
@Repository
public class ProjectExclusionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectExclusion> MAPPER = (rs, row) -> {
        ProjectExclusion entity = new ProjectExclusion();
        entity.setExclusionNo(rs.getString("EXCLUSION_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public ProjectExclusionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectExclusion> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectExclusion> findByExclusionNo(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<ProjectExclusion> findByLineCount(int lineCount) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectExclusion> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectExclusion> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectExclusion> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectExclusion> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectExclusion> findByProjectRef(String projectRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectExclusion> findByExclusionNo2(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<ProjectExclusion> findByVesselName(String vesselName) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectExclusion> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectExclusion> findByExclusionNo3(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<ProjectExclusion> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectExclusion> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectExclusion> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectExclusion> findByExclusionNo4(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<ProjectExclusion> findByPerilCode(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectExclusion> findByVesselName2(String vesselName) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectExclusion> findByProjectRef2(String projectRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectExclusion> findByProjectRef3(String projectRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectExclusion> findByProjectRef4(String projectRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectExclusion> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectExclusion> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectExclusion> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectExclusion> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectExclusion> findByLineCount2(int lineCount) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectExclusion> findByTreatyRef(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectExclusion> findByLineCount3(int lineCount) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectExclusion> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectExclusion> findByExclusionNo5(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<ProjectExclusion> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectExclusion> findByProjectRef5(String projectRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectExclusion> findByExclusionNo6(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<ProjectExclusion> findByExclusionNo7(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<ProjectExclusion> findByProjectRef6(String projectRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectExclusion> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectExclusion> findByPerilCode2(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectExclusion> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectExclusion> findByExclusionNo8(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<ProjectExclusion> findByVesselName3(String vesselName) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectExclusion> findByPerilCode3(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectExclusion> findByPerilCode4(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectExclusion> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectExclusion> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectExclusion> findByPerilCode5(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectExclusion> findByExclusionNo9(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<ProjectExclusion> findByLineCount4(int lineCount) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectExclusion> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectExclusion> findByPerilCode6(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectExclusion> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectExclusion> findByProjectRef7(String projectRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectExclusion> findByProjectRef8(String projectRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectExclusion> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectExclusion> findByLineCount5(int lineCount) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectExclusion> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectExclusion> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectExclusion> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectExclusion> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectExclusion> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectExclusion> findByVesselName4(String vesselName) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectExclusion> findByProjectRef9(String projectRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectExclusion> findByTreatyRef8(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectExclusion> findByLineCount6(int lineCount) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectExclusion> findByProjectRef10(String projectRef) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectExclusion> findByLineCount7(int lineCount) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectExclusion> findByExclusionNo10(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, PROJECT_REF, LINE_COUNT, TREATY_REF, PORT_OF_DISCHARGE FROM ELW.PROJECT_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

}
