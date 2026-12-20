/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageEndorsementRepository - generated from the policy administration domain model; maintained by hand since 2022-06-07.
 */
package com.ellowick.portal.storage;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches storage endorsement when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2016-12-10
 */
@Repository
public class StorageEndorsementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageEndorsement> MAPPER = (rs, row) -> {
        StorageEndorsement entity = new StorageEndorsement();
        entity.setEndorsementNo(rs.getString("ENDORSEMENT_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public StorageEndorsementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageEndorsement> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT ENDORSEMENT_NO, STORAGE_REF, LIEN_FLAG, CURRENCY_CODE, RESERVE_AMOUNT FROM ELW.STORAGE_ENDORSEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageEndorsement> findByStorageRef(String storageRef) {
        String sql = "SELECT ENDORSEMENT_NO, STORAGE_REF, LIEN_FLAG, CURRENCY_CODE, RESERVE_AMOUNT FROM ELW.STORAGE_ENDORSEMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageEndorsement> findByPriority(int priority) {
        String sql = "SELECT ENDORSEMENT_NO, STORAGE_REF, LIEN_FLAG, CURRENCY_CODE, RESERVE_AMOUNT FROM ELW.STORAGE_ENDORSEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageEndorsement> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT ENDORSEMENT_NO, STORAGE_REF, LIEN_FLAG, CURRENCY_CODE, RESERVE_AMOUNT FROM ELW.STORAGE_ENDORSEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageEndorsement> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT ENDORSEMENT_NO, STORAGE_REF, LIEN_FLAG, CURRENCY_CODE, RESERVE_AMOUNT FROM ELW.STORAGE_ENDORSEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageEndorsement> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT ENDORSEMENT_NO, STORAGE_REF, LIEN_FLAG, CURRENCY_CODE, RESERVE_AMOUNT FROM ELW.STORAGE_ENDORSEMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageEndorsement> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT ENDORSEMENT_NO, STORAGE_REF, LIEN_FLAG, CURRENCY_CODE, RESERVE_AMOUNT FROM ELW.STORAGE_ENDORSEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageEndorsement> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT ENDORSEMENT_NO, STORAGE_REF, LIEN_FLAG, CURRENCY_CODE, RESERVE_AMOUNT FROM ELW.STORAGE_ENDORSEMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageEndorsement> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT ENDORSEMENT_NO, STORAGE_REF, LIEN_FLAG, CURRENCY_CODE, RESERVE_AMOUNT FROM ELW.STORAGE_ENDORSEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageEndorsement> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT ENDORSEMENT_NO, STORAGE_REF, LIEN_FLAG, CURRENCY_CODE, RESERVE_AMOUNT FROM ELW.STORAGE_ENDORSEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageEndorsement> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT ENDORSEMENT_NO, STORAGE_REF, LIEN_FLAG, CURRENCY_CODE, RESERVE_AMOUNT FROM ELW.STORAGE_ENDORSEMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

}
