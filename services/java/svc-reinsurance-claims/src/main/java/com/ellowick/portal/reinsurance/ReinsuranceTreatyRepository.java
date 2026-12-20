/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceTreatyRepository - generated from the policy administration domain model; maintained by hand since 2005-11-18.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts reinsurance treaty ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2021-09-23
 */
@Repository
public class ReinsuranceTreatyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceTreaty> MAPPER = (rs, row) -> {
        ReinsuranceTreaty entity = new ReinsuranceTreaty();
        entity.setTreatyNo(rs.getString("TREATY_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public ReinsuranceTreatyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceTreaty> findByTreatyNo(String treatyNo) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<ReinsuranceTreaty> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceTreaty> findByLineCount(int lineCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceTreaty> findByTreatyNo2(String treatyNo) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<ReinsuranceTreaty> findByPerilCode(String perilCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceTreaty> findByCargoClass(String cargoClass) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceTreaty> findByContainerCount(int containerCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceTreaty> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceTreaty> findByPerilCode2(String perilCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceTreaty> findByContainerCount2(int containerCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceTreaty> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceTreaty> findByRemarks(String remarks) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceTreaty> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceTreaty> findByCargoClass2(String cargoClass) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceTreaty> findByPerilCode3(String perilCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceTreaty> findByLineCount2(int lineCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceTreaty> findByTreatyNo3(String treatyNo) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<ReinsuranceTreaty> findByRemarks2(String remarks) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceTreaty> findByPerilCode4(String perilCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceTreaty> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceTreaty> findByLineCount3(int lineCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceTreaty> findByPerilCode5(String perilCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceTreaty> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceTreaty> findByLineCount4(int lineCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceTreaty> findByRemarks3(String remarks) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceTreaty> findByContainerCount3(int containerCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceTreaty> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceTreaty> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceTreaty> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceTreaty> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceTreaty> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceTreaty> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceTreaty> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceTreaty> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceTreaty> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceTreaty> findByPerilCode6(String perilCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceTreaty> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceTreaty> findByContainerCount4(int containerCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceTreaty> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceTreaty> findByCargoClass3(String cargoClass) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceTreaty> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceTreaty> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceTreaty> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceTreaty> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceTreaty> findByLineCount5(int lineCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceTreaty> findByCargoClass4(String cargoClass) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceTreaty> findByLineCount6(int lineCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceTreaty> findByPerilCode7(String perilCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceTreaty> findByPerilCode8(String perilCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceTreaty> findByLineCount7(int lineCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceTreaty> findByLineCount8(int lineCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceTreaty> findByTaxAmount7(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceTreaty> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceTreaty> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceTreaty> findByCargoClass5(String cargoClass) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceTreaty> findByContainerCount5(int containerCount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceTreaty> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceTreaty> findByCargoClass6(String cargoClass) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceTreaty> findByRemarks4(String remarks) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceTreaty> findByRemarks5(String remarks) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceTreaty> findByCurrencyCode7(String currencyCode) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceTreaty> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceTreaty> findByTaxAmount8(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceTreaty> findByCargoClass7(String cargoClass) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceTreaty> findByReinsuranceRef5(String reinsuranceRef) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceTreaty> findByRemarks6(String remarks) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceTreaty> findByTreatyNo4(String treatyNo) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<ReinsuranceTreaty> findByReinsuranceRef6(String reinsuranceRef) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceTreaty> findByRemarks7(String remarks) {
        String sql = "SELECT TREATY_NO, REINSURANCE_REF, CARGO_CLASS, PERIL_CODE, SURVEYOR_REF FROM ELW.REINSURANCE_TREATY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
