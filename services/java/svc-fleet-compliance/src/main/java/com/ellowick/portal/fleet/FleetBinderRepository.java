/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetBinderRepository - generated from the policy administration domain model; maintained by hand since 2025-01-07.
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
 * Component that approves fleet binder when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 1994-04-27
 */
@Repository
public class FleetBinderRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetBinder> MAPPER = (rs, row) -> {
        FleetBinder entity = new FleetBinder();
        entity.setBinderNo(rs.getString("BINDER_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public FleetBinderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetBinder> findByBinderNo(String binderNo) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<FleetBinder> findByLineCount(int lineCount) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetBinder> findByFleetRef(String fleetRef) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetBinder> findByBrokerRef(String brokerRef) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetBinder> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetBinder> findByLineCount2(int lineCount) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetBinder> findByFleetRef2(String fleetRef) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetBinder> findByFleetRef3(String fleetRef) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetBinder> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetBinder> findByQuantity(int quantity) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetBinder> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetBinder> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetBinder> findByLineCount3(int lineCount) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetBinder> findByVoyageRef(String voyageRef) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetBinder> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetBinder> findByLineCount4(int lineCount) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetBinder> findByFleetRef4(String fleetRef) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetBinder> findByQuantity2(int quantity) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetBinder> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetBinder> findByBinderNo2(String binderNo) {
        String sql = "SELECT BINDER_NO, FLEET_REF, QUANTITY, SETTLEMENT_DATE, SUM_INSURED FROM ELW.FLEET_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

}
