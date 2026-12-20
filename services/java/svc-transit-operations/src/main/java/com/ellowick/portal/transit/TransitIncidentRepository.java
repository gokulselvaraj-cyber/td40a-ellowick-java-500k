/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitIncidentRepository - generated from the policy administration domain model; maintained by hand since 1996-01-03.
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
 * Component that validates transit incident ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 1999-12-11
 */
@Repository
public class TransitIncidentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitIncident> MAPPER = (rs, row) -> {
        TransitIncident entity = new TransitIncident();
        entity.setIncidentNo(rs.getString("INCIDENT_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public TransitIncidentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitIncident> findByIncidentNo(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<TransitIncident> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitIncident> findByContainerCount(int containerCount) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitIncident> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitIncident> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitIncident> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitIncident> findByVesselName(String vesselName) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitIncident> findByBrokerRef(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitIncident> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitIncident> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitIncident> findByIncidentNo2(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<TransitIncident> findByStatusCode(String statusCode) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitIncident> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitIncident> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitIncident> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, TRANSIT_REF, VESSEL_NAME, STATUS_CODE, CONTACT_EMAIL FROM ELW.TRANSIT_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

}
