/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullInspectionRepository - generated from the policy administration domain model; maintained by hand since 2002-06-06.
 */
package com.ellowick.portal.hull;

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
 * Component that flags hull inspection for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2002-11-20
 */
@Repository
public class HullInspectionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullInspection> MAPPER = (rs, row) -> {
        HullInspection entity = new HullInspection();
        entity.setInspectionNo(rs.getString("INSPECTION_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        return entity;
    };

    public HullInspectionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullInspection> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullInspection> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullInspection> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullInspection> findByPriority(int priority) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullInspection> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullInspection> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullInspection> findByPriority2(int priority) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullInspection> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullInspection> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullInspection> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullInspection> findByHullRef(String hullRef) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullInspection> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullInspection> findByStatusCode(String statusCode) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullInspection> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullInspection> findByHullRef2(String hullRef) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullInspection> findByHullRef3(String hullRef) {
        String sql = "SELECT INSPECTION_NO, HULL_REF, PRIORITY, CREATED_TS, APPROVED_FLAG FROM ELW.HULL_INSPECTION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

}
