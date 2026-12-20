/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetExclusionRepository - generated from the policy administration domain model; maintained by hand since 2017-10-04.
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
 * Component that allocates fleet exclusion for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2009-03-16
 */
@Repository
public class FleetExclusionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetExclusion> MAPPER = (rs, row) -> {
        FleetExclusion entity = new FleetExclusion();
        entity.setExclusionNo(rs.getString("EXCLUSION_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public FleetExclusionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetExclusion> findByCreatedBy(String createdBy) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetExclusion> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetExclusion> findByContainerCount(int containerCount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetExclusion> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetExclusion> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExclusion> findByFleetRef(String fleetRef) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetExclusion> findByExclusionNo(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<FleetExclusion> findByVesselName(String vesselName) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetExclusion> findByFleetRef2(String fleetRef) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetExclusion> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExclusion> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetExclusion> findByExclusionNo2(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<FleetExclusion> findByContainerCount2(int containerCount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetExclusion> findByFleetRef3(String fleetRef) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetExclusion> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetExclusion> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExclusion> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExclusion> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExclusion> findByFleetRef4(String fleetRef) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetExclusion> findByContainerCount3(int containerCount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetExclusion> findByStatusCode(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetExclusion> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExclusion> findByContainerCount4(int containerCount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetExclusion> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetExclusion> findByStatusCode2(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetExclusion> findByStatusCode3(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetExclusion> findByExclusionNo3(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<FleetExclusion> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExclusion> findByStatusCode4(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetExclusion> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExclusion> findByCreatedBy2(String createdBy) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetExclusion> findByExclusionNo4(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<FleetExclusion> findByContainerCount5(int containerCount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetExclusion> findByCreatedBy3(String createdBy) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetExclusion> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetExclusion> findByFleetRef5(String fleetRef) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetExclusion> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExclusion> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExclusion> findByContainerCount6(int containerCount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetExclusion> findByExclusionNo5(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<FleetExclusion> findByVesselName2(String vesselName) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetExclusion> findByLineCount(int lineCount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetExclusion> findByStatusCode5(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetExclusion> findByFleetRef6(String fleetRef) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetExclusion> findByLineCount2(int lineCount) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetExclusion> findByStatusCode6(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetExclusion> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExclusion> findByStatusCode7(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetExclusion> findByVesselName3(String vesselName) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetExclusion> findByStatusCode8(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetExclusion> findByVesselName4(String vesselName) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetExclusion> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExclusion> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExclusion> findByFleetRef7(String fleetRef) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetExclusion> findByExpiryDate8(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExclusion> findByExpiryDate9(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExclusion> findByStatusCode9(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, FLEET_REF, CANCELLED_FLAG, STATUS_CODE, LIEN_FLAG FROM ELW.FLEET_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

}
