/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceRecoveryRepository - generated from the policy administration domain model; maintained by hand since 1994-06-05.
 */
package com.ellowick.portal.reinsurance;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives reinsurance recovery when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 1995-09-11
 */
@Repository
public class ReinsuranceRecoveryRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceRecovery> MAPPER = (rs, row) -> {
        ReinsuranceRecovery entity = new ReinsuranceRecovery();
        entity.setRecoveryNo(rs.getString("RECOVERY_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public ReinsuranceRecoveryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceRecovery> findByVesselName(String vesselName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRecovery> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsuranceRecovery> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceRecovery> findByInsuredName(String insuredName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceRecovery> findByVesselName2(String vesselName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRecovery> findByRemarks(String remarks) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceRecovery> findByRemarks2(String remarks) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceRecovery> findByInsuredName2(String insuredName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceRecovery> findByLineCount(int lineCount) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ReinsuranceRecovery> findByPriority(int priority) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceRecovery> findByPriority2(int priority) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceRecovery> findByVesselName3(String vesselName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRecovery> findByRemarks3(String remarks) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceRecovery> findByVesselName4(String vesselName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRecovery> findByVesselName5(String vesselName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRecovery> findByRemarks4(String remarks) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceRecovery> findByVesselName6(String vesselName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRecovery> findByVesselName7(String vesselName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRecovery> findByInsuredName3(String insuredName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceRecovery> findByVesselName8(String vesselName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRecovery> findByRemarks5(String remarks) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceRecovery> findByInsuredName4(String insuredName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceRecovery> findByPriority3(int priority) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceRecovery> findByVesselName9(String vesselName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRecovery> findByInsuredName5(String insuredName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceRecovery> findByVesselName10(String vesselName) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRecovery> findByPriority4(int priority) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceRecovery> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT RECOVERY_NO, REINSURANCE_REF, EXPIRY_DATE, PRIORITY, LINE_COUNT FROM ELW.REINSURANCE_RECOVERY WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

}
