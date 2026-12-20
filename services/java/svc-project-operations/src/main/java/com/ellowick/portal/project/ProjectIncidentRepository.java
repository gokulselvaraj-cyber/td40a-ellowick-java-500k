/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectIncidentRepository - generated from the policy administration domain model; maintained by hand since 2012-06-20.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses project incident for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 1995-12-03
 */
@Repository
public class ProjectIncidentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectIncident> MAPPER = (rs, row) -> {
        ProjectIncident entity = new ProjectIncident();
        entity.setIncidentNo(rs.getString("INCIDENT_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public ProjectIncidentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectIncident> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectIncident> findByPriority(int priority) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectIncident> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectIncident> findByBrokerRef(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectIncident> findByContainerCount(int containerCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectIncident> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectIncident> findByPriority2(int priority) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectIncident> findByLineCount(int lineCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectIncident> findByLineCount2(int lineCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectIncident> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectIncident> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectIncident> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectIncident> findByLineCount3(int lineCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectIncident> findByVesselName(String vesselName) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectIncident> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectIncident> findByVesselName2(String vesselName) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectIncident> findByProjectRef(String projectRef) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectIncident> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectIncident> findByIncidentNo(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<ProjectIncident> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectIncident> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectIncident> findByLineCount4(int lineCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectIncident> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectIncident> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectIncident> findByPriority3(int priority) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectIncident> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectIncident> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectIncident> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectIncident> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectIncident> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectIncident> findByLineCount5(int lineCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectIncident> findByIncidentNo2(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<ProjectIncident> findByContainerCount2(int containerCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectIncident> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectIncident> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectIncident> findByLineCount6(int lineCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectIncident> findByPriority4(int priority) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectIncident> findByContainerCount3(int containerCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectIncident> findByVesselName3(String vesselName) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectIncident> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectIncident> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectIncident> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectIncident> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectIncident> findByLineCount7(int lineCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectIncident> findByLineCount8(int lineCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectIncident> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectIncident> findByPriority5(int priority) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectIncident> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectIncident> findByContainerCount4(int containerCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectIncident> findByLineCount9(int lineCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectIncident> findByLineCount10(int lineCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectIncident> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectIncident> findByPortOfDischarge7(String portOfDischarge) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectIncident> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectIncident> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectIncident> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectIncident> findByLineCount11(int lineCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectIncident> findByPriority6(int priority) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectIncident> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectIncident> findByContainerCount5(int containerCount) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectIncident> findByPerilCode(String perilCode) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectIncident> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectIncident> findByPriority7(int priority) {
        String sql = "SELECT INCIDENT_NO, PROJECT_REF, RATE_PCT, BROKER_REF, LINE_COUNT FROM ELW.PROJECT_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
