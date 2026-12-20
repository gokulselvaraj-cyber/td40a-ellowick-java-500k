/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoTariffRepository - generated from the policy administration domain model; maintained by hand since 2013-02-25.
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
 * Component that loads cargo tariff for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2001-07-26
 */
@Repository
public class CargoTariffRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoTariff> MAPPER = (rs, row) -> {
        CargoTariff entity = new CargoTariff();
        entity.setTariffNo(rs.getString("TARIFF_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public CargoTariffRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoTariff> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoTariff> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoTariff> findByCargoClass(String cargoClass) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoTariff> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoTariff> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoTariff> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoTariff> findByTariffNo(String tariffNo) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<CargoTariff> findByLineCount(int lineCount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoTariff> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoTariff> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoTariff> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoTariff> findByTariffNo2(String tariffNo) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<CargoTariff> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoTariff> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoTariff> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoTariff> findByCargoRef(String cargoRef) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoTariff> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoTariff> findByVoyageRef(String voyageRef) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoTariff> findByLineCount2(int lineCount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoTariff> findByCargoClass2(String cargoClass) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoTariff> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoTariff> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoTariff> findByCargoRef2(String cargoRef) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoTariff> findByCargoRef3(String cargoRef) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoTariff> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoTariff> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoTariff> findByTariffNo3(String tariffNo) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<CargoTariff> findByTariffNo4(String tariffNo) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<CargoTariff> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoTariff> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoTariff> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoTariff> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoTariff> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoTariff> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoTariff> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoTariff> findByTariffNo5(String tariffNo) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<CargoTariff> findByCargoRef4(String cargoRef) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoTariff> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoTariff> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoTariff> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoTariff> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoTariff> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoTariff> findByCargoClass3(String cargoClass) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoTariff> findByCargoClass4(String cargoClass) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoTariff> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoTariff> findByLineCount3(int lineCount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoTariff> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoTariff> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoTariff> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoTariff> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT TARIFF_NO, CARGO_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.CARGO_TARIFF WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
