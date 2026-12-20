/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandExclusionRepository - generated from the policy administration domain model; maintained by hand since 2007-10-09.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates inland exclusion for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2021-06-16
 */
@Repository
public class InlandExclusionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandExclusion> MAPPER = (rs, row) -> {
        InlandExclusion entity = new InlandExclusion();
        entity.setExclusionNo(rs.getString("EXCLUSION_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public InlandExclusionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandExclusion> findByBrokerRef(String brokerRef) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandExclusion> findByStatusCode(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandExclusion> findByExclusionNo(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<InlandExclusion> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandExclusion> findByCountryCode(String countryCode) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandExclusion> findByPriority(int priority) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandExclusion> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandExclusion> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandExclusion> findByStatusCode2(String statusCode) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandExclusion> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandExclusion> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandExclusion> findByExclusionNo2(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<InlandExclusion> findByPriority2(int priority) {
        String sql = "SELECT EXCLUSION_NO, INLAND_REF, SURVEYOR_REF, PRIORITY, CURRENCY_CODE FROM ELW.INLAND_EXCLUSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
