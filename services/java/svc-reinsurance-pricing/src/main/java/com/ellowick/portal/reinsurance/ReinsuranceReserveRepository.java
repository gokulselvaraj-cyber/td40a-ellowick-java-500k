/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceReserveRepository - generated from the policy administration domain model; maintained by hand since 2019-01-28.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags reinsurance reserve for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2019-10-17
 */
@Repository
public class ReinsuranceReserveRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceReserve> MAPPER = (rs, row) -> {
        ReinsuranceReserve entity = new ReinsuranceReserve();
        entity.setReserveNo(rs.getString("RESERVE_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public ReinsuranceReserveRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceReserve> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceReserve> findByContactEmail(String contactEmail) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceReserve> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceReserve> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceReserve> findByContactEmail2(String contactEmail) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceReserve> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceReserve> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceReserve> findByContactEmail3(String contactEmail) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceReserve> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceReserve> findByContactEmail4(String contactEmail) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceReserve> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceReserve> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceReserve> findByCreatedBy(String createdBy) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceReserve> findByReserveNo(String reserveNo) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ReinsuranceReserve> findByLineCount(int lineCount) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceReserve> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceReserve> findByContactEmail5(String contactEmail) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceReserve> findByReserveNo2(String reserveNo) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ReinsuranceReserve> findByInsuredName(String insuredName) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceReserve> findByCargoClass(String cargoClass) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceReserve> findByContainerCount(int containerCount) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceReserve> findByContainerCount2(int containerCount) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceReserve> findByInsuredName2(String insuredName) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceReserve> findByLineCount2(int lineCount) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceReserve> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceReserve> findByInsuredName3(String insuredName) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceReserve> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceReserve> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceReserve> findByInsuredName4(String insuredName) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceReserve> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceReserve> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceReserve> findByContainerCount3(int containerCount) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceReserve> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceReserve> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceReserve> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceReserve> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceReserve> findByContainerCount4(int containerCount) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceReserve> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceReserve> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceReserve> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceReserve> findByInsuredName5(String insuredName) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceReserve> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceReserve> findByCargoClass2(String cargoClass) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceReserve> findByCargoClass3(String cargoClass) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceReserve> findByReserveNo3(String reserveNo) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ReinsuranceReserve> findByLineCount3(int lineCount) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceReserve> findByReserveNo4(String reserveNo) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ReinsuranceReserve> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceReserve> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceReserve> findByInsuredName6(String insuredName) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceReserve> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceReserve> findByCargoClass4(String cargoClass) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceReserve> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceReserve> findByReserveNo5(String reserveNo) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ReinsuranceReserve> findByReserveNo6(String reserveNo) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ReinsuranceReserve> findByCargoClass5(String cargoClass) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceReserve> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceReserve> findByCreatedBy2(String createdBy) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceReserve> findByInsuredName7(String insuredName) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceReserve> findByLineCount4(int lineCount) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceReserve> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceReserve> findByCreatedBy3(String createdBy) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceReserve> findByContactEmail6(String contactEmail) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceReserve> findByContactEmail7(String contactEmail) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceReserve> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT RESERVE_NO, REINSURANCE_REF, GROSS_WEIGHT_KG, CARGO_CLASS, SURVEYOR_REF FROM ELW.REINSURANCE_RESERVE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

}
