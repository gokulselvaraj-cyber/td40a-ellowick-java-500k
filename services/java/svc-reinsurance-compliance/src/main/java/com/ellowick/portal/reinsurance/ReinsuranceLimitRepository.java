/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceLimitRepository - generated from the policy administration domain model; maintained by hand since 1995-05-17.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives reinsurance limit for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2005-12-15
 */
@Repository
public class ReinsuranceLimitRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceLimit> MAPPER = (rs, row) -> {
        ReinsuranceLimit entity = new ReinsuranceLimit();
        entity.setLimitNo(rs.getString("LIMIT_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        return entity;
    };

    public ReinsuranceLimitRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceLimit> findByInsuredName(String insuredName) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceLimit> findByCreatedBy(String createdBy) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceLimit> findByPerilCode(String perilCode) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceLimit> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceLimit> findByLimitNo(String limitNo) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<ReinsuranceLimit> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceLimit> findByCreatedBy2(String createdBy) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceLimit> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceLimit> findByLimitNo2(String limitNo) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<ReinsuranceLimit> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceLimit> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceLimit> findByCreatedBy3(String createdBy) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceLimit> findByPerilCode2(String perilCode) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceLimit> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceLimit> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceLimit> findByLimitNo3(String limitNo) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<ReinsuranceLimit> findByPerilCode3(String perilCode) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceLimit> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceLimit> findByLimitNo4(String limitNo) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<ReinsuranceLimit> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceLimit> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceLimit> findByPerilCode4(String perilCode) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceLimit> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceLimit> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceLimit> findByPerilCode5(String perilCode) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceLimit> findByVoyageRef(String voyageRef) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ReinsuranceLimit> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceLimit> findByLimitNo5(String limitNo) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<ReinsuranceLimit> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceLimit> findByInsuredName2(String insuredName) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceLimit> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceLimit> findByInsuredName3(String insuredName) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceLimit> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceLimit> findByCreatedBy4(String createdBy) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceLimit> findByInsuredName4(String insuredName) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceLimit> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceLimit> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceLimit> findByReinsuranceRef5(String reinsuranceRef) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceLimit> findByCreatedBy5(String createdBy) {
        String sql = "SELECT LIMIT_NO, REINSURANCE_REF, VOYAGE_REF, PORT_OF_DISCHARGE, CREATED_BY FROM ELW.REINSURANCE_LIMIT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
