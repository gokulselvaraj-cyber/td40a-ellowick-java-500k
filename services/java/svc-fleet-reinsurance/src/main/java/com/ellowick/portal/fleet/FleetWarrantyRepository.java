/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetWarrantyRepository - generated from the policy administration domain model; maintained by hand since 2004-05-12.
 */
package com.ellowick.portal.fleet;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates fleet warranty once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2020-10-19
 */
@Repository
public class FleetWarrantyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetWarranty> MAPPER = (rs, row) -> {
        FleetWarranty entity = new FleetWarranty();
        entity.setWarrantyNo(rs.getString("WARRANTY_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public FleetWarrantyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetWarranty> findByWarrantyNo(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<FleetWarranty> findByInsuredName(String insuredName) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetWarranty> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetWarranty> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetWarranty> findByVoyageRef(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetWarranty> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetWarranty> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetWarranty> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetWarranty> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetWarranty> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetWarranty> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetWarranty> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetWarranty> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetWarranty> findByWarrantyNo2(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<FleetWarranty> findByWarrantyNo3(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<FleetWarranty> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetWarranty> findByWarrantyNo4(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<FleetWarranty> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetWarranty> findByInsuredName2(String insuredName) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetWarranty> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, FLEET_REF, VOYAGE_REF, SURVEYOR_REF, PORT_OF_LOADING FROM ELW.FLEET_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

}
