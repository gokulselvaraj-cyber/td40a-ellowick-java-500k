/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullReferralRepository - generated from the policy administration domain model; maintained by hand since 2025-07-26.
 */
package com.ellowick.portal.hull;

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
 * Component that reverses hull referral for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2002-06-25
 */
@Repository
public class HullReferralRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullReferral> MAPPER = (rs, row) -> {
        HullReferral entity = new HullReferral();
        entity.setReferralNo(rs.getString("REFERRAL_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public HullReferralRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullReferral> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullReferral> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullReferral> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullReferral> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullReferral> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullReferral> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullReferral> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullReferral> findByHullRef(String hullRef) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullReferral> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullReferral> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullReferral> findByHullRef2(String hullRef) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullReferral> findByHullRef3(String hullRef) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullReferral> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullReferral> findByCargoClass(String cargoClass) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullReferral> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullReferral> findByCargoClass2(String cargoClass) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullReferral> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullReferral> findByHullRef4(String hullRef) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullReferral> findByBrokerRef(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullReferral> findByHullRef5(String hullRef) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullReferral> findByHullRef6(String hullRef) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullReferral> findByReferralNo(String referralNo) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<HullReferral> findByHullRef7(String hullRef) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullReferral> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullReferral> findByCargoClass3(String cargoClass) {
        String sql = "SELECT REFERRAL_NO, HULL_REF, STATUS_CODE, BROKER_REF, SUM_INSURED FROM ELW.HULL_REFERRAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

}
