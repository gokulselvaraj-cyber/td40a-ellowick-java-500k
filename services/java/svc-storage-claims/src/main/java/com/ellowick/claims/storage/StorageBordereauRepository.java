/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageBordereauRepository - generated from the policy administration domain model; maintained by hand since 2011-02-23.
 */
package com.ellowick.claims.storage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives storage bordereau for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2005-04-10
 */
@Repository
public class StorageBordereauRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageBordereau> MAPPER = (rs, row) -> {
        StorageBordereau entity = new StorageBordereau();
        entity.setBordereauNo(rs.getString("BORDEREAU_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public StorageBordereauRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageBordereau> findByVesselName(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageBordereau> findByLineCount(int lineCount) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageBordereau> findByBordereauNo(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<StorageBordereau> findByLineCount2(int lineCount) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageBordereau> findByVesselName2(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageBordereau> findByBordereauNo2(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<StorageBordereau> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<StorageBordereau> findByContainerCount(int containerCount) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageBordereau> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageBordereau> findByRemarks(String remarks) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageBordereau> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageBordereau> findByInsuredName(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageBordereau> findByInsuredName2(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageBordereau> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageBordereau> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<StorageBordereau> findByBordereauNo3(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<StorageBordereau> findByVesselName3(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<StorageBordereau> findByInsuredName3(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageBordereau> findByContainerCount2(int containerCount) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageBordereau> findByVoyageRef(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageBordereau> findByInsuredName4(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageBordereau> findByStorageRef(String storageRef) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageBordereau> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageBordereau> findByInsuredName5(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, STORAGE_REF, VESSEL_NAME, LINE_COUNT, PORT_OF_DISCHARGE FROM ELW.STORAGE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

}
