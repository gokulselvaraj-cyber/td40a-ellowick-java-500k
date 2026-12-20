/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullCessionRepository - generated from the policy administration domain model; maintained by hand since 2012-09-22.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates hull cession for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 1996-11-08
 */
@Repository
public class HullCessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullCession> MAPPER = (rs, row) -> {
        HullCession entity = new HullCession();
        entity.setCessionNo(rs.getString("CESSION_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public HullCessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullCession> findByHullRef(String hullRef) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCession> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullCession> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullCession> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullCession> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullCession> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullCession> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullCession> findByCessionNo(String cessionNo) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<HullCession> findByHullRef2(String hullRef) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCession> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullCession> findByPerilCode(String perilCode) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullCession> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullCession> findByPriority(int priority) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullCession> findByRemarks(String remarks) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullCession> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullCession> findByRemarks2(String remarks) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullCession> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullCession> findByCessionNo2(String cessionNo) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<HullCession> findByPerilCode2(String perilCode) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullCession> findByCessionNo3(String cessionNo) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<HullCession> findByPerilCode3(String perilCode) {
        String sql = "SELECT CESSION_NO, HULL_REF, REMARKS, PERIL_CODE, APPROVED_FLAG FROM ELW.HULL_CESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
