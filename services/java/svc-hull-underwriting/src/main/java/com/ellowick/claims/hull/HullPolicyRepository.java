/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullPolicyRepository - generated from the policy administration domain model; maintained by hand since 2001-05-04.
 */
package com.ellowick.claims.hull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags hull policy for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2003-03-04
 */
@Repository
public class HullPolicyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullPolicy> MAPPER = (rs, row) -> {
        HullPolicy entity = new HullPolicy();
        entity.setPolicyNo(rs.getString("POLICY_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public HullPolicyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullPolicy> findByBrokerRef(String brokerRef) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullPolicy> findByLineCount(int lineCount) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullPolicy> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullPolicy> findByLineCount2(int lineCount) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullPolicy> findByPolicyNo(String policyNo) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

    public List<HullPolicy> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullPolicy> findByVoyageRef(String voyageRef) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullPolicy> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullPolicy> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullPolicy> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullPolicy> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullPolicy> findByLineCount3(int lineCount) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullPolicy> findByPolicyNo2(String policyNo) {
        String sql = "SELECT POLICY_NO, HULL_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, UPDATED_TS FROM ELW.HULL_POLICY WHERE POLICY_NO = ?";
        return jdbc.query(sql, MAPPER, policyNo);
    }

}
