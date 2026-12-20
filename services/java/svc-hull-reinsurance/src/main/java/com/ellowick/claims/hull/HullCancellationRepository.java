/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullCancellationRepository - generated from the policy administration domain model; maintained by hand since 1994-02-15.
 */
package com.ellowick.claims.hull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles hull cancellation so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2008-01-01
 */
@Repository
public class HullCancellationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullCancellation> MAPPER = (rs, row) -> {
        HullCancellation entity = new HullCancellation();
        entity.setCancellationNo(rs.getString("CANCELLATION_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public HullCancellationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullCancellation> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullCancellation> findByPriority(int priority) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullCancellation> findByPriority2(int priority) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullCancellation> findByPriority3(int priority) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullCancellation> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullCancellation> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullCancellation> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullCancellation> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullCancellation> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullCancellation> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullCancellation> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullCancellation> findByPriority4(int priority) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullCancellation> findByHullRef(String hullRef) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCancellation> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullCancellation> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullCancellation> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullCancellation> findByContactEmail(String contactEmail) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullCancellation> findByCancellationNo(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<HullCancellation> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullCancellation> findByPriority5(int priority) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullCancellation> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullCancellation> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullCancellation> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullCancellation> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullCancellation> findByCancellationNo2(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<HullCancellation> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullCancellation> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullCancellation> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullCancellation> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullCancellation> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullCancellation> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullCancellation> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CANCELLATION_NO, HULL_REF, CONTACT_EMAIL, SETTLEMENT_DATE, PORT_OF_DISCHARGE FROM ELW.HULL_CANCELLATION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

}
