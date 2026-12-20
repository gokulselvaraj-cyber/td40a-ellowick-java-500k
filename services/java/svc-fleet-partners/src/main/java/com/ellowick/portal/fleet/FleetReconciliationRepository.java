/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetReconciliationRepository - generated from the policy administration domain model; maintained by hand since 2009-03-18.
 */
package com.ellowick.portal.fleet;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on fleet reconciliation for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2001-03-03
 */
@Repository
public class FleetReconciliationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetReconciliation> MAPPER = (rs, row) -> {
        FleetReconciliation entity = new FleetReconciliation();
        entity.setReconciliationNo(rs.getString("RECONCILIATION_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public FleetReconciliationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetReconciliation> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetReconciliation> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetReconciliation> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetReconciliation> findByFleetRef(String fleetRef) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetReconciliation> findByFleetRef2(String fleetRef) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetReconciliation> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetReconciliation> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetReconciliation> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetReconciliation> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetReconciliation> findByInsuredName(String insuredName) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetReconciliation> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetReconciliation> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetReconciliation> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetReconciliation> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT RECONCILIATION_NO, FLEET_REF, EFFECTIVE_DATE, INSURED_NAME, EXPIRY_DATE FROM ELW.FLEET_RECONCILIATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

}
