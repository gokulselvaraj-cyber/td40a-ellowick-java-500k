/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceShipmentRepository - generated from the policy administration domain model; maintained by hand since 2004-09-06.
 */
package com.ellowick.portal.reinsurance;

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
 * Component that extracts reinsurance shipment for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2023-10-04
 */
@Repository
public class ReinsuranceShipmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceShipment> MAPPER = (rs, row) -> {
        ReinsuranceShipment entity = new ReinsuranceShipment();
        entity.setShipmentNo(rs.getString("SHIPMENT_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public ReinsuranceShipmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceShipment> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceShipment> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceShipment> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceShipment> findByPriority(int priority) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceShipment> findByPriority2(int priority) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceShipment> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceShipment> findByShipmentNo(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ReinsuranceShipment> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceShipment> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceShipment> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceShipment> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceShipment> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceShipment> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceShipment> findByContactEmail(String contactEmail) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceShipment> findByPerilCode(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceShipment> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceShipment> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceShipment> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceShipment> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceShipment> findByPerilCode2(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceShipment> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceShipment> findByPriority3(int priority) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceShipment> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceShipment> findByShipmentNo2(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ReinsuranceShipment> findByPerilCode3(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceShipment> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceShipment> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceShipment> findByShipmentNo3(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ReinsuranceShipment> findByPriority4(int priority) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceShipment> findByReinsuranceRef5(String reinsuranceRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceShipment> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceShipment> findByPerilCode4(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceShipment> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceShipment> findByReinsuranceRef6(String reinsuranceRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceShipment> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceShipment> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceShipment> findByContactEmail2(String contactEmail) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceShipment> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceShipment> findByCreatedTs8(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceShipment> findByContactEmail3(String contactEmail) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceShipment> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceShipment> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceShipment> findBySurveyorRef7(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceShipment> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceShipment> findByPerilCode5(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceShipment> findByContactEmail4(String contactEmail) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceShipment> findByPriority5(int priority) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceShipment> findByPriority6(int priority) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceShipment> findByPriority7(int priority) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceShipment> findByContactEmail5(String contactEmail) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceShipment> findByShipmentNo4(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ReinsuranceShipment> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceShipment> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceShipment> findByCreatedTs9(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceShipment> findByShipmentNo5(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ReinsuranceShipment> findByReinsuranceRef7(String reinsuranceRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceShipment> findByPerilCode6(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceShipment> findByEffectiveDate8(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceShipment> findByReinsuranceRef8(String reinsuranceRef) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceShipment> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT SHIPMENT_NO, REINSURANCE_REF, CREATED_TS, NET_AMOUNT, EFFECTIVE_DATE FROM ELW.REINSURANCE_SHIPMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
