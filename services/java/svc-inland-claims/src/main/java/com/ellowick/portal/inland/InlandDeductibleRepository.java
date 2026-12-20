/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandDeductibleRepository - generated from the policy administration domain model; maintained by hand since 2019-02-03.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses inland deductible after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2006-04-27
 */
@Repository
public class InlandDeductibleRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandDeductible> MAPPER = (rs, row) -> {
        InlandDeductible entity = new InlandDeductible();
        entity.setDeductibleNo(rs.getString("DEDUCTIBLE_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        return entity;
    };

    public InlandDeductibleRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandDeductible> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandDeductible> findByDeductibleNo(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<InlandDeductible> findByVoyageRef(String voyageRef) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandDeductible> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandDeductible> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandDeductible> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandDeductible> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandDeductible> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandDeductible> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandDeductible> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandDeductible> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandDeductible> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandDeductible> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandDeductible> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandDeductible> findByInlandRef(String inlandRef) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandDeductible> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandDeductible> findByInlandRef2(String inlandRef) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandDeductible> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandDeductible> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandDeductible> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandDeductible> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandDeductible> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT DEDUCTIBLE_NO, INLAND_REF, EXPIRY_DATE, APPROVED_FLAG, VOYAGE_REF FROM ELW.INLAND_DEDUCTIBLE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

}
