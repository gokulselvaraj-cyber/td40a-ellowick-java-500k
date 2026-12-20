/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectCurrencyRepository - generated from the policy administration domain model; maintained by hand since 2009-05-03.
 */
package com.ellowick.claims.project;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts project currency once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2016-01-08
 */
@Repository
public class ProjectCurrencyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectCurrency> MAPPER = (rs, row) -> {
        ProjectCurrency entity = new ProjectCurrency();
        entity.setCurrencyNo(rs.getString("CURRENCY_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public ProjectCurrencyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectCurrency> findByCountryCode(String countryCode) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCurrency> findByRemarks(String remarks) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectCurrency> findByProjectRef(String projectRef) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCurrency> findByCargoClass(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCurrency> findByProjectRef2(String projectRef) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCurrency> findByCountryCode2(String countryCode) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCurrency> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectCurrency> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCurrency> findByCurrencyNo(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<ProjectCurrency> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectCurrency> findByProjectRef3(String projectRef) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCurrency> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectCurrency> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectCurrency> findByCargoClass3(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCurrency> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectCurrency> findByLineCount(int lineCount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectCurrency> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectCurrency> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectCurrency> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectCurrency> findByLineCount2(int lineCount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectCurrency> findByLineCount3(int lineCount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectCurrency> findByQuantity(int quantity) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectCurrency> findByVesselName(String vesselName) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectCurrency> findByCurrencyNo2(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<ProjectCurrency> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectCurrency> findByCargoClass4(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCurrency> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectCurrency> findByProjectRef4(String projectRef) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCurrency> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectCurrency> findByCargoClass5(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCurrency> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectCurrency> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectCurrency> findByCurrencyNo3(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<ProjectCurrency> findByQuantity2(int quantity) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectCurrency> findByCargoClass6(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCurrency> findByVesselName2(String vesselName) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectCurrency> findByVesselName3(String vesselName) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectCurrency> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectCurrency> findByProjectRef5(String projectRef) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCurrency> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectCurrency> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectCurrency> findByLineCount4(int lineCount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectCurrency> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectCurrency> findByQuantity3(int quantity) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectCurrency> findByCountryCode3(String countryCode) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCurrency> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectCurrency> findByRemarks2(String remarks) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectCurrency> findByProjectRef6(String projectRef) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCurrency> findByLineCount5(int lineCount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectCurrency> findByVesselName4(String vesselName) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectCurrency> findByQuantity4(int quantity) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectCurrency> findByQuantity5(int quantity) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectCurrency> findByCargoClass7(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCurrency> findByLineCount6(int lineCount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectCurrency> findByQuantity6(int quantity) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectCurrency> findByCurrencyNo4(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<ProjectCurrency> findByCountryCode4(String countryCode) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCurrency> findByCargoClass8(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCurrency> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectCurrency> findByVesselName5(String vesselName) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectCurrency> findByCargoClass9(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCurrency> findByVesselName6(String vesselName) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectCurrency> findByQuantity7(int quantity) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectCurrency> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectCurrency> findByLineCount7(int lineCount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectCurrency> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectCurrency> findByVesselName7(String vesselName) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectCurrency> findByRemarks3(String remarks) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectCurrency> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectCurrency> findByVesselName8(String vesselName) {
        String sql = "SELECT CURRENCY_NO, PROJECT_REF, CARGO_CLASS, PORT_OF_DISCHARGE, QUANTITY FROM ELW.PROJECT_CURRENCY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

}
