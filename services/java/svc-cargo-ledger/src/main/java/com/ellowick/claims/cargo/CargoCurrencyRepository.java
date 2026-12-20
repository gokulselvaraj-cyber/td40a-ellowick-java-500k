/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoCurrencyRepository - generated from the policy administration domain model; maintained by hand since 2017-04-24.
 */
package com.ellowick.claims.cargo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves cargo currency when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 1995-11-26
 */
@Repository
public class CargoCurrencyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoCurrency> MAPPER = (rs, row) -> {
        CargoCurrency entity = new CargoCurrency();
        entity.setCurrencyNo(rs.getString("CURRENCY_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public CargoCurrencyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoCurrency> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoCurrency> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoCurrency> findByContactEmail(String contactEmail) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoCurrency> findByCargoRef(String cargoRef) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCurrency> findByPerilCode(String perilCode) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoCurrency> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoCurrency> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCurrency> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoCurrency> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoCurrency> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoCurrency> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoCurrency> findByCargoRef2(String cargoRef) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCurrency> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoCurrency> findByCurrencyNo(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<CargoCurrency> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoCurrency> findByCurrencyNo2(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<CargoCurrency> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoCurrency> findByCurrencyNo3(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<CargoCurrency> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoCurrency> findByContainerCount(int containerCount) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoCurrency> findByCurrencyNo4(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<CargoCurrency> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoCurrency> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoCurrency> findByContainerCount2(int containerCount) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoCurrency> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoCurrency> findByPerilCode2(String perilCode) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoCurrency> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoCurrency> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoCurrency> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoCurrency> findByCurrencyNo5(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, CARGO_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, SUM_INSURED FROM ELW.CARGO_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

}
