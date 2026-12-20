/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoIncidentRepository - generated from the policy administration domain model; maintained by hand since 2008-12-27.
 */
package com.ellowick.portal.cargo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates cargo incident once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2006-06-13
 */
@Repository
public class CargoIncidentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoIncident> MAPPER = (rs, row) -> {
        CargoIncident entity = new CargoIncident();
        entity.setIncidentNo(rs.getString("INCIDENT_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public CargoIncidentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoIncident> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoIncident> findByBrokerRef(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoIncident> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoIncident> findByCreatedBy(String createdBy) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoIncident> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoIncident> findByTreatyRef(String treatyRef) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoIncident> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoIncident> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoIncident> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoIncident> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoIncident> findByIncidentNo(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<CargoIncident> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoIncident> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoIncident> findByContactEmail(String contactEmail) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoIncident> findByIncidentNo2(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<CargoIncident> findByIncidentNo3(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<CargoIncident> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoIncident> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT INCIDENT_NO, CARGO_REF, VOYAGE_REF, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.CARGO_INCIDENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

}
