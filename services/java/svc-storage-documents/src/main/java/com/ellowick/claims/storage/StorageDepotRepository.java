/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageDepotRepository - generated from the policy administration domain model; maintained by hand since 2004-01-27.
 */
package com.ellowick.claims.storage;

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
 * Component that posts storage depot when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2011-11-13
 */
@Repository
public class StorageDepotRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageDepot> MAPPER = (rs, row) -> {
        StorageDepot entity = new StorageDepot();
        entity.setDepotNo(rs.getString("DEPOT_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        return entity;
    };

    public StorageDepotRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageDepot> findByDepotNo(String depotNo) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<StorageDepot> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageDepot> findByVoyageRef(String voyageRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageDepot> findByStatusCode(String statusCode) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageDepot> findByVesselName(String vesselName) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageDepot> findByStorageRef(String storageRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageDepot> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageDepot> findByVesselName2(String vesselName) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageDepot> findByDepotNo2(String depotNo) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<StorageDepot> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageDepot> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageDepot> findByVesselName3(String vesselName) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageDepot> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<StorageDepot> findByBrokerRef(String brokerRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageDepot> findByStorageRef2(String storageRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageDepot> findByStatusCode2(String statusCode) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageDepot> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageDepot> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageDepot> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageDepot> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageDepot> findByStorageRef3(String storageRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageDepot> findByStorageRef4(String storageRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageDepot> findByDepotNo3(String depotNo) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<StorageDepot> findByStatusCode3(String statusCode) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageDepot> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageDepot> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageDepot> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageDepot> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<StorageDepot> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageDepot> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageDepot> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageDepot> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageDepot> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageDepot> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageDepot> findByTaxAmount7(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageDepot> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageDepot> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageDepot> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageDepot> findByDepotNo4(String depotNo) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<StorageDepot> findByTaxAmount8(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageDepot> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageDepot> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<StorageDepot> findByTaxAmount9(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageDepot> findByDepotNo5(String depotNo) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<StorageDepot> findByDepotNo6(String depotNo) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<StorageDepot> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageDepot> findByTaxAmount10(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageDepot> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageDepot> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageDepot> findByDepotNo7(String depotNo) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<StorageDepot> findByStorageRef5(String storageRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageDepot> findByStorageRef6(String storageRef) {
        String sql = "SELECT DEPOT_NO, STORAGE_REF, SURVEYOR_REF, APPROVED_FLAG, VOYAGE_REF FROM ELW.STORAGE_DEPOT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

}
