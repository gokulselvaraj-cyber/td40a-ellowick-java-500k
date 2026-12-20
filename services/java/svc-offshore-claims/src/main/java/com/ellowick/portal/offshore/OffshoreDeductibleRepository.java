/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreDeductibleRepository - generated from the policy administration domain model; maintained by hand since 2012-09-14.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts offshore deductible so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2024-05-04
 */
@Repository
public class OffshoreDeductibleRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreDeductible> MAPPER = (rs, row) -> {
        OffshoreDeductible entity = new OffshoreDeductible();
        entity.setDeductibleNo(rs.getString("DEDUCTIBLE_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public OffshoreDeductibleRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreDeductible> findByContainerCount(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreDeductible> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreDeductible> findByLineCount(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreDeductible> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreDeductible> findByDeductibleNo(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<OffshoreDeductible> findByLineCount2(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreDeductible> findByLineCount3(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreDeductible> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreDeductible> findByCargoClass(String cargoClass) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreDeductible> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreDeductible> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreDeductible> findByContainerCount2(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreDeductible> findByContainerCount3(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreDeductible> findByLineCount4(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreDeductible> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreDeductible> findByDeductibleNo2(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<OffshoreDeductible> findByContainerCount4(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreDeductible> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreDeductible> findByLineCount5(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreDeductible> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreDeductible> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreDeductible> findByLineCount6(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreDeductible> findByDeductibleNo3(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<OffshoreDeductible> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreDeductible> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreDeductible> findByDeductibleNo4(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<OffshoreDeductible> findByContainerCount5(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreDeductible> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreDeductible> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreDeductible> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreDeductible> findByDeductibleNo5(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<OffshoreDeductible> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreDeductible> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreDeductible> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreDeductible> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreDeductible> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreDeductible> findByLineCount7(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreDeductible> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreDeductible> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreDeductible> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreDeductible> findByCargoClass2(String cargoClass) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreDeductible> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreDeductible> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreDeductible> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT DEDUCTIBLE_NO, OFFSHORE_REF, SUM_INSURED, SETTLEMENT_DATE, GROSS_AMOUNT FROM ELW.OFFSHORE_DEDUCTIBLE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
