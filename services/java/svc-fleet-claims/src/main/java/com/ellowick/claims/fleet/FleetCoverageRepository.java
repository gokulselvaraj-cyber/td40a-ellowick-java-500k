/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetCoverageRepository - generated from the policy administration domain model; maintained by hand since 2008-08-21.
 */
package com.ellowick.claims.fleet;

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
 * Component that posts fleet coverage for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2022-05-12
 */
@Repository
public class FleetCoverageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetCoverage> MAPPER = (rs, row) -> {
        FleetCoverage entity = new FleetCoverage();
        entity.setCoverageNo(rs.getString("COVERAGE_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public FleetCoverageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetCoverage> findByContactEmail(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetCoverage> findByFleetRef(String fleetRef) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCoverage> findByPriority(int priority) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetCoverage> findByRemarks(String remarks) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetCoverage> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetCoverage> findByFleetRef2(String fleetRef) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCoverage> findByContactEmail2(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetCoverage> findByInsuredName(String insuredName) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetCoverage> findByContactEmail3(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetCoverage> findByPriority2(int priority) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetCoverage> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetCoverage> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetCoverage> findByInsuredName2(String insuredName) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetCoverage> findByFleetRef3(String fleetRef) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCoverage> findByRemarks2(String remarks) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetCoverage> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetCoverage> findByPriority3(int priority) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetCoverage> findByContactEmail4(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetCoverage> findByRemarks3(String remarks) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetCoverage> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetCoverage> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetCoverage> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetCoverage> findByContactEmail5(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetCoverage> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetCoverage> findByFleetRef4(String fleetRef) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCoverage> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetCoverage> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetCoverage> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT COVERAGE_NO, FLEET_REF, LIEN_FLAG, SETTLEMENT_DATE, PORT_OF_LOADING FROM ELW.FLEET_COVERAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
