/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitPortRepository - generated from the policy administration domain model; maintained by hand since 2017-12-06.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates transit port after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 1994-05-08
 */
@Repository
public class TransitPortRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitPort> MAPPER = (rs, row) -> {
        TransitPort entity = new TransitPort();
        entity.setPortNo(rs.getString("PORT_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public TransitPortRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitPort> findByCargoClass(String cargoClass) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitPort> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitPort> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitPort> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitPort> findByQuantity(int quantity) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitPort> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitPort> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitPort> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitPort> findByTransitRef(String transitRef) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPort> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitPort> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitPort> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitPort> findByCargoClass2(String cargoClass) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitPort> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitPort> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitPort> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitPort> findByCargoClass3(String cargoClass) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitPort> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitPort> findByPortNo(String portNo) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<TransitPort> findByPortNo2(String portNo) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<TransitPort> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitPort> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitPort> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitPort> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitPort> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitPort> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitPort> findByTransitRef2(String transitRef) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPort> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitPort> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitPort> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitPort> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitPort> findByPriority(int priority) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitPort> findByPriority2(int priority) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitPort> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitPort> findByPriority3(int priority) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitPort> findByCargoClass4(String cargoClass) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitPort> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitPort> findByTransitRef3(String transitRef) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPort> findByQuantity2(int quantity) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitPort> findByCargoClass5(String cargoClass) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitPort> findByCargoClass6(String cargoClass) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitPort> findByPriority4(int priority) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitPort> findByPriority5(int priority) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitPort> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitPort> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitPort> findBySumInsured8(BigDecimal sumInsured) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitPort> findByPriority6(int priority) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitPort> findByCargoClass7(String cargoClass) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitPort> findByPortNo3(String portNo) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<TransitPort> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitPort> findByQuantity3(int quantity) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitPort> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitPort> findByPriority7(int priority) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitPort> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitPort> findByTransitRef4(String transitRef) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPort> findBySumInsured9(BigDecimal sumInsured) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitPort> findByCargoClass8(String cargoClass) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitPort> findBySumInsured10(BigDecimal sumInsured) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitPort> findByPortNo4(String portNo) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<TransitPort> findByPriority8(int priority) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitPort> findByQuantity4(int quantity) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitPort> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitPort> findByNetAmount8(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, TRANSIT_REF, CARGO_CLASS, CURRENCY_CODE, SUM_INSURED FROM ELW.TRANSIT_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
