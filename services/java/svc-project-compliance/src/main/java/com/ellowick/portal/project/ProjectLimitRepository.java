/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectLimitRepository - generated from the policy administration domain model; maintained by hand since 2017-11-26.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates project limit once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2022-10-27
 */
@Repository
public class ProjectLimitRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectLimit> MAPPER = (rs, row) -> {
        ProjectLimit entity = new ProjectLimit();
        entity.setLimitNo(rs.getString("LIMIT_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public ProjectLimitRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectLimit> findByPriority(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectLimit> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectLimit> findByLineCount(int lineCount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectLimit> findByLimitNo(String limitNo) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<ProjectLimit> findByPriority2(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectLimit> findByProjectRef(String projectRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectLimit> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectLimit> findByPriority3(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectLimit> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectLimit> findByVoyageRef(String voyageRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectLimit> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectLimit> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectLimit> findByPriority4(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByPriority5(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectLimit> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectLimit> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectLimit> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectLimit> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectLimit> findByPriority6(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByPriority7(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByCancelledFlag8(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectLimit> findByProjectRef2(String projectRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectLimit> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectLimit> findByPriority8(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByLimitNo2(String limitNo) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<ProjectLimit> findByPriority9(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByLineCount2(int lineCount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectLimit> findByCancelledFlag9(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectLimit> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectLimit> findByLineCount3(int lineCount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectLimit> findByLineCount4(int lineCount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectLimit> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectLimit> findByLineCount5(int lineCount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectLimit> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectLimit> findByPriority10(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByLineCount6(int lineCount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectLimit> findByProjectRef3(String projectRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectLimit> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectLimit> findByProjectRef4(String projectRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectLimit> findByPriority11(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByPriority12(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectLimit> findByLineCount7(int lineCount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectLimit> findByLimitNo3(String limitNo) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<ProjectLimit> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectLimit> findByLineCount8(int lineCount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectLimit> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectLimit> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectLimit> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectLimit> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectLimit> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectLimit> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectLimit> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectLimit> findByProjectRef5(String projectRef) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectLimit> findByPriority13(int priority) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectLimit> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT LIMIT_NO, PROJECT_REF, LINE_COUNT, PRIORITY, CANCELLED_FLAG FROM ELW.PROJECT_LIMIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

}
