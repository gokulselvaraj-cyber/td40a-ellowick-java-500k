/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitPaymentRepository - generated from the policy administration domain model; maintained by hand since 2005-12-12.
 */
package com.ellowick.portal.transit;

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
 * Component that recalculates transit payment for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2001-12-25
 */
@Repository
public class TransitPaymentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitPayment> MAPPER = (rs, row) -> {
        TransitPayment entity = new TransitPayment();
        entity.setPaymentNo(rs.getString("PAYMENT_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public TransitPaymentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitPayment> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitPayment> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitPayment> findByTransitRef(String transitRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPayment> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitPayment> findByTransitRef2(String transitRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPayment> findByQuantity(int quantity) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitPayment> findByInsuredName(String insuredName) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitPayment> findByInsuredName2(String insuredName) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitPayment> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitPayment> findByPaymentNo(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<TransitPayment> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitPayment> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitPayment> findByPaymentNo2(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<TransitPayment> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitPayment> findByQuantity2(int quantity) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitPayment> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitPayment> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitPayment> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitPayment> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitPayment> findByCreatedBy(String createdBy) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitPayment> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitPayment> findByTransitRef3(String transitRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPayment> findByTransitRef4(String transitRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPayment> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitPayment> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitPayment> findByVoyageRef(String voyageRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitPayment> findByCreatedBy2(String createdBy) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitPayment> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitPayment> findByBrokerRef(String brokerRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitPayment> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitPayment> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitPayment> findByQuantity3(int quantity) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitPayment> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitPayment> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitPayment> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitPayment> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitPayment> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitPayment> findByInsuredName3(String insuredName) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitPayment> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitPayment> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitPayment> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitPayment> findByQuantity4(int quantity) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitPayment> findByCreatedBy3(String createdBy) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitPayment> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitPayment> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitPayment> findByQuantity5(int quantity) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitPayment> findByTransitRef5(String transitRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPayment> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitPayment> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitPayment> findBySettlementDate8(LocalDate settlementDate) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitPayment> findByQuantity6(int quantity) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitPayment> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitPayment> findByCreatedBy4(String createdBy) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitPayment> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitPayment> findByCreatedBy5(String createdBy) {
        String sql = "SELECT PAYMENT_NO, TRANSIT_REF, BROKER_REF, RESERVE_AMOUNT, PORT_OF_DISCHARGE FROM ELW.TRANSIT_PAYMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
