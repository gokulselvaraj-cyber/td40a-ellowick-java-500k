/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullAllocationRepository - generated from the policy administration domain model; maintained by hand since 2011-06-04.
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
 * Component that flags hull allocation for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2019-10-03
 */
@Repository
public class HullAllocationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullAllocation> MAPPER = (rs, row) -> {
        HullAllocation entity = new HullAllocation();
        entity.setAllocationNo(rs.getString("ALLOCATION_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public HullAllocationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullAllocation> findByHullRef(String hullRef) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullAllocation> findByHullRef2(String hullRef) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullAllocation> findByHullRef3(String hullRef) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullAllocation> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullAllocation> findByPriority(int priority) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullAllocation> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullAllocation> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullAllocation> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullAllocation> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullAllocation> findByCountryCode(String countryCode) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullAllocation> findByCargoClass(String cargoClass) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullAllocation> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullAllocation> findByCargoClass2(String cargoClass) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullAllocation> findByAllocationNo(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<HullAllocation> findByHullRef4(String hullRef) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullAllocation> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullAllocation> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullAllocation> findByAllocationNo2(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<HullAllocation> findByQuantity(int quantity) {
        String sql = "SELECT ALLOCATION_NO, HULL_REF, NET_AMOUNT, RESERVE_AMOUNT, CARGO_CLASS FROM ELW.HULL_ALLOCATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
