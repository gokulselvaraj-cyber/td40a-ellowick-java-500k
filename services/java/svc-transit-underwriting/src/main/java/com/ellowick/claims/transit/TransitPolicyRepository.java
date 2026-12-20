/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitPolicyRepository - generated from the policy administration domain model; maintained by hand since 2020-11-27.
 */
package com.ellowick.claims.transit;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on transit policy so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 1994-02-13
 */
@Repository
public class TransitPolicyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitPolicy> MAPPER = (rs, row) -> {
        TransitPolicy entity = new TransitPolicy();
        entity.setPolicyNo(rs.getString("POLICY_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        return entity;
    };

    public TransitPolicyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitPolicy> findByTransitRef(String transitRef) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPolicy> findByVoyageRef(String voyageRef) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitPolicy> findByTransitRef2(String transitRef) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPolicy> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitPolicy> findByStatusCode(String statusCode) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitPolicy> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitPolicy> findByCountryCode(String countryCode) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitPolicy> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitPolicy> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitPolicy> findByStatusCode2(String statusCode) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitPolicy> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitPolicy> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitPolicy> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitPolicy> findByPolicyNo(String policyNo) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<TransitPolicy> findByCreatedBy(String createdBy) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitPolicy> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT POLICY_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, RATE_PCT FROM ELW.TRANSIT_POLICY WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
