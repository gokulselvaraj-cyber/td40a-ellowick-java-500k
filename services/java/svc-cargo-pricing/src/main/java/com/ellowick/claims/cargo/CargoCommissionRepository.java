/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoCommissionRepository - generated from the policy administration domain model; maintained by hand since 2017-03-05.
 */
package com.ellowick.claims.cargo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives cargo commission after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2016-06-20
 */
@Repository
public class CargoCommissionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoCommission> MAPPER = (rs, row) -> {
        CargoCommission entity = new CargoCommission();
        entity.setCommissionNo(rs.getString("COMMISSION_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public CargoCommissionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoCommission> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCommission> findByCountryCode(String countryCode) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoCommission> findByInsuredName(String insuredName) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoCommission> findByContainerCount(int containerCount) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoCommission> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoCommission> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCommission> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCommission> findByCommissionNo(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<CargoCommission> findByQuantity(int quantity) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoCommission> findByPerilCode(String perilCode) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoCommission> findByContainerCount2(int containerCount) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoCommission> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCommission> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoCommission> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoCommission> findByVesselName(String vesselName) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoCommission> findByInsuredName2(String insuredName) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoCommission> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoCommission> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoCommission> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoCommission> findByCountryCode2(String countryCode) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoCommission> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoCommission> findByPerilCode2(String perilCode) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoCommission> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCommission> findByQuantity2(int quantity) {
        String sql = "SELECT COMMISSION_NO, CARGO_REF, INSURED_NAME, EXPIRY_DATE, VESSEL_NAME FROM ELW.CARGO_COMMISSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
