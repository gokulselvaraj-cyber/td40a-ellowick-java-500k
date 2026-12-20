/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitLedgerRepository - generated from the policy administration domain model; maintained by hand since 2020-04-16.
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
 * Component that recalculates transit ledger for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 1996-04-27
 */
@Repository
public class TransitLedgerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitLedger> MAPPER = (rs, row) -> {
        TransitLedger entity = new TransitLedger();
        entity.setLedgerNo(rs.getString("LEDGER_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public TransitLedgerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitLedger> findByContainerCount(int containerCount) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitLedger> findByContainerCount2(int containerCount) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitLedger> findByCreatedBy(String createdBy) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitLedger> findByPriority(int priority) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitLedger> findByContainerCount3(int containerCount) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitLedger> findByTransitRef(String transitRef) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitLedger> findByCreatedBy2(String createdBy) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitLedger> findByLedgerNo(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<TransitLedger> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitLedger> findByPriority2(int priority) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitLedger> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitLedger> findByBrokerRef(String brokerRef) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitLedger> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitLedger> findByRemarks(String remarks) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<TransitLedger> findByCreatedBy3(String createdBy) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitLedger> findByLedgerNo2(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<TransitLedger> findByPriority3(int priority) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitLedger> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitLedger> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitLedger> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitLedger> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitLedger> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitLedger> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitLedger> findByPriority4(int priority) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitLedger> findByLedgerNo3(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<TransitLedger> findByPriority5(int priority) {
        String sql = "SELECT LEDGER_NO, TRANSIT_REF, BROKER_REF, REMARKS, PORT_OF_DISCHARGE FROM ELW.TRANSIT_LEDGER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
