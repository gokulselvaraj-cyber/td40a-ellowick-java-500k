/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullShipmentRepository - generated from the policy administration domain model; maintained by hand since 2001-03-04.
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
 * Component that loads hull shipment after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2015-07-03
 */
@Repository
public class HullShipmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullShipment> MAPPER = (rs, row) -> {
        HullShipment entity = new HullShipment();
        entity.setShipmentNo(rs.getString("SHIPMENT_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public HullShipmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullShipment> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullShipment> findByPerilCode(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullShipment> findByShipmentNo(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<HullShipment> findByCargoClass(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullShipment> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullShipment> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullShipment> findByCargoClass2(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullShipment> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullShipment> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullShipment> findByCreatedBy(String createdBy) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullShipment> findByHullRef(String hullRef) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullShipment> findByPerilCode2(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullShipment> findByPerilCode3(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullShipment> findByCreatedBy2(String createdBy) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullShipment> findByHullRef2(String hullRef) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullShipment> findByCreatedBy3(String createdBy) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullShipment> findByShipmentNo2(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<HullShipment> findByShipmentNo3(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<HullShipment> findByHullRef3(String hullRef) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullShipment> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullShipment> findByPerilCode4(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullShipment> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullShipment> findByCreatedBy4(String createdBy) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullShipment> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullShipment> findByHullRef4(String hullRef) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullShipment> findByPerilCode5(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullShipment> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullShipment> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullShipment> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullShipment> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullShipment> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullShipment> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullShipment> findByCargoClass3(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullShipment> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullShipment> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullShipment> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullShipment> findByShipmentNo4(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<HullShipment> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullShipment> findByCargoClass4(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullShipment> findByHullRef5(String hullRef) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullShipment> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullShipment> findByHullRef6(String hullRef) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullShipment> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullShipment> findByPerilCode6(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullShipment> findByPerilCode7(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullShipment> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullShipment> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullShipment> findByCurrencyCode7(String currencyCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullShipment> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullShipment> findByCreatedBy5(String createdBy) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullShipment> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullShipment> findByShipmentNo5(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<HullShipment> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullShipment> findByPerilCode8(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullShipment> findByPerilCode9(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, HULL_REF, EFFECTIVE_DATE, PERIL_CODE, CARGO_CLASS FROM ELW.HULL_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
