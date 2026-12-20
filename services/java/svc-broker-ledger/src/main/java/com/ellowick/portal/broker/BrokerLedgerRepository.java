/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerLedgerRepository - generated from the policy administration domain model; maintained by hand since 2012-04-09.
 */
package com.ellowick.portal.broker;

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
 * Component that extracts broker ledger for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2010-06-26
 */
@Repository
public class BrokerLedgerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerLedger> MAPPER = (rs, row) -> {
        BrokerLedger entity = new BrokerLedger();
        entity.setLedgerNo(rs.getString("LEDGER_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public BrokerLedgerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerLedger> findByBrokerRef(String brokerRef) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerLedger> findByQuantity(int quantity) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerLedger> findByVesselName(String vesselName) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerLedger> findByLedgerNo(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<BrokerLedger> findByVesselName2(String vesselName) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerLedger> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerLedger> findByQuantity2(int quantity) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerLedger> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerLedger> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerLedger> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerLedger> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerLedger> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerLedger> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerLedger> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerLedger> findByTreatyRef(String treatyRef) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerLedger> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerLedger> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerLedger> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerLedger> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerLedger> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerLedger> findByLedgerNo2(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<BrokerLedger> findByPriority(int priority) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerLedger> findByLedgerNo3(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<BrokerLedger> findByQuantity3(int quantity) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerLedger> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerLedger> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerLedger> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerLedger> findByVesselName3(String vesselName) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerLedger> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerLedger> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerLedger> findByPriority2(int priority) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerLedger> findByQuantity4(int quantity) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerLedger> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerLedger> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerLedger> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerLedger> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerLedger> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<BrokerLedger> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerLedger> findByCargoClass(String cargoClass) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerLedger> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerLedger> findByPriority3(int priority) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerLedger> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerLedger> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerLedger> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerLedger> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerLedger> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerLedger> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT LEDGER_NO, BROKER_REF, NET_AMOUNT, QUANTITY, EXPIRY_DATE FROM ELW.BROKER_LEDGER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

}
