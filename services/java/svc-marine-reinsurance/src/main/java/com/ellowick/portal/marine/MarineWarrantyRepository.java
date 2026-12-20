/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineWarrantyRepository - generated from the policy administration domain model; maintained by hand since 2022-07-05.
 */
package com.ellowick.portal.marine;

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
 * Component that posts marine warranty after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2011-01-12
 */
@Repository
public class MarineWarrantyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineWarranty> MAPPER = (rs, row) -> {
        MarineWarranty entity = new MarineWarranty();
        entity.setWarrantyNo(rs.getString("WARRANTY_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public MarineWarrantyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineWarranty> findByStatusCode(String statusCode) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineWarranty> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineWarranty> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineWarranty> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineWarranty> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineWarranty> findByPerilCode(String perilCode) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineWarranty> findByWarrantyNo(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<MarineWarranty> findByMarineRef(String marineRef) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineWarranty> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineWarranty> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineWarranty> findByCargoClass(String cargoClass) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineWarranty> findByStatusCode2(String statusCode) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineWarranty> findByPerilCode2(String perilCode) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineWarranty> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineWarranty> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineWarranty> findByCargoClass2(String cargoClass) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineWarranty> findByPerilCode3(String perilCode) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineWarranty> findByPerilCode4(String perilCode) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineWarranty> findByBrokerRef(String brokerRef) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineWarranty> findByPerilCode5(String perilCode) {
        String sql = "SELECT WARRANTY_NO, MARINE_REF, GROSS_WEIGHT_KG, BROKER_REF, UPDATED_TS FROM ELW.MARINE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
