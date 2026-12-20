/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullContainerRepository - generated from the policy administration domain model; maintained by hand since 1996-04-20.
 */
package com.ellowick.portal.hull;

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
 * Component that extracts hull container once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2009-03-05
 */
@Repository
public class HullContainerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullContainer> MAPPER = (rs, row) -> {
        HullContainer entity = new HullContainer();
        entity.setContainerNo(rs.getString("CONTAINER_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        return entity;
    };

    public HullContainerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullContainer> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullContainer> findByContactEmail(String contactEmail) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullContainer> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullContainer> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullContainer> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullContainer> findByContainerNo(String containerNo) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<HullContainer> findByQuantity(int quantity) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullContainer> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullContainer> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullContainer> findByVesselName(String vesselName) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullContainer> findByQuantity2(int quantity) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullContainer> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullContainer> findByQuantity3(int quantity) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullContainer> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullContainer> findByHullRef(String hullRef) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullContainer> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullContainer> findByVesselName2(String vesselName) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullContainer> findByQuantity4(int quantity) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullContainer> findByQuantity5(int quantity) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullContainer> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullContainer> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullContainer> findByHullRef2(String hullRef) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullContainer> findByVesselName3(String vesselName) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullContainer> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullContainer> findByQuantity6(int quantity) {
        String sql = "SELECT CONTAINER_NO, HULL_REF, QUANTITY, CONTACT_EMAIL, VESSEL_NAME FROM ELW.HULL_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
