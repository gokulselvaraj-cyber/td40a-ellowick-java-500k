/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityRecoveryRepository - generated from the policy administration domain model; maintained by hand since 2001-06-26.
 */
package com.ellowick.portal.liability;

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
 * Component that reconciles liability recovery when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2020-11-03
 */
@Repository
public class LiabilityRecoveryRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityRecovery> MAPPER = (rs, row) -> {
        LiabilityRecovery entity = new LiabilityRecovery();
        entity.setRecoveryNo(rs.getString("RECOVERY_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public LiabilityRecoveryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityRecovery> findByRecoveryNo(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<LiabilityRecovery> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityRecovery> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityRecovery> findByRecoveryNo2(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<LiabilityRecovery> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityRecovery> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityRecovery> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityRecovery> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityRecovery> findByPriority(int priority) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityRecovery> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityRecovery> findByCreatedBy(String createdBy) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityRecovery> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityRecovery> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityRecovery> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityRecovery> findByCreatedBy2(String createdBy) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityRecovery> findByPriority2(int priority) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityRecovery> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityRecovery> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityRecovery> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityRecovery> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityRecovery> findByRecoveryNo3(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<LiabilityRecovery> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityRecovery> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<LiabilityRecovery> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityRecovery> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityRecovery> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityRecovery> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT RECOVERY_NO, LIABILITY_REF, PORT_OF_LOADING, EFFECTIVE_DATE, UPDATED_TS FROM ELW.LIABILITY_RECOVERY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

}
