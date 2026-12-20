/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitClaimRepository - generated from the policy administration domain model; maintained by hand since 2016-10-10.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles transit claim when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2017-07-08
 */
@Repository
public class TransitClaimRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitClaim> MAPPER = (rs, row) -> {
        TransitClaim entity = new TransitClaim();
        entity.setClaimNo(rs.getString("CLAIM_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        return entity;
    };

    public TransitClaimRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitClaim> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitClaim> findByClaimNo(String claimNo) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<TransitClaim> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitClaim> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitClaim> findByPerilCode(String perilCode) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitClaim> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitClaim> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitClaim> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitClaim> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitClaim> findByPerilCode2(String perilCode) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitClaim> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitClaim> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitClaim> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitClaim> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitClaim> findByPerilCode3(String perilCode) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitClaim> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitClaim> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitClaim> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitClaim> findByPerilCode4(String perilCode) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitClaim> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitClaim> findByClaimNo2(String claimNo) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<TransitClaim> findByTransitRef(String transitRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitClaim> findByPerilCode5(String perilCode) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitClaim> findByTransitRef2(String transitRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitClaim> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitClaim> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitClaim> findByClaimNo3(String claimNo) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<TransitClaim> findByTransitRef3(String transitRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitClaim> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitClaim> findByBrokerRef8(String brokerRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitClaim> findByPerilCode6(String perilCode) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitClaim> findByPerilCode7(String perilCode) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitClaim> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitClaim> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitClaim> findByClaimNo4(String claimNo) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<TransitClaim> findByBrokerRef9(String brokerRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitClaim> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitClaim> findByBrokerRef10(String brokerRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitClaim> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitClaim> findByClaimNo5(String claimNo) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<TransitClaim> findByTransitRef4(String transitRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitClaim> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitClaim> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitClaim> findByClaimNo6(String claimNo) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<TransitClaim> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitClaim> findByTransitRef5(String transitRef) {
        String sql = "SELECT CLAIM_NO, TRANSIT_REF, GROSS_WEIGHT_KG, NET_AMOUNT, BROKER_REF FROM ELW.TRANSIT_CLAIM WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

}
