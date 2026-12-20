/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetVoyageRepository - generated from the policy administration domain model; maintained by hand since 2000-01-25.
 */
package com.ellowick.claims.fleet;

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
 * Component that validates fleet voyage once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2019-01-21
 */
@Repository
public class FleetVoyageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetVoyage> MAPPER = (rs, row) -> {
        FleetVoyage entity = new FleetVoyage();
        entity.setVoyageNo(rs.getString("VOYAGE_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        return entity;
    };

    public FleetVoyageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetVoyage> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetVoyage> findByTreatyRef(String treatyRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetVoyage> findByPerilCode(String perilCode) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetVoyage> findByPerilCode2(String perilCode) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetVoyage> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetVoyage> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetVoyage> findByFleetRef(String fleetRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetVoyage> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetVoyage> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetVoyage> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetVoyage> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetVoyage> findByPerilCode3(String perilCode) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetVoyage> findByVoyageNo(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<FleetVoyage> findByPerilCode4(String perilCode) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetVoyage> findByVoyageRef(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetVoyage> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetVoyage> findByPerilCode5(String perilCode) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetVoyage> findByFleetRef2(String fleetRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetVoyage> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetVoyage> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetVoyage> findByBrokerRef(String brokerRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetVoyage> findByPerilCode6(String perilCode) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetVoyage> findByVoyageNo2(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<FleetVoyage> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetVoyage> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetVoyage> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetVoyage> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetVoyage> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetVoyage> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetVoyage> findByVoyageNo3(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<FleetVoyage> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetVoyage> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetVoyage> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetVoyage> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetVoyage> findByVoyageNo4(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<FleetVoyage> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetVoyage> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetVoyage> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetVoyage> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetVoyage> findByFleetRef3(String fleetRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetVoyage> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetVoyage> findByVoyageNo5(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<FleetVoyage> findByPerilCode7(String perilCode) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetVoyage> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetVoyage> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetVoyage> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT VOYAGE_NO, FLEET_REF, PERIL_CODE, GROSS_AMOUNT, TREATY_REF FROM ELW.FLEET_VOYAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

}
