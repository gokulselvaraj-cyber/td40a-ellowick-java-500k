/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitClauseRepository - generated from the policy administration domain model; maintained by hand since 2001-06-13.
 */
package com.ellowick.claims.transit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts transit clause for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2009-10-20
 */
@Repository
public class TransitClauseRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitClause> MAPPER = (rs, row) -> {
        TransitClause entity = new TransitClause();
        entity.setClauseNo(rs.getString("CLAUSE_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public TransitClauseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitClause> findByTransitRef(String transitRef) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitClause> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitClause> findByPriority(int priority) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitClause> findByCountryCode(String countryCode) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitClause> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitClause> findByTransitRef2(String transitRef) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitClause> findByPriority2(int priority) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitClause> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitClause> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitClause> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitClause> findByTransitRef3(String transitRef) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitClause> findByPriority3(int priority) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitClause> findByClauseNo(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<TransitClause> findByPriority4(int priority) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitClause> findByPriority5(int priority) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitClause> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT CLAUSE_NO, TRANSIT_REF, SURVEYOR_REF, COUNTRY_CODE, TAX_AMOUNT FROM ELW.TRANSIT_CLAUSE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
