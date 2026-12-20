/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityCoverageRepository - generated from the policy administration domain model; maintained by hand since 2012-03-24.
 */
package com.ellowick.claims.liability;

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
 * Component that approves liability coverage when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2004-02-24
 */
@Repository
public class LiabilityCoverageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityCoverage> MAPPER = (rs, row) -> {
        LiabilityCoverage entity = new LiabilityCoverage();
        entity.setCoverageNo(rs.getString("COVERAGE_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public LiabilityCoverageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityCoverage> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityCoverage> findByStatusCode(String statusCode) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityCoverage> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCoverage> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityCoverage> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCoverage> findByRemarks(String remarks) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityCoverage> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<LiabilityCoverage> findByBrokerRef(String brokerRef) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCoverage> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCoverage> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCoverage> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<LiabilityCoverage> findByVoyageRef(String voyageRef) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityCoverage> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCoverage> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCoverage> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCoverage> findByRemarks2(String remarks) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityCoverage> findByRemarks3(String remarks) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityCoverage> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCoverage> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityCoverage> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCoverage> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<LiabilityCoverage> findByStatusCode2(String statusCode) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityCoverage> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCoverage> findByCoverageNo(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<LiabilityCoverage> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityCoverage> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT COVERAGE_NO, LIABILITY_REF, EFFECTIVE_DATE, REMARKS, STATUS_CODE FROM ELW.LIABILITY_COVERAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

}
