/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandExcessRepository - generated from the policy administration domain model; maintained by hand since 2001-12-07.
 */
package com.ellowick.claims.inland;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on inland excess so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 1995-12-04
 */
@Repository
public class InlandExcessRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandExcess> MAPPER = (rs, row) -> {
        InlandExcess entity = new InlandExcess();
        entity.setExcessNo(rs.getString("EXCESS_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public InlandExcessRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandExcess> findByRemarks(String remarks) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandExcess> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandExcess> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandExcess> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandExcess> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandExcess> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandExcess> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandExcess> findByContainerCount(int containerCount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandExcess> findByBrokerRef(String brokerRef) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandExcess> findByCountryCode(String countryCode) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandExcess> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandExcess> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandExcess> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandExcess> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandExcess> findByCountryCode2(String countryCode) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandExcess> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandExcess> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandExcess> findByInlandRef(String inlandRef) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandExcess> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandExcess> findByRemarks2(String remarks) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandExcess> findByRemarks3(String remarks) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandExcess> findByRemarks4(String remarks) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandExcess> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandExcess> findByPriority(int priority) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandExcess> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandExcess> findByContainerCount2(int containerCount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandExcess> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandExcess> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandExcess> findByRemarks5(String remarks) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandExcess> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandExcess> findByInlandRef2(String inlandRef) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandExcess> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandExcess> findByContainerCount3(int containerCount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandExcess> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandExcess> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandExcess> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandExcess> findByCountryCode3(String countryCode) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandExcess> findByPriority2(int priority) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandExcess> findByRemarks6(String remarks) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandExcess> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandExcess> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandExcess> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandExcess> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandExcess> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandExcess> findByBrokerRef8(String brokerRef) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandExcess> findByExcessNo(String excessNo) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<InlandExcess> findByContainerCount4(int containerCount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandExcess> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandExcess> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandExcess> findByPriority3(int priority) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandExcess> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandExcess> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandExcess> findByRemarks7(String remarks) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandExcess> findByExcessNo2(String excessNo) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<InlandExcess> findByExcessNo3(String excessNo) {
        String sql = "SELECT EXCESS_NO, INLAND_REF, COUNTRY_CODE, REMARKS, BROKER_REF FROM ELW.INLAND_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

}
