/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageRenewalRepository - generated from the policy administration domain model; maintained by hand since 2010-11-03.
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
 * Component that loads storage renewal after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2016-09-15
 */
@Repository
public class StorageRenewalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageRenewal> MAPPER = (rs, row) -> {
        StorageRenewal entity = new StorageRenewal();
        entity.setRenewalNo(rs.getString("RENEWAL_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public StorageRenewalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageRenewal> findByContainerCount(int containerCount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageRenewal> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageRenewal> findByRenewalNo(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<StorageRenewal> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageRenewal> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageRenewal> findByVoyageRef(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageRenewal> findByRenewalNo2(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<StorageRenewal> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageRenewal> findByCountryCode(String countryCode) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRenewal> findByRenewalNo3(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<StorageRenewal> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageRenewal> findByStorageRef(String storageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageRenewal> findByStorageRef2(String storageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageRenewal> findByTreatyRef(String treatyRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRenewal> findByCountryCode2(String countryCode) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRenewal> findByCountryCode3(String countryCode) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRenewal> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageRenewal> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageRenewal> findByCargoClass(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageRenewal> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRenewal> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageRenewal> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageRenewal> findByContainerCount2(int containerCount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageRenewal> findByCountryCode4(String countryCode) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRenewal> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRenewal> findByRenewalNo4(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<StorageRenewal> findByLineCount(int lineCount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageRenewal> findByCargoClass2(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageRenewal> findByStorageRef3(String storageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageRenewal> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRenewal> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageRenewal> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageRenewal> findByStorageRef4(String storageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageRenewal> findByCargoClass3(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageRenewal> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageRenewal> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRenewal> findByStorageRef5(String storageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageRenewal> findByStorageRef6(String storageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageRenewal> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRenewal> findByLineCount2(int lineCount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageRenewal> findByCargoClass4(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageRenewal> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageRenewal> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageRenewal> findByCargoClass5(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageRenewal> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageRenewal> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageRenewal> findByCountryCode5(String countryCode) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageRenewal> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageRenewal> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageRenewal> findByContainerCount3(int containerCount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageRenewal> findByRenewalNo5(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<StorageRenewal> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageRenewal> findByStorageRef7(String storageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageRenewal> findByContainerCount4(int containerCount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageRenewal> findByLineCount3(int lineCount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageRenewal> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageRenewal> findByRenewalNo6(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<StorageRenewal> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageRenewal> findByRenewalNo7(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<StorageRenewal> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageRenewal> findByTreatyRef8(String treatyRef) {
        String sql = "SELECT RENEWAL_NO, STORAGE_REF, PORT_OF_LOADING, CONTAINER_COUNT, UPDATED_TS FROM ELW.STORAGE_RENEWAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

}
