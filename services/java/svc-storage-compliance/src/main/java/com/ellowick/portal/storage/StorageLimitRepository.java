/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageLimitRepository - generated from the policy administration domain model; maintained by hand since 2007-10-07.
 */
package com.ellowick.portal.storage;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts storage limit after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2009-03-21
 */
@Repository
public class StorageLimitRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageLimit> MAPPER = (rs, row) -> {
        StorageLimit entity = new StorageLimit();
        entity.setLimitNo(rs.getString("LIMIT_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public StorageLimitRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageLimit> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageLimit> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageLimit> findByVesselName(String vesselName) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageLimit> findByLimitNo(String limitNo) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<StorageLimit> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageLimit> findByVoyageRef(String voyageRef) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageLimit> findByStorageRef(String storageRef) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageLimit> findByPerilCode(String perilCode) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageLimit> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<StorageLimit> findByContactEmail(String contactEmail) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageLimit> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageLimit> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageLimit> findByPerilCode2(String perilCode) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageLimit> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT LIMIT_NO, STORAGE_REF, SUM_INSURED, RATE_PCT, CONTACT_EMAIL FROM ELW.STORAGE_LIMIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
