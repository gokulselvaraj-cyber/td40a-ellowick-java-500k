/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceSettlementRepository - generated from the policy administration domain model; maintained by hand since 1996-03-08.
 */
package com.ellowick.claims.reinsurance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates reinsurance settlement once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2003-06-18
 */
@Repository
public class ReinsuranceSettlementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceSettlement> MAPPER = (rs, row) -> {
        ReinsuranceSettlement entity = new ReinsuranceSettlement();
        entity.setSettlementNo(rs.getString("SETTLEMENT_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public ReinsuranceSettlementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceSettlement> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceSettlement> findBySettlementNo(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<ReinsuranceSettlement> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceSettlement> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSettlement> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSettlement> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSettlement> findBySettlementNo2(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<ReinsuranceSettlement> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceSettlement> findByQuantity(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceSettlement> findByContactEmail(String contactEmail) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceSettlement> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceSettlement> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceSettlement> findByQuantity2(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceSettlement> findBySettlementNo3(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<ReinsuranceSettlement> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceSettlement> findByQuantity3(int quantity) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceSettlement> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceSettlement> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceSettlement> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceSettlement> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSettlement> findByContactEmail2(String contactEmail) {
        String sql = "SELECT SETTLEMENT_NO, REINSURANCE_REF, CONTACT_EMAIL, BROKER_REF, TAX_AMOUNT FROM ELW.REINSURANCE_SETTLEMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
