/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageExposureRepository - generated from the policy administration domain model; maintained by hand since 2000-01-26.
 */
package com.ellowick.claims.storage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves storage exposure for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2004-08-26
 */
@Repository
public class StorageExposureRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageExposure> MAPPER = (rs, row) -> {
        StorageExposure entity = new StorageExposure();
        entity.setExposureNo(rs.getString("EXPOSURE_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public StorageExposureRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageExposure> findByCargoClass(String cargoClass) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageExposure> findByStorageRef(String storageRef) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExposure> findByExposureNo(String exposureNo) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE EXPOSURE_NO = ?";
        return jdbc.query(sql, MAPPER, exposureNo);
    }

    public List<StorageExposure> findByVesselName(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageExposure> findByPriority(int priority) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageExposure> findByCreatedBy(String createdBy) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExposure> findByCreatedBy2(String createdBy) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExposure> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageExposure> findByStorageRef2(String storageRef) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExposure> findByStorageRef3(String storageRef) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExposure> findByExposureNo2(String exposureNo) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE EXPOSURE_NO = ?";
        return jdbc.query(sql, MAPPER, exposureNo);
    }

    public List<StorageExposure> findByInsuredName(String insuredName) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExposure> findByContactEmail(String contactEmail) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageExposure> findByInsuredName2(String insuredName) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExposure> findByCountryCode(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageExposure> findByCargoClass2(String cargoClass) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageExposure> findByStorageRef4(String storageRef) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExposure> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageExposure> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageExposure> findByCargoClass3(String cargoClass) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageExposure> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageExposure> findByVesselName2(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageExposure> findByCreatedBy3(String createdBy) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExposure> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageExposure> findByExposureNo3(String exposureNo) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE EXPOSURE_NO = ?";
        return jdbc.query(sql, MAPPER, exposureNo);
    }

    public List<StorageExposure> findByStorageRef5(String storageRef) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExposure> findByVesselName3(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageExposure> findByPriority2(int priority) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageExposure> findByCountryCode2(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageExposure> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageExposure> findByStorageRef6(String storageRef) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExposure> findByCargoClass4(String cargoClass) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageExposure> findByPriority3(int priority) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageExposure> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageExposure> findByInsuredName3(String insuredName) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExposure> findByPriority4(int priority) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageExposure> findByInsuredName4(String insuredName) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExposure> findByCountryCode3(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageExposure> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageExposure> findByStorageRef7(String storageRef) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageExposure> findByCountryCode4(String countryCode) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageExposure> findByPriority5(int priority) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageExposure> findByInsuredName5(String insuredName) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExposure> findByInsuredName6(String insuredName) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageExposure> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageExposure> findByCreatedBy4(String createdBy) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExposure> findByCreatedBy5(String createdBy) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageExposure> findByCargoClass5(String cargoClass) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageExposure> findByCargoClass6(String cargoClass) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageExposure> findByVesselName4(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, STORAGE_REF, PORT_OF_LOADING, VESSEL_NAME, CONTACT_EMAIL FROM ELW.STORAGE_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

}
