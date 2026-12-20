/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullDeductibleRepository - generated from the policy administration domain model; maintained by hand since 1999-06-19.
 */
package com.ellowick.portal.hull;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates hull deductible for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2024-11-07
 */
@Repository
public class HullDeductibleRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullDeductible> MAPPER = (rs, row) -> {
        HullDeductible entity = new HullDeductible();
        entity.setDeductibleNo(rs.getString("DEDUCTIBLE_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public HullDeductibleRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullDeductible> findByRemarks(String remarks) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullDeductible> findByPerilCode(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullDeductible> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullDeductible> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDeductible> findByVesselName(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullDeductible> findByQuantity(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullDeductible> findByVesselName2(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullDeductible> findByQuantity2(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullDeductible> findByVesselName3(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullDeductible> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullDeductible> findByQuantity3(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullDeductible> findByQuantity4(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullDeductible> findByPerilCode2(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullDeductible> findByPriority(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullDeductible> findByVesselName4(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullDeductible> findByDeductibleNo(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<HullDeductible> findByInsuredName(String insuredName) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullDeductible> findByVesselName5(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullDeductible> findByLineCount(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullDeductible> findByDeductibleNo2(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<HullDeductible> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDeductible> findByHullRef(String hullRef) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDeductible> findByHullRef2(String hullRef) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDeductible> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullDeductible> findByRemarks2(String remarks) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullDeductible> findByQuantity5(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullDeductible> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullDeductible> findByQuantity6(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullDeductible> findByPerilCode3(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullDeductible> findByPriority2(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullDeductible> findByQuantity7(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullDeductible> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullDeductible> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullDeductible> findByLineCount2(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullDeductible> findByPriority3(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullDeductible> findByPriority4(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullDeductible> findByHullRef3(String hullRef) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDeductible> findByQuantity8(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullDeductible> findByHullRef4(String hullRef) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDeductible> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDeductible> findByVesselName6(String vesselName) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullDeductible> findByLineCount3(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullDeductible> findByInsuredName2(String insuredName) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullDeductible> findByInsuredName3(String insuredName) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullDeductible> findByHullRef5(String hullRef) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDeductible> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullDeductible> findByPerilCode4(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullDeductible> findByPriority5(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullDeductible> findByDeductibleNo3(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<HullDeductible> findByRemarks3(String remarks) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullDeductible> findByInsuredName4(String insuredName) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullDeductible> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullDeductible> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDeductible> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDeductible> findByRemarks4(String remarks) {
        String sql = "SELECT DEDUCTIBLE_NO, HULL_REF, PERIL_CODE, INSURED_NAME, EXPIRY_DATE FROM ELW.HULL_DEDUCTIBLE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
