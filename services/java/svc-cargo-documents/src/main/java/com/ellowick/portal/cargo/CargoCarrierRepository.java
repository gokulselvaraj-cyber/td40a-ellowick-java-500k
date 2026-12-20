/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoCarrierRepository - generated from the policy administration domain model; maintained by hand since 2012-08-21.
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
 * Component that reports on cargo carrier ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 1995-08-26
 */
@Repository
public class CargoCarrierRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoCarrier> MAPPER = (rs, row) -> {
        CargoCarrier entity = new CargoCarrier();
        entity.setCarrierNo(rs.getString("CARRIER_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public CargoCarrierRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoCarrier> findByCargoClass(String cargoClass) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoCarrier> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoCarrier> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoCarrier> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoCarrier> findByInsuredName(String insuredName) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoCarrier> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCarrier> findByInsuredName2(String insuredName) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoCarrier> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoCarrier> findByRemarks(String remarks) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoCarrier> findByCargoRef(String cargoRef) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCarrier> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCarrier> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoCarrier> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoCarrier> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoCarrier> findByPriority(int priority) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoCarrier> findByPriority2(int priority) {
        String sql = "SELECT CARRIER_NO, CARGO_REF, CARGO_CLASS, DEDUCTIBLE_AMOUNT, TAX_AMOUNT FROM ELW.CARGO_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
