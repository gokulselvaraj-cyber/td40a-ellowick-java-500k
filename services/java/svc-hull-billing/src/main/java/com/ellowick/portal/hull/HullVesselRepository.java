/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullVesselRepository - generated from the policy administration domain model; maintained by hand since 1998-04-21.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates hull vessel once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2003-09-09
 */
@Repository
public class HullVesselRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullVessel> MAPPER = (rs, row) -> {
        HullVessel entity = new HullVessel();
        entity.setVesselNo(rs.getString("VESSEL_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public HullVesselRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullVessel> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullVessel> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullVessel> findByBrokerRef(String brokerRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullVessel> findByHullRef(String hullRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullVessel> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullVessel> findByVoyageRef(String voyageRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullVessel> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullVessel> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullVessel> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullVessel> findByHullRef2(String hullRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullVessel> findByVesselNo(String vesselNo) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<HullVessel> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullVessel> findByCreatedBy(String createdBy) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullVessel> findByCreatedBy2(String createdBy) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullVessel> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullVessel> findByVesselNo2(String vesselNo) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<HullVessel> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullVessel> findByHullRef3(String hullRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullVessel> findByCreatedBy3(String createdBy) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullVessel> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullVessel> findByCreatedBy4(String createdBy) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullVessel> findByContainerCount(int containerCount) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullVessel> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullVessel> findByHullRef4(String hullRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullVessel> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullVessel> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullVessel> findByVesselNo3(String vesselNo) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<HullVessel> findByHullRef5(String hullRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullVessel> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullVessel> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullVessel> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullVessel> findByHullRef6(String hullRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullVessel> findByCreatedBy5(String createdBy) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullVessel> findByVesselNo4(String vesselNo) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<HullVessel> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullVessel> findByContainerCount2(int containerCount) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullVessel> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullVessel> findByContainerCount3(int containerCount) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullVessel> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullVessel> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullVessel> findByHullRef7(String hullRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullVessel> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullVessel> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT VESSEL_NO, HULL_REF, RATE_PCT, GROSS_WEIGHT_KG, CREATED_BY FROM ELW.HULL_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

}
