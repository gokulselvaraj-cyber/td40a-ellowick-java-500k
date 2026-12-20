/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineRecoveryRepository - generated from the policy administration domain model; maintained by hand since 2020-01-17.
 */
package com.ellowick.portal.marine;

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
 * Component that approves marine recovery before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2014-06-08
 */
@Repository
public class MarineRecoveryRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineRecovery> MAPPER = (rs, row) -> {
        MarineRecovery entity = new MarineRecovery();
        entity.setRecoveryNo(rs.getString("RECOVERY_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public MarineRecoveryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineRecovery> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT RECOVERY_NO, MARINE_REF, REMARKS, BROKER_REF, NET_AMOUNT FROM ELW.MARINE_RECOVERY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineRecovery> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, MARINE_REF, REMARKS, BROKER_REF, NET_AMOUNT FROM ELW.MARINE_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineRecovery> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT RECOVERY_NO, MARINE_REF, REMARKS, BROKER_REF, NET_AMOUNT FROM ELW.MARINE_RECOVERY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineRecovery> findByContainerCount(int containerCount) {
        String sql = "SELECT RECOVERY_NO, MARINE_REF, REMARKS, BROKER_REF, NET_AMOUNT FROM ELW.MARINE_RECOVERY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineRecovery> findByVoyageRef(String voyageRef) {
        String sql = "SELECT RECOVERY_NO, MARINE_REF, REMARKS, BROKER_REF, NET_AMOUNT FROM ELW.MARINE_RECOVERY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineRecovery> findByRemarks(String remarks) {
        String sql = "SELECT RECOVERY_NO, MARINE_REF, REMARKS, BROKER_REF, NET_AMOUNT FROM ELW.MARINE_RECOVERY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineRecovery> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT RECOVERY_NO, MARINE_REF, REMARKS, BROKER_REF, NET_AMOUNT FROM ELW.MARINE_RECOVERY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineRecovery> findByRecoveryNo(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, MARINE_REF, REMARKS, BROKER_REF, NET_AMOUNT FROM ELW.MARINE_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<MarineRecovery> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT RECOVERY_NO, MARINE_REF, REMARKS, BROKER_REF, NET_AMOUNT FROM ELW.MARINE_RECOVERY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineRecovery> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT RECOVERY_NO, MARINE_REF, REMARKS, BROKER_REF, NET_AMOUNT FROM ELW.MARINE_RECOVERY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineRecovery> findByCreatedBy(String createdBy) {
        String sql = "SELECT RECOVERY_NO, MARINE_REF, REMARKS, BROKER_REF, NET_AMOUNT FROM ELW.MARINE_RECOVERY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineRecovery> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, MARINE_REF, REMARKS, BROKER_REF, NET_AMOUNT FROM ELW.MARINE_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

}
