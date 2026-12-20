/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerConditionRepository - generated from the policy administration domain model; maintained by hand since 2001-04-16.
 */
package com.ellowick.claims.broker;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on broker condition so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2003-05-03
 */
@Repository
public class BrokerConditionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerCondition> MAPPER = (rs, row) -> {
        BrokerCondition entity = new BrokerCondition();
        entity.setConditionNo(rs.getString("CONDITION_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public BrokerConditionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerCondition> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerCondition> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerCondition> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerCondition> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerCondition> findByCountryCode(String countryCode) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerCondition> findByConditionNo(String conditionNo) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<BrokerCondition> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerCondition> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCondition> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCondition> findByPriority(int priority) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCondition> findByConditionNo2(String conditionNo) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<BrokerCondition> findByConditionNo3(String conditionNo) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<BrokerCondition> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCondition> findByCreatedBy(String createdBy) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerCondition> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerCondition> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerCondition> findByCountryCode2(String countryCode) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerCondition> findByCountryCode3(String countryCode) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerCondition> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerCondition> findByConditionNo4(String conditionNo) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<BrokerCondition> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerCondition> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerCondition> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerCondition> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerCondition> findByConditionNo5(String conditionNo) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<BrokerCondition> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerCondition> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerCondition> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerCondition> findByCountryCode4(String countryCode) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerCondition> findByCountryCode5(String countryCode) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerCondition> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerCondition> findByPriority2(int priority) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCondition> findByPriority3(int priority) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCondition> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCondition> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerCondition> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerCondition> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerCondition> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerCondition> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerCondition> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerCondition> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerCondition> findByCountryCode6(String countryCode) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerCondition> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerCondition> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerCondition> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerCondition> findByPriority4(int priority) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCondition> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerCondition> findByPriority5(int priority) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCondition> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerCondition> findByPriority6(int priority) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCondition> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerCondition> findByPriority7(int priority) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCondition> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT CONDITION_NO, BROKER_REF, COUNTRY_CODE, SUM_INSURED, TAX_AMOUNT FROM ELW.BROKER_CONDITION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
