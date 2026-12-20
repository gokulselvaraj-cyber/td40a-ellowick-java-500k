/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectLineslipRepository - generated from the policy administration domain model; maintained by hand since 2013-11-11.
 */
package com.ellowick.claims.project;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates project lineslip for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2013-11-21
 */
@Repository
public class ProjectLineslipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectLineslip> MAPPER = (rs, row) -> {
        ProjectLineslip entity = new ProjectLineslip();
        entity.setLineslipNo(rs.getString("LINESLIP_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        return entity;
    };

    public ProjectLineslipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectLineslip> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectLineslip> findByVesselName(String vesselName) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectLineslip> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectLineslip> findByQuantity(int quantity) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectLineslip> findByTreatyRef(String treatyRef) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectLineslip> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectLineslip> findByProjectRef(String projectRef) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectLineslip> findByCargoClass(String cargoClass) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectLineslip> findByBrokerRef(String brokerRef) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectLineslip> findByCargoClass2(String cargoClass) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectLineslip> findByVesselName2(String vesselName) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectLineslip> findByLineslipNo(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<ProjectLineslip> findByVoyageRef(String voyageRef) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectLineslip> findByProjectRef2(String projectRef) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectLineslip> findByLineslipNo2(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<ProjectLineslip> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectLineslip> findByVesselName3(String vesselName) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectLineslip> findByQuantity2(int quantity) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectLineslip> findByLineslipNo3(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<ProjectLineslip> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectLineslip> findByLineslipNo4(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<ProjectLineslip> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectLineslip> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectLineslip> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectLineslip> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectLineslip> findByCargoClass3(String cargoClass) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectLineslip> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectLineslip> findByLineslipNo5(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<ProjectLineslip> findByQuantity3(int quantity) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectLineslip> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectLineslip> findByVesselName4(String vesselName) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectLineslip> findByProjectRef3(String projectRef) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectLineslip> findByLineslipNo6(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, PROJECT_REF, CANCELLED_FLAG, QUANTITY, VOYAGE_REF FROM ELW.PROJECT_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

}
