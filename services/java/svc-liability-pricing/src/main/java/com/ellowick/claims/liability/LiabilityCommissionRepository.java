/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityCommissionRepository - generated from the policy administration domain model; maintained by hand since 2020-12-18.
 */
package com.ellowick.claims.liability;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates liability commission ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2006-06-23
 */
@Repository
public class LiabilityCommissionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityCommission> MAPPER = (rs, row) -> {
        LiabilityCommission entity = new LiabilityCommission();
        entity.setCommissionNo(rs.getString("COMMISSION_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public LiabilityCommissionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityCommission> findByInsuredName(String insuredName) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCommission> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityCommission> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityCommission> findByVesselName(String vesselName) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityCommission> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityCommission> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCommission> findByStatusCode(String statusCode) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityCommission> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCommission> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCommission> findByInsuredName2(String insuredName) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCommission> findByVesselName2(String vesselName) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityCommission> findByCreatedBy(String createdBy) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCommission> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityCommission> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityCommission> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityCommission> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityCommission> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityCommission> findByPriority(int priority) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCommission> findByCreatedBy2(String createdBy) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCommission> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityCommission> findByCommissionNo(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<LiabilityCommission> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCommission> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityCommission> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityCommission> findByStatusCode2(String statusCode) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityCommission> findByCreatedBy3(String createdBy) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCommission> findByVesselName3(String vesselName) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityCommission> findByCommissionNo2(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<LiabilityCommission> findByContactEmail(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCommission> findByCreatedBy4(String createdBy) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCommission> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityCommission> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCommission> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityCommission> findByVesselName4(String vesselName) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityCommission> findByVesselName5(String vesselName) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityCommission> findByContactEmail2(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCommission> findByCommissionNo3(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<LiabilityCommission> findByPriority2(int priority) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCommission> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityCommission> findByContactEmail3(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCommission> findByCreatedBy5(String createdBy) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCommission> findByContactEmail4(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCommission> findByCommissionNo4(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<LiabilityCommission> findByInsuredName3(String insuredName) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCommission> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityCommission> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCommission> findByStatusCode3(String statusCode) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityCommission> findByInsuredName4(String insuredName) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCommission> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityCommission> findByContactEmail5(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCommission> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCommission> findByContactEmail6(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCommission> findByVesselName6(String vesselName) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityCommission> findByContactEmail7(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCommission> findByPriority3(int priority) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCommission> findByContactEmail8(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCommission> findByPriority4(int priority) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCommission> findByCommissionNo5(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<LiabilityCommission> findByCreatedBy6(String createdBy) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCommission> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityCommission> findByPriority5(int priority) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCommission> findByVesselName7(String vesselName) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityCommission> findByCreatedBy7(String createdBy) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCommission> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCommission> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCommission> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT COMMISSION_NO, LIABILITY_REF, RESERVE_AMOUNT, CONTACT_EMAIL, SURVEYOR_REF FROM ELW.LIABILITY_COMMISSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

}
