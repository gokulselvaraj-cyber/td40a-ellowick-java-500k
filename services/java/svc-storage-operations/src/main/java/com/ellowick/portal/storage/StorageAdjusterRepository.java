/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageAdjusterRepository - generated from the policy administration domain model; maintained by hand since 2019-05-01.
 */
package com.ellowick.portal.storage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses storage adjuster ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2005-06-26
 */
@Repository
public class StorageAdjusterRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageAdjuster> MAPPER = (rs, row) -> {
        StorageAdjuster entity = new StorageAdjuster();
        entity.setAdjusterNo(rs.getString("ADJUSTER_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        return entity;
    };

    public StorageAdjusterRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageAdjuster> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageAdjuster> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageAdjuster> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageAdjuster> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAdjuster> findByVoyageRef(String voyageRef) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageAdjuster> findByAdjusterNo(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<StorageAdjuster> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageAdjuster> findByCargoClass(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageAdjuster> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageAdjuster> findByCargoClass2(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageAdjuster> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageAdjuster> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageAdjuster> findByAdjusterNo2(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<StorageAdjuster> findByRemarks(String remarks) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageAdjuster> findByVesselName(String vesselName) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageAdjuster> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageAdjuster> findByVesselName2(String vesselName) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageAdjuster> findByRemarks2(String remarks) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageAdjuster> findByCountryCode(String countryCode) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageAdjuster> findByVesselName3(String vesselName) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageAdjuster> findByStatusCode(String statusCode) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageAdjuster> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAdjuster> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAdjuster> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageAdjuster> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAdjuster> findByCargoClass3(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageAdjuster> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageAdjuster> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageAdjuster> findByStatusCode2(String statusCode) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageAdjuster> findByCargoClass4(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageAdjuster> findByStatusCode3(String statusCode) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageAdjuster> findByCargoClass5(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageAdjuster> findByStorageRef(String storageRef) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAdjuster> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageAdjuster> findByAdjusterNo3(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<StorageAdjuster> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageAdjuster> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageAdjuster> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageAdjuster> findByStorageRef2(String storageRef) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAdjuster> findByVesselName4(String vesselName) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageAdjuster> findByAdjusterNo4(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<StorageAdjuster> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageAdjuster> findByRemarks3(String remarks) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageAdjuster> findByVesselName5(String vesselName) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageAdjuster> findByStatusCode4(String statusCode) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageAdjuster> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAdjuster> findByCountryCode2(String countryCode) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageAdjuster> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageAdjuster> findByAdjusterNo5(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<StorageAdjuster> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAdjuster> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageAdjuster> findByAdjusterNo6(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<StorageAdjuster> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageAdjuster> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageAdjuster> findByAdjusterNo7(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<StorageAdjuster> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageAdjuster> findByRemarks4(String remarks) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageAdjuster> findByStorageRef3(String storageRef) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageAdjuster> findByRemarks5(String remarks) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageAdjuster> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageAdjuster> findByAdjusterNo8(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<StorageAdjuster> findByAdjusterNo9(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, STORAGE_REF, PORT_OF_LOADING, LIEN_FLAG, CARGO_CLASS FROM ELW.STORAGE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

}
