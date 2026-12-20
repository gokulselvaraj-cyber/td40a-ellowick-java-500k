/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullRouteRepository - generated from the policy administration domain model; maintained by hand since 2019-07-23.
 */
package com.ellowick.claims.hull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates hull route for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2002-10-11
 */
@Repository
public class HullRouteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullRoute> MAPPER = (rs, row) -> {
        HullRoute entity = new HullRoute();
        entity.setRouteNo(rs.getString("ROUTE_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public HullRouteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullRoute> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRoute> findByHullRef(String hullRef) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRoute> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullRoute> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullRoute> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRoute> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRoute> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRoute> findByHullRef2(String hullRef) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRoute> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRoute> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullRoute> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRoute> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRoute> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRoute> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRoute> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRoute> findByRouteNo(String routeNo) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<HullRoute> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullRoute> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullRoute> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullRoute> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullRoute> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRoute> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRoute> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRoute> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRoute> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRoute> findByRouteNo2(String routeNo) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<HullRoute> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRoute> findByPriority(int priority) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRoute> findByPriority2(int priority) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRoute> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRoute> findByEffectiveDate8(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRoute> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRoute> findByRouteNo3(String routeNo) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<HullRoute> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRoute> findByEffectiveDate9(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRoute> findByPriority3(int priority) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRoute> findByEffectiveDate10(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRoute> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRoute> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRoute> findByHullRef3(String hullRef) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRoute> findByRouteNo4(String routeNo) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<HullRoute> findByEffectiveDate11(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullRoute> findByPriority4(int priority) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRoute> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullRoute> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRoute> findByRouteNo5(String routeNo) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<HullRoute> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRoute> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullRoute> findByPriority5(int priority) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRoute> findByHullRef4(String hullRef) {
        String sql = "SELECT ROUTE_NO, HULL_REF, CURRENCY_CODE, GROSS_AMOUNT, PRIORITY FROM ELW.HULL_ROUTE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

}
