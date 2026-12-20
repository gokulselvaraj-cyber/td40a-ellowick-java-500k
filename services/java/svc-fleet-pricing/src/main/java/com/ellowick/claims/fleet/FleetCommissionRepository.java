/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetCommissionRepository - generated from the policy administration domain model; maintained by hand since 2023-08-08.
 */
package com.ellowick.claims.fleet;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses fleet commission when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2018-03-01
 */
@Repository
public class FleetCommissionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetCommission> MAPPER = (rs, row) -> {
        FleetCommission entity = new FleetCommission();
        entity.setCommissionNo(rs.getString("COMMISSION_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public FleetCommissionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetCommission> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetCommission> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetCommission> findByFleetRef(String fleetRef) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCommission> findByInsuredName(String insuredName) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetCommission> findByInsuredName2(String insuredName) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetCommission> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetCommission> findByCreatedBy(String createdBy) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetCommission> findByInsuredName3(String insuredName) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetCommission> findByFleetRef2(String fleetRef) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCommission> findByBrokerRef(String brokerRef) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetCommission> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetCommission> findByCargoClass(String cargoClass) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetCommission> findByInsuredName4(String insuredName) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetCommission> findByCommissionNo(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<FleetCommission> findByInsuredName5(String insuredName) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetCommission> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetCommission> findByCreatedBy2(String createdBy) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetCommission> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetCommission> findByFleetRef3(String fleetRef) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCommission> findByFleetRef4(String fleetRef) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCommission> findByInsuredName6(String insuredName) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetCommission> findByQuantity(int quantity) {
        String sql = "SELECT COMMISSION_NO, FLEET_REF, INSURED_NAME, GROSS_AMOUNT, CREATED_BY FROM ELW.FLEET_COMMISSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
