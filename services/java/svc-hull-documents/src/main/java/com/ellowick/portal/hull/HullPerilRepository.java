/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullPerilRepository - generated from the policy administration domain model; maintained by hand since 2007-03-07.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives hull peril for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2020-03-01
 */
@Repository
public class HullPerilRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullPeril> MAPPER = (rs, row) -> {
        HullPeril entity = new HullPeril();
        entity.setPerilNo(rs.getString("PERIL_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public HullPerilRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullPeril> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullPeril> findByPerilNo(String perilNo) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<HullPeril> findByQuantity(int quantity) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullPeril> findByInsuredName(String insuredName) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullPeril> findByQuantity2(int quantity) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullPeril> findByContainerCount(int containerCount) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullPeril> findByHullRef(String hullRef) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullPeril> findByPriority(int priority) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullPeril> findByPerilCode(String perilCode) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullPeril> findByContainerCount2(int containerCount) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullPeril> findByPriority2(int priority) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullPeril> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullPeril> findByPerilNo2(String perilNo) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<HullPeril> findByContainerCount3(int containerCount) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullPeril> findByQuantity3(int quantity) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullPeril> findByInsuredName2(String insuredName) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullPeril> findByInsuredName3(String insuredName) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullPeril> findByContainerCount4(int containerCount) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullPeril> findByPriority3(int priority) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullPeril> findByQuantity4(int quantity) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullPeril> findByPriority4(int priority) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullPeril> findByPriority5(int priority) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullPeril> findByVesselName(String vesselName) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullPeril> findByVesselName2(String vesselName) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullPeril> findByVesselName3(String vesselName) {
        String sql = "SELECT PERIL_NO, HULL_REF, CONTAINER_COUNT, CREATED_TS, PRIORITY FROM ELW.HULL_PERIL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

}
