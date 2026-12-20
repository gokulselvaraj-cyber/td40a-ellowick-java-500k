/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageInsuredRepository - generated from the policy administration domain model; maintained by hand since 2014-06-05.
 */
package com.ellowick.claims.storage;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches storage insured for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 1995-10-02
 */
@Repository
public class StorageInsuredRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageInsured> MAPPER = (rs, row) -> {
        StorageInsured entity = new StorageInsured();
        entity.setInsuredNo(rs.getString("INSURED_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public StorageInsuredRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageInsured> findByContactEmail(String contactEmail) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageInsured> findByQuantity(int quantity) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageInsured> findByInsuredNo(String insuredNo) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<StorageInsured> findByStorageRef(String storageRef) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageInsured> findByInsuredNo2(String insuredNo) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<StorageInsured> findByQuantity2(int quantity) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageInsured> findByRemarks(String remarks) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageInsured> findByInsuredNo3(String insuredNo) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<StorageInsured> findByQuantity3(int quantity) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageInsured> findByRemarks2(String remarks) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageInsured> findByRemarks3(String remarks) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageInsured> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageInsured> findByInsuredNo4(String insuredNo) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<StorageInsured> findByQuantity4(int quantity) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageInsured> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageInsured> findByStorageRef2(String storageRef) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageInsured> findByStorageRef3(String storageRef) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageInsured> findByQuantity5(int quantity) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageInsured> findByCountryCode(String countryCode) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageInsured> findByQuantity6(int quantity) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageInsured> findByInsuredNo5(String insuredNo) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<StorageInsured> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, STORAGE_REF, REMARKS, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

}
