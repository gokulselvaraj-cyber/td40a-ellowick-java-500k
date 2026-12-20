/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerAuditRepository - generated from the policy administration domain model; maintained by hand since 2012-05-22.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves broker audit so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2021-07-12
 */
@Repository
public class BrokerAuditRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerAudit> MAPPER = (rs, row) -> {
        BrokerAudit entity = new BrokerAudit();
        entity.setAuditNo(rs.getString("AUDIT_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public BrokerAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerAudit> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerAudit> findByVesselName(String vesselName) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerAudit> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerAudit> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerAudit> findByCountryCode(String countryCode) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerAudit> findByCountryCode2(String countryCode) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerAudit> findByContainerCount(int containerCount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAudit> findByContainerCount2(int containerCount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAudit> findByPriority(int priority) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerAudit> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerAudit> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerAudit> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerAudit> findByContainerCount3(int containerCount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAudit> findByBrokerRef(String brokerRef) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerAudit> findByVesselName2(String vesselName) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerAudit> findByVesselName3(String vesselName) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerAudit> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerAudit> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerAudit> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerAudit> findByAuditNo(String auditNo) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<BrokerAudit> findByContainerCount4(int containerCount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAudit> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerAudit> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerAudit> findByVesselName4(String vesselName) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerAudit> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerAudit> findByContainerCount5(int containerCount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAudit> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerAudit> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerAudit> findByVesselName5(String vesselName) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerAudit> findByAuditNo2(String auditNo) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<BrokerAudit> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerAudit> findByContainerCount6(int containerCount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAudit> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerAudit> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerAudit> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerAudit> findByVesselName6(String vesselName) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerAudit> findByAuditNo3(String auditNo) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<BrokerAudit> findBySurveyorRef7(String surveyorRef) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerAudit> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerAudit> findByPriority2(int priority) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerAudit> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerAudit> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerAudit> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerAudit> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerAudit> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerAudit> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerAudit> findByContainerCount7(int containerCount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAudit> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerAudit> findByContainerCount8(int containerCount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAudit> findByAuditNo4(String auditNo) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<BrokerAudit> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerAudit> findByPriority3(int priority) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerAudit> findByApprovedFlag8(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerAudit> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerAudit> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerAudit> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerAudit> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerAudit> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerAudit> findByPerilCode(String perilCode) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerAudit> findByContainerCount9(int containerCount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAudit> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerAudit> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerAudit> findByVesselName7(String vesselName) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerAudit> findByCountryCode3(String countryCode) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerAudit> findByVesselName8(String vesselName) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerAudit> findByCountryCode4(String countryCode) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerAudit> findByVesselName9(String vesselName) {
        String sql = "SELECT AUDIT_NO, BROKER_REF, COUNTRY_CODE, CURRENCY_CODE, VESSEL_NAME FROM ELW.BROKER_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

}
