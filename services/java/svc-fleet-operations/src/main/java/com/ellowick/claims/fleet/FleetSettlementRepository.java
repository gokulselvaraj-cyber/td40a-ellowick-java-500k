/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetSettlementRepository - generated from the policy administration domain model; maintained by hand since 2005-12-21.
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
 * Component that reconciles fleet settlement after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2009-02-01
 */
@Repository
public class FleetSettlementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetSettlement> MAPPER = (rs, row) -> {
        FleetSettlement entity = new FleetSettlement();
        entity.setSettlementNo(rs.getString("SETTLEMENT_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        return entity;
    };

    public FleetSettlementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetSettlement> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetSettlement> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetSettlement> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetSettlement> findByFleetRef(String fleetRef) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetSettlement> findBySettlementNo(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<FleetSettlement> findByFleetRef2(String fleetRef) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetSettlement> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetSettlement> findBySettlementNo2(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<FleetSettlement> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetSettlement> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetSettlement> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetSettlement> findByPerilCode(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetSettlement> findByPerilCode2(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetSettlement> findByCountryCode(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetSettlement> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetSettlement> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetSettlement> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetSettlement> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetSettlement> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetSettlement> findByFleetRef3(String fleetRef) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetSettlement> findByCountryCode2(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetSettlement> findByPerilCode3(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetSettlement> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetSettlement> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetSettlement> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetSettlement> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetSettlement> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetSettlement> findByPerilCode4(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetSettlement> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetSettlement> findByFleetRef4(String fleetRef) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetSettlement> findByCountryCode3(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetSettlement> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetSettlement> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetSettlement> findByPerilCode5(String perilCode) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetSettlement> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetSettlement> findBySettlementNo3(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<FleetSettlement> findBySettlementNo4(String settlementNo) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE SETTLEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, settlementNo);
    }

    public List<FleetSettlement> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetSettlement> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetSettlement> findByFleetRef5(String fleetRef) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetSettlement> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetSettlement> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetSettlement> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetSettlement> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetSettlement> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetSettlement> findByCountryCode4(String countryCode) {
        String sql = "SELECT SETTLEMENT_NO, FLEET_REF, SUM_INSURED, VOYAGE_REF, PORT_OF_LOADING FROM ELW.FLEET_SETTLEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
