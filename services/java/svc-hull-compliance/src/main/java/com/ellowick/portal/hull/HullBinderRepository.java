/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullBinderRepository - generated from the policy administration domain model; maintained by hand since 2009-04-27.
 */
package com.ellowick.portal.hull;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches hull binder once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2020-10-17
 */
@Repository
public class HullBinderRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullBinder> MAPPER = (rs, row) -> {
        HullBinder entity = new HullBinder();
        entity.setBinderNo(rs.getString("BINDER_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public HullBinderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullBinder> findByBinderNo(String binderNo) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<HullBinder> findByBinderNo2(String binderNo) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<HullBinder> findByBrokerRef(String brokerRef) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullBinder> findByBinderNo3(String binderNo) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<HullBinder> findByInsuredName(String insuredName) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullBinder> findByHullRef(String hullRef) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullBinder> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullBinder> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullBinder> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullBinder> findByHullRef2(String hullRef) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullBinder> findByQuantity(int quantity) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullBinder> findByBinderNo4(String binderNo) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<HullBinder> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullBinder> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullBinder> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullBinder> findByQuantity2(int quantity) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullBinder> findByCreatedBy(String createdBy) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullBinder> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullBinder> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullBinder> findByBinderNo5(String binderNo) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<HullBinder> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullBinder> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullBinder> findByQuantity3(int quantity) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullBinder> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullBinder> findByQuantity4(int quantity) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullBinder> findByCreatedBy2(String createdBy) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullBinder> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullBinder> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullBinder> findByCreatedBy3(String createdBy) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullBinder> findByQuantity5(int quantity) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullBinder> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullBinder> findByBinderNo6(String binderNo) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<HullBinder> findByHullRef3(String hullRef) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullBinder> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullBinder> findByCurrencyCode7(String currencyCode) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullBinder> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullBinder> findByCreatedBy4(String createdBy) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullBinder> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullBinder> findByCurrencyCode8(String currencyCode) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullBinder> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullBinder> findByBinderNo7(String binderNo) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<HullBinder> findByBinderNo8(String binderNo) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<HullBinder> findByQuantity6(int quantity) {
        String sql = "SELECT BINDER_NO, HULL_REF, EFFECTIVE_DATE, CURRENCY_CODE, INSURED_NAME FROM ELW.HULL_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
