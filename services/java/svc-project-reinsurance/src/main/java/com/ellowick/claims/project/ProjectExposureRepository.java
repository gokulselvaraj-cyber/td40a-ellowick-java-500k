/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectExposureRepository - generated from the policy administration domain model; maintained by hand since 2014-12-24.
 */
package com.ellowick.claims.project;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses project exposure for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2013-10-15
 */
@Repository
public class ProjectExposureRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectExposure> MAPPER = (rs, row) -> {
        ProjectExposure entity = new ProjectExposure();
        entity.setExposureNo(rs.getString("EXPOSURE_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public ProjectExposureRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectExposure> findByProjectRef(String projectRef) {
        String sql = "SELECT EXPOSURE_NO, PROJECT_REF, GROSS_WEIGHT_KG, CURRENCY_CODE, BROKER_REF FROM ELW.PROJECT_EXPOSURE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectExposure> findByVesselName(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, PROJECT_REF, GROSS_WEIGHT_KG, CURRENCY_CODE, BROKER_REF FROM ELW.PROJECT_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectExposure> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT EXPOSURE_NO, PROJECT_REF, GROSS_WEIGHT_KG, CURRENCY_CODE, BROKER_REF FROM ELW.PROJECT_EXPOSURE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectExposure> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT EXPOSURE_NO, PROJECT_REF, GROSS_WEIGHT_KG, CURRENCY_CODE, BROKER_REF FROM ELW.PROJECT_EXPOSURE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectExposure> findByBrokerRef(String brokerRef) {
        String sql = "SELECT EXPOSURE_NO, PROJECT_REF, GROSS_WEIGHT_KG, CURRENCY_CODE, BROKER_REF FROM ELW.PROJECT_EXPOSURE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectExposure> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT EXPOSURE_NO, PROJECT_REF, GROSS_WEIGHT_KG, CURRENCY_CODE, BROKER_REF FROM ELW.PROJECT_EXPOSURE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectExposure> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT EXPOSURE_NO, PROJECT_REF, GROSS_WEIGHT_KG, CURRENCY_CODE, BROKER_REF FROM ELW.PROJECT_EXPOSURE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectExposure> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT EXPOSURE_NO, PROJECT_REF, GROSS_WEIGHT_KG, CURRENCY_CODE, BROKER_REF FROM ELW.PROJECT_EXPOSURE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectExposure> findByVoyageRef(String voyageRef) {
        String sql = "SELECT EXPOSURE_NO, PROJECT_REF, GROSS_WEIGHT_KG, CURRENCY_CODE, BROKER_REF FROM ELW.PROJECT_EXPOSURE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectExposure> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT EXPOSURE_NO, PROJECT_REF, GROSS_WEIGHT_KG, CURRENCY_CODE, BROKER_REF FROM ELW.PROJECT_EXPOSURE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectExposure> findByCargoClass(String cargoClass) {
        String sql = "SELECT EXPOSURE_NO, PROJECT_REF, GROSS_WEIGHT_KG, CURRENCY_CODE, BROKER_REF FROM ELW.PROJECT_EXPOSURE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

}
