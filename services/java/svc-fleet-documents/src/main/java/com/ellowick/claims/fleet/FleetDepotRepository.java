/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetDepotRepository - generated from the policy administration domain model; maintained by hand since 2015-12-03.
 */
package com.ellowick.claims.fleet;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches fleet depot when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2015-11-16
 */
@Repository
public class FleetDepotRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetDepot> MAPPER = (rs, row) -> {
        FleetDepot entity = new FleetDepot();
        entity.setDepotNo(rs.getString("DEPOT_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public FleetDepotRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetDepot> findByInsuredName(String insuredName) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetDepot> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetDepot> findByContainerCount(int containerCount) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetDepot> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetDepot> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetDepot> findByInsuredName2(String insuredName) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetDepot> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetDepot> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetDepot> findByFleetRef(String fleetRef) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetDepot> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetDepot> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetDepot> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetDepot> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetDepot> findByFleetRef2(String fleetRef) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetDepot> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetDepot> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetDepot> findByDepotNo(String depotNo) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<FleetDepot> findByFleetRef3(String fleetRef) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetDepot> findByDepotNo2(String depotNo) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<FleetDepot> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetDepot> findByDepotNo3(String depotNo) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<FleetDepot> findByDepotNo4(String depotNo) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<FleetDepot> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetDepot> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetDepot> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetDepot> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetDepot> findByDepotNo5(String depotNo) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<FleetDepot> findByContainerCount2(int containerCount) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetDepot> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetDepot> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetDepot> findByContainerCount3(int containerCount) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetDepot> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetDepot> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetDepot> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetDepot> findByDepotNo6(String depotNo) {
        String sql = "SELECT DEPOT_NO, FLEET_REF, INSURED_NAME, TAX_AMOUNT, REMARKS FROM ELW.FLEET_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

}
