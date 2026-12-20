/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceCoverageRepository - generated from the policy administration domain model; maintained by hand since 2017-05-06.
 */
package com.ellowick.claims.reinsurance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses reinsurance coverage for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2022-06-23
 */
@Repository
public class ReinsuranceCoverageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceCoverage> MAPPER = (rs, row) -> {
        ReinsuranceCoverage entity = new ReinsuranceCoverage();
        entity.setCoverageNo(rs.getString("COVERAGE_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public ReinsuranceCoverageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceCoverage> findByTreatyRef(String treatyRef) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceCoverage> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceCoverage> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceCoverage> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceCoverage> findByPriority(int priority) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceCoverage> findByStatusCode(String statusCode) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceCoverage> findByPriority2(int priority) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceCoverage> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceCoverage> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ReinsuranceCoverage> findByPriority3(int priority) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceCoverage> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceCoverage> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceCoverage> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceCoverage> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceCoverage> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceCoverage> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceCoverage> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceCoverage> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ReinsuranceCoverage> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceCoverage> findByCreatedBy(String createdBy) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceCoverage> findByCreatedBy2(String createdBy) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceCoverage> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceCoverage> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceCoverage> findByStatusCode2(String statusCode) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceCoverage> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceCoverage> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceCoverage> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT COVERAGE_NO, REINSURANCE_REF, APPROVED_FLAG, PORT_OF_LOADING, GROSS_AMOUNT FROM ELW.REINSURANCE_COVERAGE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
