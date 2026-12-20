/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetPolicyRepository - generated from the policy administration domain model; maintained by hand since 2022-11-01.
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
 * Component that re-rates fleet policy once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2004-09-15
 */
@Repository
public class FleetPolicyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetPolicy> MAPPER = (rs, row) -> {
        FleetPolicy entity = new FleetPolicy();
        entity.setPolicyNo(rs.getString("POLICY_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public FleetPolicyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetPolicy> findByLineCount(int lineCount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetPolicy> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetPolicy> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetPolicy> findByFleetRef(String fleetRef) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetPolicy> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetPolicy> findByLineCount2(int lineCount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetPolicy> findByRemarks(String remarks) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetPolicy> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetPolicy> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetPolicy> findByLineCount3(int lineCount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetPolicy> findByLineCount4(int lineCount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetPolicy> findByVesselName(String vesselName) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetPolicy> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetPolicy> findByVesselName2(String vesselName) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetPolicy> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetPolicy> findByCountryCode(String countryCode) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetPolicy> findByLineCount5(int lineCount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetPolicy> findByLineCount6(int lineCount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetPolicy> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetPolicy> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetPolicy> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetPolicy> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetPolicy> findByRemarks2(String remarks) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetPolicy> findByVesselName3(String vesselName) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetPolicy> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetPolicy> findByRemarks3(String remarks) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetPolicy> findByLineCount7(int lineCount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetPolicy> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetPolicy> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetPolicy> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetPolicy> findByPolicyNo(String policyNo) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<FleetPolicy> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetPolicy> findByPolicyNo2(String policyNo) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<FleetPolicy> findByCountryCode2(String countryCode) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetPolicy> findByFleetRef2(String fleetRef) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetPolicy> findByRemarks4(String remarks) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetPolicy> findByFleetRef3(String fleetRef) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetPolicy> findByVesselName4(String vesselName) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetPolicy> findByRemarks5(String remarks) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetPolicy> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetPolicy> findByFleetRef4(String fleetRef) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetPolicy> findByLineCount8(int lineCount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetPolicy> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetPolicy> findByFleetRef5(String fleetRef) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetPolicy> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetPolicy> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetPolicy> findByCountryCode3(String countryCode) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetPolicy> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetPolicy> findByPolicyNo3(String policyNo) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<FleetPolicy> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetPolicy> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT POLICY_NO, FLEET_REF, REMARKS, APPROVED_FLAG, COUNTRY_CODE FROM ELW.FLEET_POLICY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

}
