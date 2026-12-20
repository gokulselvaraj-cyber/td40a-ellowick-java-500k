/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoAuditRepository - generated from the policy administration domain model; maintained by hand since 2002-04-14.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts cargo audit ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2003-02-15
 */
@Repository
public class CargoAuditRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoAudit> MAPPER = (rs, row) -> {
        CargoAudit entity = new CargoAudit();
        entity.setAuditNo(rs.getString("AUDIT_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public CargoAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoAudit> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoAudit> findByBrokerRef(String brokerRef) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoAudit> findByInsuredName(String insuredName) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoAudit> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoAudit> findByCargoRef(String cargoRef) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoAudit> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoAudit> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoAudit> findByInsuredName2(String insuredName) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoAudit> findByAuditNo(String auditNo) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<CargoAudit> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoAudit> findByAuditNo2(String auditNo) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<CargoAudit> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoAudit> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoAudit> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoAudit> findByAuditNo3(String auditNo) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<CargoAudit> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoAudit> findByVesselName(String vesselName) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoAudit> findByAuditNo4(String auditNo) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<CargoAudit> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoAudit> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoAudit> findByVesselName2(String vesselName) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoAudit> findByVesselName3(String vesselName) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoAudit> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoAudit> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoAudit> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoAudit> findByCargoRef2(String cargoRef) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoAudit> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoAudit> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoAudit> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoAudit> findByInsuredName3(String insuredName) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoAudit> findByAuditNo5(String auditNo) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<CargoAudit> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoAudit> findByInsuredName4(String insuredName) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoAudit> findByInsuredName5(String insuredName) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoAudit> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoAudit> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoAudit> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoAudit> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoAudit> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoAudit> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoAudit> findByCargoRef3(String cargoRef) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoAudit> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoAudit> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoAudit> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoAudit> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoAudit> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoAudit> findByCargoRef4(String cargoRef) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoAudit> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoAudit> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoAudit> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoAudit> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoAudit> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoAudit> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoAudit> findByAuditNo6(String auditNo) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<CargoAudit> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoAudit> findByReserveAmount9(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoAudit> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoAudit> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoAudit> findByCountryCode(String countryCode) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoAudit> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT AUDIT_NO, CARGO_REF, LIEN_FLAG, COUNTRY_CODE, SETTLEMENT_DATE FROM ELW.CARGO_AUDIT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

}
