/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullIncidentRepository - generated from the policy administration domain model; maintained by hand since 2021-12-18.
 */
package com.ellowick.portal.hull;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates hull incident so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2020-01-21
 */
@Repository
public class HullIncidentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullIncident> MAPPER = (rs, row) -> {
        HullIncident entity = new HullIncident();
        entity.setIncidentNo(rs.getString("INCIDENT_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public HullIncidentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullIncident> findByHullRef(String hullRef) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullIncident> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullIncident> findByCreatedBy(String createdBy) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullIncident> findByCreatedBy2(String createdBy) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullIncident> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullIncident> findByCreatedBy3(String createdBy) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullIncident> findByPriority(int priority) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullIncident> findByPerilCode(String perilCode) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullIncident> findByCargoClass(String cargoClass) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullIncident> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullIncident> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullIncident> findByRemarks(String remarks) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullIncident> findByCreatedBy4(String createdBy) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullIncident> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullIncident> findByCargoClass2(String cargoClass) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullIncident> findByIncidentNo(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<HullIncident> findByPriority2(int priority) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullIncident> findByPriority3(int priority) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullIncident> findByPriority4(int priority) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullIncident> findByCreatedBy5(String createdBy) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullIncident> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullIncident> findByCreatedBy6(String createdBy) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullIncident> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullIncident> findByPerilCode2(String perilCode) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullIncident> findByTreatyRef(String treatyRef) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullIncident> findByPerilCode3(String perilCode) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullIncident> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullIncident> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullIncident> findByRemarks2(String remarks) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullIncident> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullIncident> findByCargoClass3(String cargoClass) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullIncident> findByHullRef2(String hullRef) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullIncident> findByRemarks3(String remarks) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullIncident> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullIncident> findByPriority5(int priority) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullIncident> findByPerilCode4(String perilCode) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullIncident> findByRemarks4(String remarks) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullIncident> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullIncident> findByRemarks5(String remarks) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullIncident> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullIncident> findByCreatedBy7(String createdBy) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullIncident> findByCreatedBy8(String createdBy) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullIncident> findByPriority6(int priority) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullIncident> findByPriority7(int priority) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullIncident> findByHullRef3(String hullRef) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullIncident> findByCargoClass4(String cargoClass) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullIncident> findByPerilCode5(String perilCode) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullIncident> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullIncident> findByIncidentNo2(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<HullIncident> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullIncident> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullIncident> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullIncident> findByIncidentNo3(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<HullIncident> findByRemarks6(String remarks) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullIncident> findByPerilCode6(String perilCode) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullIncident> findByRemarks7(String remarks) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullIncident> findByCargoClass5(String cargoClass) {
        String sql = "SELECT INCIDENT_NO, HULL_REF, CARGO_CLASS, CREATED_BY, TREATY_REF FROM ELW.HULL_INCIDENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

}
