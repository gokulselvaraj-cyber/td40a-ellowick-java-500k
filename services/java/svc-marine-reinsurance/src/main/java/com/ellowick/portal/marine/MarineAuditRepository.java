/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineAuditRepository - generated from the policy administration domain model; maintained by hand since 2025-10-04.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates marine audit for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2012-01-26
 */
@Repository
public class MarineAuditRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineAudit> MAPPER = (rs, row) -> {
        MarineAudit entity = new MarineAudit();
        entity.setAuditNo(rs.getString("AUDIT_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public MarineAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineAudit> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineAudit> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineAudit> findByMarineRef(String marineRef) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAudit> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAudit> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineAudit> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAudit> findByMarineRef2(String marineRef) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAudit> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineAudit> findByStatusCode(String statusCode) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineAudit> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineAudit> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineAudit> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineAudit> findByMarineRef3(String marineRef) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAudit> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAudit> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAudit> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineAudit> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineAudit> findByStatusCode2(String statusCode) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineAudit> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAudit> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineAudit> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAudit> findByPriority(int priority) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAudit> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAudit> findByMarineRef4(String marineRef) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAudit> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineAudit> findByBrokerRef(String brokerRef) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineAudit> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineAudit> findByPriority2(int priority) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAudit> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineAudit> findByAuditNo(String auditNo) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<MarineAudit> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineAudit> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAudit> findByAuditNo2(String auditNo) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<MarineAudit> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineAudit> findByPriority3(int priority) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAudit> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineAudit> findByAuditNo3(String auditNo) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<MarineAudit> findByMarineRef5(String marineRef) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAudit> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAudit> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAudit> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAudit> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineAudit> findByVesselName(String vesselName) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAudit> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineAudit> findByVoyageRef(String voyageRef) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineAudit> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAudit> findByAuditNo4(String auditNo) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<MarineAudit> findByPriority4(int priority) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAudit> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineAudit> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAudit> findBySettlementDate8(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAudit> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAudit> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineAudit> findBySettlementDate9(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineAudit> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAudit> findByVesselName2(String vesselName) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<MarineAudit> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineAudit> findByReserveAmount9(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAudit> findByPriority5(int priority) {
        String sql = "SELECT AUDIT_NO, MARINE_REF, VESSEL_NAME, PORT_OF_LOADING, BROKER_REF FROM ELW.MARINE_AUDIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
