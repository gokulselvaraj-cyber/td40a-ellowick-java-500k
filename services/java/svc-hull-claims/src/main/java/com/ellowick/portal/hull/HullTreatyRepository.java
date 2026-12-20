/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullTreatyRepository - generated from the policy administration domain model; maintained by hand since 2013-04-23.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives hull treaty after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2020-05-15
 */
@Repository
public class HullTreatyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullTreaty> MAPPER = (rs, row) -> {
        HullTreaty entity = new HullTreaty();
        entity.setTreatyNo(rs.getString("TREATY_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        return entity;
    };

    public HullTreatyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullTreaty> findByHullRef(String hullRef) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullTreaty> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullTreaty> findByHullRef2(String hullRef) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullTreaty> findByHullRef3(String hullRef) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullTreaty> findByPerilCode(String perilCode) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullTreaty> findByPerilCode2(String perilCode) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullTreaty> findByTreatyNo(String treatyNo) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<HullTreaty> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullTreaty> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullTreaty> findByContainerCount(int containerCount) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullTreaty> findByContainerCount2(int containerCount) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullTreaty> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullTreaty> findByHullRef4(String hullRef) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullTreaty> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullTreaty> findByContainerCount3(int containerCount) {
        String sql = "SELECT TREATY_NO, HULL_REF, SUM_INSURED, SETTLEMENT_DATE, PERIL_CODE FROM ELW.HULL_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

}
