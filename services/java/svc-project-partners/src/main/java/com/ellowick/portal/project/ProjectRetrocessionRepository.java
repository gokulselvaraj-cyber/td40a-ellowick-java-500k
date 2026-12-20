/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectRetrocessionRepository - generated from the policy administration domain model; maintained by hand since 2014-04-03.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves project retrocession when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2000-07-07
 */
@Repository
public class ProjectRetrocessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectRetrocession> MAPPER = (rs, row) -> {
        ProjectRetrocession entity = new ProjectRetrocession();
        entity.setRetrocessionNo(rs.getString("RETROCESSION_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public ProjectRetrocessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectRetrocession> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectRetrocession> findByPerilCode(String perilCode) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectRetrocession> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectRetrocession> findByPriority(int priority) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectRetrocession> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectRetrocession> findByRetrocessionNo(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<ProjectRetrocession> findByPriority2(int priority) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectRetrocession> findByPerilCode2(String perilCode) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectRetrocession> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectRetrocession> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectRetrocession> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectRetrocession> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectRetrocession> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectRetrocession> findByPerilCode3(String perilCode) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectRetrocession> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectRetrocession> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectRetrocession> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectRetrocession> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectRetrocession> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectRetrocession> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectRetrocession> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectRetrocession> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectRetrocession> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectRetrocession> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectRetrocession> findByRetrocessionNo2(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<ProjectRetrocession> findByPortOfLoading7(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectRetrocession> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectRetrocession> findByRetrocessionNo3(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<ProjectRetrocession> findByRetrocessionNo4(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<ProjectRetrocession> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectRetrocession> findByProjectRef(String projectRef) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectRetrocession> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectRetrocession> findByPerilCode4(String perilCode) {
        String sql = "SELECT RETROCESSION_NO, PROJECT_REF, PERIL_CODE, RATE_PCT, CANCELLED_FLAG FROM ELW.PROJECT_RETROCESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
