/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineAllocationRepository - generated from the policy administration domain model; maintained by hand since 2004-03-11.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates marine allocation ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2023-01-14
 */
@Repository
public class MarineAllocationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineAllocation> MAPPER = (rs, row) -> {
        MarineAllocation entity = new MarineAllocation();
        entity.setAllocationNo(rs.getString("ALLOCATION_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public MarineAllocationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineAllocation> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineAllocation> findByPriority(int priority) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAllocation> findByVesselName(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAllocation> findByVesselName2(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAllocation> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineAllocation> findByContactEmail(String contactEmail) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineAllocation> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAllocation> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAllocation> findByPriority2(int priority) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAllocation> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineAllocation> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineAllocation> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineAllocation> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineAllocation> findByQuantity(int quantity) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineAllocation> findByStatusCode(String statusCode) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineAllocation> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineAllocation> findByPriority3(int priority) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAllocation> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineAllocation> findByAllocationNo(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<MarineAllocation> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAllocation> findByVesselName3(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAllocation> findByPriority4(int priority) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAllocation> findByVesselName4(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAllocation> findByPriority5(int priority) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAllocation> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineAllocation> findByStatusCode2(String statusCode) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineAllocation> findByVesselName5(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAllocation> findByStatusCode3(String statusCode) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineAllocation> findByContactEmail2(String contactEmail) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineAllocation> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineAllocation> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAllocation> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineAllocation> findByVesselName6(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAllocation> findByVesselName7(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAllocation> findByAllocationNo2(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<MarineAllocation> findByPriority6(int priority) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAllocation> findByQuantity2(int quantity) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineAllocation> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineAllocation> findByPriority7(int priority) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAllocation> findByPriority8(int priority) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAllocation> findByStatusCode4(String statusCode) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineAllocation> findByContactEmail3(String contactEmail) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineAllocation> findByStatusCode5(String statusCode) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineAllocation> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAllocation> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineAllocation> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAllocation> findByContactEmail4(String contactEmail) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineAllocation> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineAllocation> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAllocation> findByAllocationNo3(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<MarineAllocation> findByVesselName8(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAllocation> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineAllocation> findByAllocationNo4(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<MarineAllocation> findBySettlementDate8(LocalDate settlementDate) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAllocation> findByQuantity3(int quantity) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineAllocation> findByMarineRef(String marineRef) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAllocation> findByContactEmail5(String contactEmail) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineAllocation> findBySettlementDate9(LocalDate settlementDate) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAllocation> findByQuantity4(int quantity) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineAllocation> findByStatusCode6(String statusCode) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineAllocation> findByCancelledFlag8(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineAllocation> findByVesselName9(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAllocation> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineAllocation> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineAllocation> findByMarineRef2(String marineRef) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAllocation> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT ALLOCATION_NO, MARINE_REF, STATUS_CODE, GROSS_AMOUNT, CANCELLED_FLAG FROM ELW.MARINE_ALLOCATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

}
