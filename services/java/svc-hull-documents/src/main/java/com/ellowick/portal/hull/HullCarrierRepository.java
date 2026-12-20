/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullCarrierRepository - generated from the policy administration domain model; maintained by hand since 2008-04-24.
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
 * Component that reports on hull carrier for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2022-08-08
 */
@Repository
public class HullCarrierRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullCarrier> MAPPER = (rs, row) -> {
        HullCarrier entity = new HullCarrier();
        entity.setCarrierNo(rs.getString("CARRIER_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public HullCarrierRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullCarrier> findByCreatedBy(String createdBy) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullCarrier> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullCarrier> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullCarrier> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullCarrier> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullCarrier> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullCarrier> findByPerilCode(String perilCode) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullCarrier> findByCarrierNo(String carrierNo) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<HullCarrier> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullCarrier> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullCarrier> findByCarrierNo2(String carrierNo) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<HullCarrier> findByCreatedBy3(String createdBy) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullCarrier> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullCarrier> findByCargoClass(String cargoClass) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullCarrier> findByInsuredName(String insuredName) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullCarrier> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullCarrier> findByHullRef(String hullRef) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCarrier> findByPerilCode2(String perilCode) {
        String sql = "SELECT CARRIER_NO, HULL_REF, CREATED_BY, PERIL_CODE, GROSS_AMOUNT FROM ELW.HULL_CARRIER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
