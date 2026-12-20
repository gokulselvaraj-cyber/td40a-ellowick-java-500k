/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityAllocationRepository - generated from the policy administration domain model; maintained by hand since 1995-04-20.
 */
package com.ellowick.portal.liability;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates liability allocation before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2015-05-17
 */
@Repository
public class LiabilityAllocationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityAllocation> MAPPER = (rs, row) -> {
        LiabilityAllocation entity = new LiabilityAllocation();
        entity.setAllocationNo(rs.getString("ALLOCATION_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        return entity;
    };

    public LiabilityAllocationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityAllocation> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityAllocation> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAllocation> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAllocation> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityAllocation> findByVoyageRef(String voyageRef) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityAllocation> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAllocation> findByBrokerRef(String brokerRef) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityAllocation> findByQuantity(int quantity) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityAllocation> findByQuantity2(int quantity) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityAllocation> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityAllocation> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAllocation> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityAllocation> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityAllocation> findByQuantity3(int quantity) {
        String sql = "SELECT ALLOCATION_NO, LIABILITY_REF, UPDATED_TS, BROKER_REF, QUANTITY FROM ELW.LIABILITY_ALLOCATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
