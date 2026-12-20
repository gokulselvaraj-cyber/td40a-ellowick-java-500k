/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullInstalmentRepository - generated from the policy administration domain model; maintained by hand since 2025-04-16.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts hull instalment before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2016-11-07
 */
@Repository
public class HullInstalmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullInstalment> MAPPER = (rs, row) -> {
        HullInstalment entity = new HullInstalment();
        entity.setInstalmentNo(rs.getString("INSTALMENT_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        return entity;
    };

    public HullInstalmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullInstalment> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullInstalment> findByInstalmentNo(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<HullInstalment> findByInstalmentNo2(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<HullInstalment> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullInstalment> findByTreatyRef(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullInstalment> findByCountryCode(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullInstalment> findByInstalmentNo3(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<HullInstalment> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullInstalment> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullInstalment> findByLineCount(int lineCount) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullInstalment> findByHullRef(String hullRef) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullInstalment> findByCountryCode2(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullInstalment> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullInstalment> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullInstalment> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullInstalment> findByCountryCode3(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullInstalment> findByHullRef2(String hullRef) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullInstalment> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullInstalment> findByLineCount2(int lineCount) {
        String sql = "SELECT INSTALMENT_NO, HULL_REF, CANCELLED_FLAG, COUNTRY_CODE, DEDUCTIBLE_AMOUNT FROM ELW.HULL_INSTALMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

}
