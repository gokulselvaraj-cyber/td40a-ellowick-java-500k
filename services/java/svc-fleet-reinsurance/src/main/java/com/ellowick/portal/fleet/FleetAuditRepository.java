/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetAuditRepository - generated from the policy administration domain model; maintained by hand since 2016-11-06.
 */
package com.ellowick.portal.fleet;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads fleet audit for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2014-10-26
 */
@Repository
public class FleetAuditRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetAudit> MAPPER = (rs, row) -> {
        FleetAudit entity = new FleetAudit();
        entity.setAuditNo(rs.getString("AUDIT_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        return entity;
    };

    public FleetAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetAudit> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetAudit> findByBrokerRef(String brokerRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetAudit> findByTreatyRef(String treatyRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetAudit> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetAudit> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetAudit> findByContainerCount(int containerCount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetAudit> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetAudit> findByCargoClass(String cargoClass) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetAudit> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetAudit> findByCargoClass2(String cargoClass) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetAudit> findByAuditNo(String auditNo) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<FleetAudit> findByCargoClass3(String cargoClass) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetAudit> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetAudit> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetAudit> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetAudit> findByContainerCount2(int containerCount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetAudit> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetAudit> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetAudit> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetAudit> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetAudit> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetAudit> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetAudit> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetAudit> findByCountryCode(String countryCode) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetAudit> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetAudit> findByAuditNo2(String auditNo) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<FleetAudit> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetAudit> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetAudit> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetAudit> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetAudit> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetAudit> findByCargoClass4(String cargoClass) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetAudit> findByAuditNo3(String auditNo) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<FleetAudit> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetAudit> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetAudit> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetAudit> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetAudit> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetAudit> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetAudit> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetAudit> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetAudit> findByCountryCode2(String countryCode) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetAudit> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetAudit> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetAudit> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetAudit> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetAudit> findByAuditNo4(String auditNo) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<FleetAudit> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetAudit> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetAudit> findByFleetRef(String fleetRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetAudit> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetAudit> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetAudit> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetAudit> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetAudit> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetAudit> findByFleetRef2(String fleetRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetAudit> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetAudit> findByFleetRef3(String fleetRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetAudit> findByFleetRef4(String fleetRef) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetAudit> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetAudit> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetAudit> findByCargoClass5(String cargoClass) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetAudit> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetAudit> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetAudit> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetAudit> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT AUDIT_NO, FLEET_REF, EXPIRY_DATE, APPROVED_FLAG, BROKER_REF FROM ELW.FLEET_AUDIT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
