/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilitySalvageRepository - generated from the policy administration domain model; maintained by hand since 2013-05-11.
 */
package com.ellowick.claims.liability;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles liability salvage after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2012-03-12
 */
@Repository
public class LiabilitySalvageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilitySalvage> MAPPER = (rs, row) -> {
        LiabilitySalvage entity = new LiabilitySalvage();
        entity.setSalvageNo(rs.getString("SALVAGE_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public LiabilitySalvageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilitySalvage> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilitySalvage> findByPriority(int priority) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilitySalvage> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilitySalvage> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilitySalvage> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilitySalvage> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilitySalvage> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilitySalvage> findBySalvageNo(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<LiabilitySalvage> findByTreatyRef(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilitySalvage> findByVesselName(String vesselName) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilitySalvage> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilitySalvage> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilitySalvage> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilitySalvage> findByPriority2(int priority) {
        String sql = "SELECT SALVAGE_NO, LIABILITY_REF, PRIORITY, VESSEL_NAME, CURRENCY_CODE FROM ELW.LIABILITY_SALVAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
