/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectDepotRepository - generated from the policy administration domain model; maintained by hand since 2014-07-01.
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
 * Component that reconciles project depot ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2014-10-19
 */
@Repository
public class ProjectDepotRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectDepot> MAPPER = (rs, row) -> {
        ProjectDepot entity = new ProjectDepot();
        entity.setDepotNo(rs.getString("DEPOT_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public ProjectDepotRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectDepot> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectDepot> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectDepot> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectDepot> findByVoyageRef(String voyageRef) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectDepot> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectDepot> findByDepotNo(String depotNo) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ProjectDepot> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectDepot> findByDepotNo2(String depotNo) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ProjectDepot> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDepot> findByDepotNo3(String depotNo) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ProjectDepot> findByProjectRef(String projectRef) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectDepot> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectDepot> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDepot> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectDepot> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectDepot> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectDepot> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDepot> findByDepotNo4(String depotNo) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ProjectDepot> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectDepot> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDepot> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectDepot> findByDepotNo5(String depotNo) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ProjectDepot> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectDepot> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectDepot> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectDepot> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectDepot> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectDepot> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDepot> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDepot> findByPerilCode(String perilCode) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectDepot> findByDepotNo6(String depotNo) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ProjectDepot> findByProjectRef2(String projectRef) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectDepot> findByPerilCode2(String perilCode) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectDepot> findByPerilCode3(String perilCode) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectDepot> findByProjectRef3(String projectRef) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectDepot> findByDepotNo7(String depotNo) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ProjectDepot> findByDepotNo8(String depotNo) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ProjectDepot> findByDepotNo9(String depotNo) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ProjectDepot> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectDepot> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDepot> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectDepot> findByProjectRef4(String projectRef) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectDepot> findByDepotNo10(String depotNo) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ProjectDepot> findByPerilCode4(String perilCode) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectDepot> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDepot> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectDepot> findByPerilCode5(String perilCode) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectDepot> findByGrossAmount9(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDepot> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectDepot> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectDepot> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectDepot> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectDepot> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectDepot> findByNetAmount8(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectDepot> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectDepot> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectDepot> findByGrossAmount10(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDepot> findByGrossAmount11(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDepot> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectDepot> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectDepot> findByGrossAmount12(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectDepot> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectDepot> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectDepot> findByPerilCode6(String perilCode) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectDepot> findByProjectRef5(String projectRef) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectDepot> findByProjectRef6(String projectRef) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectDepot> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT DEPOT_NO, PROJECT_REF, APPROVED_FLAG, NET_AMOUNT, RESERVE_AMOUNT FROM ELW.PROJECT_DEPOT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

}
