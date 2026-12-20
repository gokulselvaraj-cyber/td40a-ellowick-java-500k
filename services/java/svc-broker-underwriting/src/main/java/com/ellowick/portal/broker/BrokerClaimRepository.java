/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerClaimRepository - generated from the policy administration domain model; maintained by hand since 2016-08-16.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives broker claim before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2020-07-13
 */
@Repository
public class BrokerClaimRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerClaim> MAPPER = (rs, row) -> {
        BrokerClaim entity = new BrokerClaim();
        entity.setClaimNo(rs.getString("CLAIM_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public BrokerClaimRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerClaim> findByPerilCode(String perilCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerClaim> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerClaim> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerClaim> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerClaim> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerClaim> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerClaim> findByPriority(int priority) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerClaim> findByStatusCode(String statusCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerClaim> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerClaim> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerClaim> findByStatusCode2(String statusCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerClaim> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerClaim> findByVesselName(String vesselName) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerClaim> findByPriority2(int priority) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerClaim> findByVesselName2(String vesselName) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerClaim> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerClaim> findByPerilCode2(String perilCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerClaim> findByPriority3(int priority) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerClaim> findByPriority4(int priority) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerClaim> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerClaim> findByStatusCode3(String statusCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerClaim> findByStatusCode4(String statusCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerClaim> findByPerilCode3(String perilCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerClaim> findByCreatedBy(String createdBy) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerClaim> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerClaim> findByStatusCode5(String statusCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerClaim> findByQuantity(int quantity) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerClaim> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerClaim> findByVesselName3(String vesselName) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerClaim> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerClaim> findByStatusCode6(String statusCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerClaim> findByPerilCode4(String perilCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerClaim> findByClaimNo(String claimNo) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<BrokerClaim> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerClaim> findByQuantity2(int quantity) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerClaim> findByCreatedBy3(String createdBy) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerClaim> findByStatusCode7(String statusCode) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerClaim> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, BROKER_REF, STATUS_CODE, SUM_INSURED, GROSS_AMOUNT FROM ELW.BROKER_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

}
