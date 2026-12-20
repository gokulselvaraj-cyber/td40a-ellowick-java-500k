/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceDeductibleRepository - generated from the policy administration domain model; maintained by hand since 2015-04-12.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates reinsurance deductible for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2007-08-21
 */
@Repository
public class ReinsuranceDeductibleRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceDeductible> MAPPER = (rs, row) -> {
        ReinsuranceDeductible entity = new ReinsuranceDeductible();
        entity.setDeductibleNo(rs.getString("DEDUCTIBLE_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        return entity;
    };

    public ReinsuranceDeductibleRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceDeductible> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceDeductible> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceDeductible> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceDeductible> findByVesselName(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDeductible> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceDeductible> findByDeductibleNo(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<ReinsuranceDeductible> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceDeductible> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceDeductible> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceDeductible> findByDeductibleNo2(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<ReinsuranceDeductible> findByVesselName2(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDeductible> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceDeductible> findByQuantity(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceDeductible> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceDeductible> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceDeductible> findByVesselName3(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDeductible> findByQuantity2(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceDeductible> findByCountryCode(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceDeductible> findByVesselName4(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDeductible> findByPerilCode(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceDeductible> findByCountryCode2(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceDeductible> findByPerilCode2(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceDeductible> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceDeductible> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceDeductible> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceDeductible> findByPerilCode3(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceDeductible> findByCountryCode3(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceDeductible> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceDeductible> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceDeductible> findByContainerCount(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceDeductible> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceDeductible> findByVesselName5(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDeductible> findByVesselName6(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDeductible> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceDeductible> findByCountryCode4(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceDeductible> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceDeductible> findByVesselName7(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDeductible> findByVesselName8(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDeductible> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceDeductible> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceDeductible> findByVesselName9(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDeductible> findByPerilCode4(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceDeductible> findByVesselName10(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDeductible> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceDeductible> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceDeductible> findByQuantity3(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceDeductible> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceDeductible> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceDeductible> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceDeductible> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceDeductible> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceDeductible> findByApprovedFlag8(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, REINSURANCE_REF, PERIL_CODE, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

}
