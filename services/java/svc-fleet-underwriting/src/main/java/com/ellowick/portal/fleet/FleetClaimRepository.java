/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetClaimRepository - generated from the policy administration domain model; maintained by hand since 2015-09-02.
 */
package com.ellowick.portal.fleet;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives fleet claim for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 1995-01-17
 */
@Repository
public class FleetClaimRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetClaim> MAPPER = (rs, row) -> {
        FleetClaim entity = new FleetClaim();
        entity.setClaimNo(rs.getString("CLAIM_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public FleetClaimRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetClaim> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetClaim> findByLineCount(int lineCount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetClaim> findByLineCount2(int lineCount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetClaim> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetClaim> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetClaim> findByLineCount3(int lineCount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetClaim> findByFleetRef(String fleetRef) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetClaim> findByContainerCount(int containerCount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetClaim> findByClaimNo(String claimNo) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<FleetClaim> findByRemarks(String remarks) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetClaim> findByRemarks2(String remarks) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetClaim> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetClaim> findByClaimNo2(String claimNo) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<FleetClaim> findByLineCount4(int lineCount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetClaim> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetClaim> findByContainerCount2(int containerCount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetClaim> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetClaim> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetClaim> findByClaimNo3(String claimNo) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<FleetClaim> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetClaim> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetClaim> findByRemarks3(String remarks) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetClaim> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetClaim> findByContainerCount3(int containerCount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetClaim> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetClaim> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetClaim> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetClaim> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetClaim> findByLineCount5(int lineCount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetClaim> findByRemarks4(String remarks) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetClaim> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetClaim> findByLineCount6(int lineCount) {
        String sql = "SELECT CLAIM_NO, FLEET_REF, LINE_COUNT, VOYAGE_REF, CONTAINER_COUNT FROM ELW.FLEET_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

}
