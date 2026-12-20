/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetStatementRepository - generated from the policy administration domain model; maintained by hand since 2004-05-26.
 */
package com.ellowick.claims.fleet;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives fleet statement for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2005-10-02
 */
@Repository
public class FleetStatementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetStatement> MAPPER = (rs, row) -> {
        FleetStatement entity = new FleetStatement();
        entity.setStatementNo(rs.getString("STATEMENT_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public FleetStatementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetStatement> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetStatement> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetStatement> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetStatement> findByCreatedBy(String createdBy) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetStatement> findByContainerCount(int containerCount) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetStatement> findByStatementNo(String statementNo) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<FleetStatement> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetStatement> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetStatement> findByContainerCount2(int containerCount) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetStatement> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetStatement> findByContainerCount3(int containerCount) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetStatement> findByContactEmail(String contactEmail) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetStatement> findByCreatedBy2(String createdBy) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetStatement> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetStatement> findByCreatedBy3(String createdBy) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetStatement> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetStatement> findByContainerCount4(int containerCount) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetStatement> findByFleetRef(String fleetRef) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetStatement> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetStatement> findByCreatedBy4(String createdBy) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetStatement> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetStatement> findByContainerCount5(int containerCount) {
        String sql = "SELECT STATEMENT_NO, FLEET_REF, SURVEYOR_REF, CANCELLED_FLAG, CREATED_TS FROM ELW.FLEET_STATEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

}
