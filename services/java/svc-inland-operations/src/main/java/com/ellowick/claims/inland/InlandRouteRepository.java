/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandRouteRepository - generated from the policy administration domain model; maintained by hand since 2005-12-06.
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
 * Component that allocates inland route before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2015-11-23
 */
@Repository
public class InlandRouteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandRoute> MAPPER = (rs, row) -> {
        InlandRoute entity = new InlandRoute();
        entity.setRouteNo(rs.getString("ROUTE_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setRemarks(rs.getString("REMARKS"));
        return entity;
    };

    public InlandRouteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandRoute> findByInsuredName(String insuredName) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRoute> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandRoute> findByCargoClass(String cargoClass) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandRoute> findByCargoClass2(String cargoClass) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandRoute> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandRoute> findByInlandRef(String inlandRef) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRoute> findByInlandRef2(String inlandRef) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRoute> findByCountryCode(String countryCode) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandRoute> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandRoute> findByRouteNo(String routeNo) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<InlandRoute> findByContainerCount(int containerCount) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandRoute> findByRemarks(String remarks) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandRoute> findByContainerCount2(int containerCount) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandRoute> findByContainerCount3(int containerCount) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandRoute> findByContainerCount4(int containerCount) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandRoute> findByContainerCount5(int containerCount) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandRoute> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandRoute> findByBrokerRef(String brokerRef) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandRoute> findByCargoClass3(String cargoClass) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandRoute> findByStatusCode(String statusCode) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandRoute> findByCargoClass4(String cargoClass) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandRoute> findByStatusCode2(String statusCode) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandRoute> findByInlandRef3(String inlandRef) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRoute> findByStatusCode3(String statusCode) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandRoute> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandRoute> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandRoute> findByCountryCode2(String countryCode) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandRoute> findByCargoClass5(String cargoClass) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandRoute> findByInsuredName2(String insuredName) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRoute> findByInsuredName3(String insuredName) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRoute> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandRoute> findByInsuredName4(String insuredName) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRoute> findByStatusCode4(String statusCode) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandRoute> findByInsuredName5(String insuredName) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRoute> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandRoute> findByStatusCode5(String statusCode) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandRoute> findByRouteNo2(String routeNo) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<InlandRoute> findByRemarks2(String remarks) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandRoute> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandRoute> findByRouteNo3(String routeNo) {
        String sql = "SELECT ROUTE_NO, INLAND_REF, INSURED_NAME, GROSS_AMOUNT, REMARKS FROM ELW.INLAND_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

}
