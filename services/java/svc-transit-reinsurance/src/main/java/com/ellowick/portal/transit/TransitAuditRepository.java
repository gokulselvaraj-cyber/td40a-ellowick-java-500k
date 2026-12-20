/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitAuditRepository - generated from the policy administration domain model; maintained by hand since 2017-04-19.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates transit audit ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2002-07-09
 */
@Repository
public class TransitAuditRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitAudit> MAPPER = (rs, row) -> {
        TransitAudit entity = new TransitAudit();
        entity.setAuditNo(rs.getString("AUDIT_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public TransitAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitAudit> findByBrokerRef(String brokerRef) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitAudit> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitAudit> findByVesselName(String vesselName) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitAudit> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitAudit> findByTransitRef(String transitRef) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitAudit> findByVesselName2(String vesselName) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitAudit> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitAudit> findByAuditNo(String auditNo) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<TransitAudit> findByAuditNo2(String auditNo) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<TransitAudit> findByCreatedBy(String createdBy) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitAudit> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitAudit> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitAudit> findByAuditNo3(String auditNo) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<TransitAudit> findByAuditNo4(String auditNo) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<TransitAudit> findByAuditNo5(String auditNo) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<TransitAudit> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitAudit> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitAudit> findByTransitRef2(String transitRef) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitAudit> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitAudit> findByAuditNo6(String auditNo) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<TransitAudit> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitAudit> findByStatusCode(String statusCode) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitAudit> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, TRANSIT_REF, CANCELLED_FLAG, BROKER_REF, SUM_INSURED FROM ELW.TRANSIT_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

}
