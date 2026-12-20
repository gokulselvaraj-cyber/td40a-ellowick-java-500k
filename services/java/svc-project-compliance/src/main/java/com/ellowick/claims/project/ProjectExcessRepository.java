/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectExcessRepository - generated from the policy administration domain model; maintained by hand since 2017-10-17.
 */
package com.ellowick.claims.project;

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
 * Component that reconciles project excess once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2006-06-11
 */
@Repository
public class ProjectExcessRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectExcess> MAPPER = (rs, row) -> {
        ProjectExcess entity = new ProjectExcess();
        entity.setExcessNo(rs.getString("EXCESS_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public ProjectExcessRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectExcess> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectExcess> findByInsuredName(String insuredName) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectExcess> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectExcess> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectExcess> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectExcess> findByExcessNo(String excessNo) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<ProjectExcess> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectExcess> findByContainerCount(int containerCount) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectExcess> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectExcess> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectExcess> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectExcess> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectExcess> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectExcess> findByProjectRef(String projectRef) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectExcess> findByStatusCode(String statusCode) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectExcess> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectExcess> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectExcess> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectExcess> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectExcess> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectExcess> findByExcessNo2(String excessNo) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<ProjectExcess> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT EXCESS_NO, PROJECT_REF, RATE_PCT, APPROVED_FLAG, CONTAINER_COUNT FROM ELW.PROJECT_EXCESS WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

}
