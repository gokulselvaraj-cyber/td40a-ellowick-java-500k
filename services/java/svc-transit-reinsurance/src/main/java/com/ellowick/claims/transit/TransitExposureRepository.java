/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitExposureRepository - generated from the policy administration domain model; maintained by hand since 2005-05-01.
 */
package com.ellowick.claims.transit;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses transit exposure when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 1996-09-17
 */
@Repository
public class TransitExposureRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitExposure> MAPPER = (rs, row) -> {
        TransitExposure entity = new TransitExposure();
        entity.setExposureNo(rs.getString("EXPOSURE_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public TransitExposureRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitExposure> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitExposure> findByPerilCode(String perilCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitExposure> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitExposure> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitExposure> findByCountryCode(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitExposure> findByPerilCode2(String perilCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitExposure> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitExposure> findByContainerCount(int containerCount) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitExposure> findByCountryCode2(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitExposure> findByExposureNo(String exposureNo) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE EXPOSURE_NO = ?";
        return jdbc.query(sql, MAPPER, exposureNo);
    }

    public List<TransitExposure> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitExposure> findByTransitRef(String transitRef) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitExposure> findByCountryCode3(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitExposure> findByQuantity(int quantity) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitExposure> findByCountryCode4(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitExposure> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitExposure> findByStatusCode(String statusCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitExposure> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitExposure> findByContainerCount2(int containerCount) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitExposure> findByTransitRef2(String transitRef) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitExposure> findByQuantity2(int quantity) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitExposure> findByQuantity3(int quantity) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitExposure> findByQuantity4(int quantity) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitExposure> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitExposure> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitExposure> findByExposureNo2(String exposureNo) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE EXPOSURE_NO = ?";
        return jdbc.query(sql, MAPPER, exposureNo);
    }

    public List<TransitExposure> findByCountryCode5(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitExposure> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitExposure> findByStatusCode2(String statusCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitExposure> findByStatusCode3(String statusCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitExposure> findByCountryCode6(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitExposure> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitExposure> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitExposure> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitExposure> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitExposure> findByPriority(int priority) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitExposure> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitExposure> findByContainerCount3(int containerCount) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitExposure> findByStatusCode4(String statusCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitExposure> findByQuantity5(int quantity) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitExposure> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitExposure> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitExposure> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitExposure> findByCountryCode7(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitExposure> findByTransitRef3(String transitRef) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitExposure> findByTransitRef4(String transitRef) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitExposure> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT EXPOSURE_NO, TRANSIT_REF, CURRENCY_CODE, PORT_OF_LOADING, CONTAINER_COUNT FROM ELW.TRANSIT_EXPOSURE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

}
