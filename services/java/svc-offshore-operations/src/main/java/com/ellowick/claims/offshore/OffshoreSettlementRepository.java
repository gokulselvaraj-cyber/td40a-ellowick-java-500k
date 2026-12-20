/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreSettlementRepository - generated from the policy administration domain model; maintained by hand since 1995-08-27.
 */
package com.ellowick.claims.offshore;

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
 * Component that reverses offshore settlement for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 1998-09-09
 */
@Repository
public class OffshoreSettlementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreSettlement> MAPPER = (rs, row) -> {
        OffshoreSettlement entity = new OffshoreSettlement();
        entity.setSettlementNo(rs.getString("SETTLEMENT_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public OffshoreSettlementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreSettlement> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreSettlement> findByPriority(int priority) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreSettlement> findByCreatedBy(String createdBy) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreSettlement> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreSettlement> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreSettlement> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreSettlement> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreSettlement> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreSettlement> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreSettlement> findBySettlementNo(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<OffshoreSettlement> findBySettlementNo2(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<OffshoreSettlement> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreSettlement> findByContainerCount(int containerCount) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreSettlement> findByCountryCode(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreSettlement> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreSettlement> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreSettlement> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreSettlement> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreSettlement> findByPriority2(int priority) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreSettlement> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreSettlement> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreSettlement> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreSettlement> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreSettlement> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreSettlement> findByContainerCount2(int containerCount) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreSettlement> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreSettlement> findBySettlementNo3(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<OffshoreSettlement> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreSettlement> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreSettlement> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreSettlement> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreSettlement> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreSettlement> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreSettlement> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreSettlement> findByCountryCode2(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreSettlement> findByCreatedBy2(String createdBy) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreSettlement> findByCountryCode3(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreSettlement> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

}
