/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreBinderRepository - generated from the policy administration domain model; maintained by hand since 2004-09-18.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates offshore binder for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2016-05-15
 */
@Repository
public class OffshoreBinderRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreBinder> MAPPER = (rs, row) -> {
        OffshoreBinder entity = new OffshoreBinder();
        entity.setBinderNo(rs.getString("BINDER_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public OffshoreBinderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreBinder> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBinder> findByPerilCode(String perilCode) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreBinder> findByPerilCode2(String perilCode) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreBinder> findByLineCount(int lineCount) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreBinder> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreBinder> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreBinder> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreBinder> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBinder> findByLineCount2(int lineCount) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreBinder> findByPriority(int priority) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreBinder> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreBinder> findByPerilCode3(String perilCode) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreBinder> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreBinder> findByPriority2(int priority) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreBinder> findByPerilCode4(String perilCode) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreBinder> findByInsuredName(String insuredName) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreBinder> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreBinder> findByInsuredName2(String insuredName) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreBinder> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreBinder> findByPriority3(int priority) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreBinder> findByCreatedBy(String createdBy) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreBinder> findByLineCount3(int lineCount) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreBinder> findByPerilCode5(String perilCode) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreBinder> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreBinder> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBinder> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBinder> findByLineCount4(int lineCount) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreBinder> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreBinder> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreBinder> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreBinder> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreBinder> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBinder> findByPriority4(int priority) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreBinder> findByBinderNo(String binderNo) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<OffshoreBinder> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreBinder> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreBinder> findByInsuredName3(String insuredName) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreBinder> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBinder> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBinder> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreBinder> findByPerilCode6(String perilCode) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreBinder> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBinder> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreBinder> findByCreatedBy2(String createdBy) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreBinder> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreBinder> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreBinder> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreBinder> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreBinder> findByLineCount5(int lineCount) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreBinder> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreBinder> findByCreatedBy3(String createdBy) {
        String sql = "SELECT BINDER_NO, OFFSHORE_REF, LINE_COUNT, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.OFFSHORE_BINDER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
