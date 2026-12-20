/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StoragePortRepository - generated from the policy administration domain model; maintained by hand since 2018-06-24.
 */
package com.ellowick.portal.storage;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags storage port once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 1999-06-08
 */
@Repository
public class StoragePortRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StoragePort> MAPPER = (rs, row) -> {
        StoragePort entity = new StoragePort();
        entity.setPortNo(rs.getString("PORT_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public StoragePortRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StoragePort> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StoragePort> findByTreatyRef(String treatyRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StoragePort> findByCountryCode(String countryCode) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StoragePort> findByPortNo(String portNo) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<StoragePort> findByCargoClass(String cargoClass) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StoragePort> findByCreatedBy(String createdBy) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StoragePort> findByCargoClass2(String cargoClass) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StoragePort> findByCountryCode2(String countryCode) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StoragePort> findByCountryCode3(String countryCode) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StoragePort> findByVoyageRef(String voyageRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StoragePort> findByContactEmail(String contactEmail) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StoragePort> findByCountryCode4(String countryCode) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StoragePort> findByCargoClass3(String cargoClass) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StoragePort> findByContactEmail2(String contactEmail) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StoragePort> findByPortNo2(String portNo) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<StoragePort> findByQuantity(int quantity) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StoragePort> findByCreatedBy2(String createdBy) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StoragePort> findByInsuredName(String insuredName) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StoragePort> findByPortNo3(String portNo) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<StoragePort> findByCreatedBy3(String createdBy) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StoragePort> findByCargoClass4(String cargoClass) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StoragePort> findByPortNo4(String portNo) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<StoragePort> findByCreatedBy4(String createdBy) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StoragePort> findByCargoClass5(String cargoClass) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StoragePort> findByInsuredName2(String insuredName) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StoragePort> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StoragePort> findByContactEmail3(String contactEmail) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StoragePort> findByPortNo5(String portNo) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<StoragePort> findByCargoClass6(String cargoClass) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StoragePort> findByCreatedBy5(String createdBy) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StoragePort> findByCreatedBy6(String createdBy) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StoragePort> findByPortNo6(String portNo) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<StoragePort> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StoragePort> findByCountryCode5(String countryCode) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StoragePort> findByStorageRef(String storageRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StoragePort> findByPortNo7(String portNo) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<StoragePort> findByPortNo8(String portNo) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<StoragePort> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StoragePort> findByCountryCode6(String countryCode) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StoragePort> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StoragePort> findByInsuredName3(String insuredName) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StoragePort> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StoragePort> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StoragePort> findByStorageRef2(String storageRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StoragePort> findByContactEmail4(String contactEmail) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StoragePort> findByCountryCode7(String countryCode) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StoragePort> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StoragePort> findByInsuredName4(String insuredName) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StoragePort> findByQuantity2(int quantity) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StoragePort> findByQuantity3(int quantity) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StoragePort> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StoragePort> findByInsuredName5(String insuredName) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StoragePort> findByStorageRef3(String storageRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StoragePort> findByCreatedBy7(String createdBy) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StoragePort> findByQuantity4(int quantity) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StoragePort> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StoragePort> findByCreatedBy8(String createdBy) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StoragePort> findByCargoClass7(String cargoClass) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StoragePort> findByStorageRef4(String storageRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StoragePort> findByStorageRef5(String storageRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StoragePort> findByStorageRef6(String storageRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StoragePort> findByCargoClass8(String cargoClass) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StoragePort> findByInsuredName6(String insuredName) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StoragePort> findByPortNo9(String portNo) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<StoragePort> findByInsuredName7(String insuredName) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StoragePort> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StoragePort> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StoragePort> findByCargoClass9(String cargoClass) {
        String sql = "SELECT PORT_NO, STORAGE_REF, COUNTRY_CODE, UPDATED_TS, CREATED_BY FROM ELW.STORAGE_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

}
