/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceCommissionRepository - generated from the policy administration domain model; maintained by hand since 2009-10-21.
 */
package com.ellowick.claims.reinsurance;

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
 * Component that allocates reinsurance commission when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2011-12-07
 */
@Repository
public class ReinsuranceCommissionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceCommission> MAPPER = (rs, row) -> {
        ReinsuranceCommission entity = new ReinsuranceCommission();
        entity.setCommissionNo(rs.getString("COMMISSION_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public ReinsuranceCommissionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceCommission> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceCommission> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ReinsuranceCommission> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceCommission> findByCommissionNo(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<ReinsuranceCommission> findByCreatedBy(String createdBy) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceCommission> findByPerilCode(String perilCode) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceCommission> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceCommission> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceCommission> findByCreatedBy2(String createdBy) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceCommission> findByCommissionNo2(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<ReinsuranceCommission> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ReinsuranceCommission> findByPerilCode2(String perilCode) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceCommission> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceCommission> findByCommissionNo3(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<ReinsuranceCommission> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceCommission> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceCommission> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceCommission> findByCommissionNo4(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<ReinsuranceCommission> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceCommission> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceCommission> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceCommission> findByCommissionNo5(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<ReinsuranceCommission> findByTreatyRef(String treatyRef) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceCommission> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceCommission> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT COMMISSION_NO, REINSURANCE_REF, RATE_PCT, CREATED_BY, SETTLEMENT_DATE FROM ELW.REINSURANCE_COMMISSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

}
