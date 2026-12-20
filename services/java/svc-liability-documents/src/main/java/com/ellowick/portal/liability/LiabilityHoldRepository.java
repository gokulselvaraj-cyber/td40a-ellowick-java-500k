/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityHoldRepository - generated from the policy administration domain model; maintained by hand since 2016-01-17.
 */
package com.ellowick.portal.liability;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles liability hold when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2007-05-16
 */
@Repository
public class LiabilityHoldRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityHold> MAPPER = (rs, row) -> {
        LiabilityHold entity = new LiabilityHold();
        entity.setHoldNo(rs.getString("HOLD_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public LiabilityHoldRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityHold> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityHold> findByVesselName(String vesselName) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityHold> findByPriority(int priority) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityHold> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityHold> findByPriority2(int priority) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityHold> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityHold> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityHold> findByPriority3(int priority) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityHold> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityHold> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityHold> findByPriority4(int priority) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityHold> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityHold> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityHold> findByPriority5(int priority) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityHold> findByStatusCode(String statusCode) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityHold> findByPriority6(int priority) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityHold> findByHoldNo(String holdNo) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<LiabilityHold> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityHold> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityHold> findByVesselName2(String vesselName) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityHold> findByStatusCode2(String statusCode) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityHold> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityHold> findByPriority7(int priority) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityHold> findByStatusCode3(String statusCode) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityHold> findByStatusCode4(String statusCode) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityHold> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityHold> findByHoldNo2(String holdNo) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<LiabilityHold> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityHold> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityHold> findByHoldNo3(String holdNo) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<LiabilityHold> findByHoldNo4(String holdNo) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<LiabilityHold> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityHold> findByHoldNo5(String holdNo) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<LiabilityHold> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityHold> findByHoldNo6(String holdNo) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<LiabilityHold> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityHold> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT HOLD_NO, LIABILITY_REF, LIEN_FLAG, PRIORITY, UPDATED_TS FROM ELW.LIABILITY_HOLD WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

}
