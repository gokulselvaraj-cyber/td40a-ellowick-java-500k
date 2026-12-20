/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceLineslipRepository - generated from the policy administration domain model; maintained by hand since 2009-08-03.
 */
package com.ellowick.claims.reinsurance;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts reinsurance lineslip once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 1996-04-10
 */
@Repository
public class ReinsuranceLineslipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceLineslip> MAPPER = (rs, row) -> {
        ReinsuranceLineslip entity = new ReinsuranceLineslip();
        entity.setLineslipNo(rs.getString("LINESLIP_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public ReinsuranceLineslipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceLineslip> findByPriority(int priority) {
        String sql = "SELECT LINESLIP_NO, REINSURANCE_REF, BROKER_REF, TAX_AMOUNT, PRIORITY FROM ELW.REINSURANCE_LINESLIP WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceLineslip> findByLineCount(int lineCount) {
        String sql = "SELECT LINESLIP_NO, REINSURANCE_REF, BROKER_REF, TAX_AMOUNT, PRIORITY FROM ELW.REINSURANCE_LINESLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceLineslip> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT LINESLIP_NO, REINSURANCE_REF, BROKER_REF, TAX_AMOUNT, PRIORITY FROM ELW.REINSURANCE_LINESLIP WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceLineslip> findByLineslipNo(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, REINSURANCE_REF, BROKER_REF, TAX_AMOUNT, PRIORITY FROM ELW.REINSURANCE_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<ReinsuranceLineslip> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT LINESLIP_NO, REINSURANCE_REF, BROKER_REF, TAX_AMOUNT, PRIORITY FROM ELW.REINSURANCE_LINESLIP WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceLineslip> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT LINESLIP_NO, REINSURANCE_REF, BROKER_REF, TAX_AMOUNT, PRIORITY FROM ELW.REINSURANCE_LINESLIP WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceLineslip> findByCountryCode(String countryCode) {
        String sql = "SELECT LINESLIP_NO, REINSURANCE_REF, BROKER_REF, TAX_AMOUNT, PRIORITY FROM ELW.REINSURANCE_LINESLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceLineslip> findByBrokerRef(String brokerRef) {
        String sql = "SELECT LINESLIP_NO, REINSURANCE_REF, BROKER_REF, TAX_AMOUNT, PRIORITY FROM ELW.REINSURANCE_LINESLIP WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceLineslip> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT LINESLIP_NO, REINSURANCE_REF, BROKER_REF, TAX_AMOUNT, PRIORITY FROM ELW.REINSURANCE_LINESLIP WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceLineslip> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT LINESLIP_NO, REINSURANCE_REF, BROKER_REF, TAX_AMOUNT, PRIORITY FROM ELW.REINSURANCE_LINESLIP WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceLineslip> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT LINESLIP_NO, REINSURANCE_REF, BROKER_REF, TAX_AMOUNT, PRIORITY FROM ELW.REINSURANCE_LINESLIP WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
