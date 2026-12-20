/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetExcessRepository - generated from the policy administration domain model; maintained by hand since 2000-08-22.
 */
package com.ellowick.claims.fleet;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts fleet excess before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2009-12-10
 */
@Repository
public class FleetExcessRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetExcess> MAPPER = (rs, row) -> {
        FleetExcess entity = new FleetExcess();
        entity.setExcessNo(rs.getString("EXCESS_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public FleetExcessRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetExcess> findByContactEmail(String contactEmail) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExcess> findByBrokerRef(String brokerRef) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetExcess> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExcess> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExcess> findByExcessNo(String excessNo) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<FleetExcess> findByPriority(int priority) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetExcess> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetExcess> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExcess> findByContactEmail2(String contactEmail) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExcess> findByContactEmail3(String contactEmail) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExcess> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetExcess> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetExcess> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetExcess> findByContactEmail4(String contactEmail) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExcess> findByContactEmail5(String contactEmail) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExcess> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetExcess> findByPriority2(int priority) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetExcess> findByPriority3(int priority) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetExcess> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetExcess> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExcess> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetExcess> findByContactEmail6(String contactEmail) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExcess> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExcess> findByPriority4(int priority) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetExcess> findByPriority5(int priority) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetExcess> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetExcess> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetExcess> findByContactEmail7(String contactEmail) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExcess> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExcess> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetExcess> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetExcess> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetExcess> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetExcess> findByFleetRef(String fleetRef) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetExcess> findByExcessNo2(String excessNo) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<FleetExcess> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetExcess> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetExcess> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetExcess> findByExcessNo3(String excessNo) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<FleetExcess> findByExcessNo4(String excessNo) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE EXCESS_NO = ?";
        return jdbc.query(sql, MAPPER, excessNo);
    }

    public List<FleetExcess> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetExcess> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetExcess> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetExcess> findByFleetRef2(String fleetRef) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetExcess> findByContactEmail8(String contactEmail) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExcess> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetExcess> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<FleetExcess> findByCancelledFlag8(boolean cancelledFlag) {
        String sql = "SELECT EXCESS_NO, FLEET_REF, BROKER_REF, APPROVED_FLAG, RATE_PCT FROM ELW.FLEET_EXCESS WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
