/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerVesselRepository - generated from the policy administration domain model; maintained by hand since 1997-11-16.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates broker vessel once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2006-12-05
 */
@Repository
public class BrokerVesselRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerVessel> MAPPER = (rs, row) -> {
        BrokerVessel entity = new BrokerVessel();
        entity.setVesselNo(rs.getString("VESSEL_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public BrokerVesselRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerVessel> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, BROKER_REF, CURRENCY_CODE, EFFECTIVE_DATE, UPDATED_TS FROM ELW.BROKER_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerVessel> findByVesselNo(String vesselNo) {
        String sql = "SELECT VESSEL_NO, BROKER_REF, CURRENCY_CODE, EFFECTIVE_DATE, UPDATED_TS FROM ELW.BROKER_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<BrokerVessel> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, BROKER_REF, CURRENCY_CODE, EFFECTIVE_DATE, UPDATED_TS FROM ELW.BROKER_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerVessel> findByPriority(int priority) {
        String sql = "SELECT VESSEL_NO, BROKER_REF, CURRENCY_CODE, EFFECTIVE_DATE, UPDATED_TS FROM ELW.BROKER_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerVessel> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, BROKER_REF, CURRENCY_CODE, EFFECTIVE_DATE, UPDATED_TS FROM ELW.BROKER_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerVessel> findByCargoClass(String cargoClass) {
        String sql = "SELECT VESSEL_NO, BROKER_REF, CURRENCY_CODE, EFFECTIVE_DATE, UPDATED_TS FROM ELW.BROKER_VESSEL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerVessel> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT VESSEL_NO, BROKER_REF, CURRENCY_CODE, EFFECTIVE_DATE, UPDATED_TS FROM ELW.BROKER_VESSEL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerVessel> findByCargoClass2(String cargoClass) {
        String sql = "SELECT VESSEL_NO, BROKER_REF, CURRENCY_CODE, EFFECTIVE_DATE, UPDATED_TS FROM ELW.BROKER_VESSEL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerVessel> findByBrokerRef(String brokerRef) {
        String sql = "SELECT VESSEL_NO, BROKER_REF, CURRENCY_CODE, EFFECTIVE_DATE, UPDATED_TS FROM ELW.BROKER_VESSEL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerVessel> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, BROKER_REF, CURRENCY_CODE, EFFECTIVE_DATE, UPDATED_TS FROM ELW.BROKER_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerVessel> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, BROKER_REF, CURRENCY_CODE, EFFECTIVE_DATE, UPDATED_TS FROM ELW.BROKER_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

}
