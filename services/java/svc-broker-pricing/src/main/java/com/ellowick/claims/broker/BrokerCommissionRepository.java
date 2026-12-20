/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerCommissionRepository - generated from the policy administration domain model; maintained by hand since 2014-05-03.
 */
package com.ellowick.claims.broker;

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
 * Component that validates broker commission for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2022-08-21
 */
@Repository
public class BrokerCommissionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerCommission> MAPPER = (rs, row) -> {
        BrokerCommission entity = new BrokerCommission();
        entity.setCommissionNo(rs.getString("COMMISSION_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public BrokerCommissionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerCommission> findByCountryCode(String countryCode) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerCommission> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerCommission> findByCargoClass(String cargoClass) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerCommission> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerCommission> findByCountryCode2(String countryCode) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerCommission> findByCommissionNo(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<BrokerCommission> findByCommissionNo2(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<BrokerCommission> findByRemarks(String remarks) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCommission> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerCommission> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerCommission> findByCargoClass2(String cargoClass) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerCommission> findByCargoClass3(String cargoClass) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerCommission> findByCommissionNo3(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<BrokerCommission> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerCommission> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerCommission> findByCommissionNo4(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<BrokerCommission> findByCreatedBy(String createdBy) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerCommission> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerCommission> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerCommission> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerCommission> findByCreatedBy2(String createdBy) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerCommission> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerCommission> findByRemarks2(String remarks) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCommission> findByCreatedBy3(String createdBy) {
        String sql = "SELECT COMMISSION_NO, BROKER_REF, RESERVE_AMOUNT, COUNTRY_CODE, PORT_OF_DISCHARGE FROM ELW.BROKER_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
