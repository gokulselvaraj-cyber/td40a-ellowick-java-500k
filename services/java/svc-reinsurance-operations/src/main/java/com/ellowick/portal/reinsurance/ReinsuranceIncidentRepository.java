/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceIncidentRepository - generated from the policy administration domain model; maintained by hand since 2016-08-21.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads reinsurance incident once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2001-08-02
 */
@Repository
public class ReinsuranceIncidentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceIncident> MAPPER = (rs, row) -> {
        ReinsuranceIncident entity = new ReinsuranceIncident();
        entity.setIncidentNo(rs.getString("INCIDENT_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public ReinsuranceIncidentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceIncident> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceIncident> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceIncident> findByIncidentNo(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<ReinsuranceIncident> findByStatusCode(String statusCode) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceIncident> findByStatusCode2(String statusCode) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceIncident> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceIncident> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceIncident> findByBrokerRef(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceIncident> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceIncident> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ReinsuranceIncident> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceIncident> findByIncidentNo2(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<ReinsuranceIncident> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceIncident> findByIncidentNo3(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<ReinsuranceIncident> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ReinsuranceIncident> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceIncident> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceIncident> findByPriority(int priority) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceIncident> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceIncident> findByStatusCode3(String statusCode) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceIncident> findByPriority2(int priority) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceIncident> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceIncident> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceIncident> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceIncident> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceIncident> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceIncident> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceIncident> findByIncidentNo4(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<ReinsuranceIncident> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceIncident> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceIncident> findByVesselName(String vesselName) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceIncident> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceIncident> findByStatusCode4(String statusCode) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceIncident> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceIncident> findByIncidentNo5(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<ReinsuranceIncident> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceIncident> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, REINSURANCE_REF, CREATED_TS, LIEN_FLAG, STATUS_CODE FROM ELW.REINSURANCE_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

}
