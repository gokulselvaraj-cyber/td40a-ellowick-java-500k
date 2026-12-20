/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitSlipRepository - generated from the policy administration domain model; maintained by hand since 2016-06-06.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches transit slip ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2012-11-07
 */
@Repository
public class TransitSlipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitSlip> MAPPER = (rs, row) -> {
        TransitSlip entity = new TransitSlip();
        entity.setSlipNo(rs.getString("SLIP_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public TransitSlipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitSlip> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitSlip> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitSlip> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitSlip> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitSlip> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitSlip> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitSlip> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitSlip> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitSlip> findByRemarks(String remarks) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<TransitSlip> findByTransitRef(String transitRef) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitSlip> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitSlip> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitSlip> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitSlip> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitSlip> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitSlip> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitSlip> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitSlip> findByRemarks2(String remarks) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<TransitSlip> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitSlip> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitSlip> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitSlip> findByTransitRef2(String transitRef) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitSlip> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitSlip> findBySlipNo(String slipNo) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<TransitSlip> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitSlip> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitSlip> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitSlip> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitSlip> findByTransitRef3(String transitRef) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitSlip> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, TRANSIT_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, EXPIRY_DATE FROM ELW.TRANSIT_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

}
