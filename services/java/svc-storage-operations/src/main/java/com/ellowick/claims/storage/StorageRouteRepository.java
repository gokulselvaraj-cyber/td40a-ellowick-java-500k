/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageRouteRepository - generated from the policy administration domain model; maintained by hand since 2025-04-10.
 */
package com.ellowick.claims.storage;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches storage route for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 1999-06-06
 */
@Repository
public class StorageRouteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageRoute> MAPPER = (rs, row) -> {
        StorageRoute entity = new StorageRoute();
        entity.setRouteNo(rs.getString("ROUTE_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public StorageRouteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageRoute> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRoute> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRoute> findByRemarks(String remarks) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageRoute> findByBrokerRef(String brokerRef) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageRoute> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRoute> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRoute> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageRoute> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageRoute> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageRoute> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageRoute> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageRoute> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageRoute> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRoute> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageRoute> findByRemarks2(String remarks) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageRoute> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageRoute> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageRoute> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRoute> findByPortOfDischarge7(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRoute> findByCargoClass(String cargoClass) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageRoute> findByCargoClass2(String cargoClass) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageRoute> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageRoute> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageRoute> findByCargoClass3(String cargoClass) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageRoute> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageRoute> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageRoute> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageRoute> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageRoute> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageRoute> findByRouteNo(String routeNo) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<StorageRoute> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageRoute> findByCargoClass4(String cargoClass) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageRoute> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageRoute> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageRoute> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageRoute> findByRemarks3(String remarks) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageRoute> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageRoute> findByPortOfDischarge8(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRoute> findByRemarks4(String remarks) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageRoute> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageRoute> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageRoute> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageRoute> findByPortOfDischarge9(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRoute> findByStorageRef(String storageRef) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageRoute> findByCountryCode(String countryCode) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRoute> findByCountryCode2(String countryCode) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRoute> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageRoute> findByPortOfDischarge10(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageRoute> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageRoute> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageRoute> findByCountryCode3(String countryCode) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRoute> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageRoute> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageRoute> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageRoute> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageRoute> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageRoute> findByCountryCode4(String countryCode) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRoute> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageRoute> findByGrossWeightKg7(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageRoute> findByCountryCode5(String countryCode) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRoute> findByRouteNo2(String routeNo) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<StorageRoute> findByUpdatedTs8(Instant updatedTs) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageRoute> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageRoute> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageRoute> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageRoute> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageRoute> findByRemarks5(String remarks) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageRoute> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageRoute> findByCountryCode6(String countryCode) {
        String sql = "SELECT ROUTE_NO, STORAGE_REF, GROSS_AMOUNT, PORT_OF_DISCHARGE, RESERVE_AMOUNT FROM ELW.STORAGE_ROUTE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
