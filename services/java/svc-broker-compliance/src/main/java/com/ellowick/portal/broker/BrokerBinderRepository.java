/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerBinderRepository - generated from the policy administration domain model; maintained by hand since 1997-02-22.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves broker binder when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2018-06-13
 */
@Repository
public class BrokerBinderRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerBinder> MAPPER = (rs, row) -> {
        BrokerBinder entity = new BrokerBinder();
        entity.setBinderNo(rs.getString("BINDER_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public BrokerBinderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerBinder> findByPriority(int priority) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerBinder> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerBinder> findByPriority2(int priority) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerBinder> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerBinder> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerBinder> findByBrokerRef(String brokerRef) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBinder> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerBinder> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBinder> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBinder> findByLineCount(int lineCount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerBinder> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerBinder> findByVesselName(String vesselName) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerBinder> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBinder> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBinder> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerBinder> findByBinderNo(String binderNo) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<BrokerBinder> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBinder> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBinder> findByBinderNo2(String binderNo) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<BrokerBinder> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerBinder> findByBinderNo3(String binderNo) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<BrokerBinder> findByVesselName2(String vesselName) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerBinder> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerBinder> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBinder> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBinder> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBinder> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBinder> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerBinder> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBinder> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBinder> findByVesselName3(String vesselName) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerBinder> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerBinder> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerBinder> findByBinderNo4(String binderNo) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<BrokerBinder> findByPriority3(int priority) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerBinder> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerBinder> findByVesselName4(String vesselName) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerBinder> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerBinder> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBinder> findByLineCount2(int lineCount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerBinder> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerBinder> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerBinder> findByLineCount3(int lineCount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerBinder> findByDeductibleAmount9(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBinder> findByLineCount4(int lineCount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerBinder> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBinder> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerBinder> findByPriority4(int priority) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerBinder> findByDeductibleAmount10(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBinder> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerBinder> findByDeductibleAmount11(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBinder> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerBinder> findByCurrencyCode7(String currencyCode) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerBinder> findByVesselName5(String vesselName) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerBinder> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerBinder> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerBinder> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerBinder> findByBrokerRef8(String brokerRef) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBinder> findByBrokerRef9(String brokerRef) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBinder> findByPriority5(int priority) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerBinder> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerBinder> findByDeductibleAmount12(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBinder> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerBinder> findByBrokerRef10(String brokerRef) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBinder> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerBinder> findByPriority6(int priority) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerBinder> findByBinderNo5(String binderNo) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<BrokerBinder> findByLineCount5(int lineCount) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerBinder> findByBinderNo6(String binderNo) {
        String sql = "SELECT BINDER_NO, BROKER_REF, CURRENCY_CODE, RESERVE_AMOUNT, TAX_AMOUNT FROM ELW.BROKER_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

}
