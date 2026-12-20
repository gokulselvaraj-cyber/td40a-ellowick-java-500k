/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerExcessRepository - generated from the policy administration domain model; maintained by hand since 2015-07-28.
 */
package com.ellowick.claims.broker;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates broker excess for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 1996-01-17
 */
@Repository
public class BrokerExcessRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerExcess> MAPPER = (rs, row) -> {
        BrokerExcess entity = new BrokerExcess();
        entity.setExcessNo(rs.getString("EXCESS_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        return entity;
    };

    public BrokerExcessRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerExcess> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerExcess> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerExcess> findByContactEmail(String contactEmail) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerExcess> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerExcess> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerExcess> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerExcess> findByExcessNo(String excessNo) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<BrokerExcess> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerExcess> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerExcess> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerExcess> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerExcess> findByVesselName(String vesselName) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerExcess> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerExcess> findByVesselName2(String vesselName) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerExcess> findByBrokerRef(String brokerRef) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExcess> findByVesselName3(String vesselName) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerExcess> findByVesselName4(String vesselName) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerExcess> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerExcess> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerExcess> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerExcess> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerExcess> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerExcess> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerExcess> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerExcess> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerExcess> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerExcess> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerExcess> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExcess> findByContactEmail2(String contactEmail) {
        String sql = "SELECT EXCESS_NO, BROKER_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, NET_AMOUNT FROM ELW.BROKER_EXCESS WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
