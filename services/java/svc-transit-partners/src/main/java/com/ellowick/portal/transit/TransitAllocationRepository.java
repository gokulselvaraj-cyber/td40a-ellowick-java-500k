/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitAllocationRepository - generated from the policy administration domain model; maintained by hand since 2023-01-09.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates transit allocation so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2024-07-13
 */
@Repository
public class TransitAllocationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitAllocation> MAPPER = (rs, row) -> {
        TransitAllocation entity = new TransitAllocation();
        entity.setAllocationNo(rs.getString("ALLOCATION_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        return entity;
    };

    public TransitAllocationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitAllocation> findByInsuredName(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitAllocation> findByAllocationNo(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<TransitAllocation> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitAllocation> findByInsuredName2(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitAllocation> findByTransitRef(String transitRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitAllocation> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitAllocation> findByAllocationNo2(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<TransitAllocation> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitAllocation> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitAllocation> findByTreatyRef(String treatyRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitAllocation> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitAllocation> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitAllocation> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitAllocation> findByCountryCode(String countryCode) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitAllocation> findByInsuredName3(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitAllocation> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitAllocation> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitAllocation> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitAllocation> findByTransitRef2(String transitRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitAllocation> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitAllocation> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitAllocation> findByAllocationNo3(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<TransitAllocation> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitAllocation> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitAllocation> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitAllocation> findByTransitRef3(String transitRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitAllocation> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitAllocation> findByCountryCode2(String countryCode) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitAllocation> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitAllocation> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitAllocation> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitAllocation> findByAllocationNo4(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<TransitAllocation> findByAllocationNo5(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<TransitAllocation> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitAllocation> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitAllocation> findByTransitRef4(String transitRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitAllocation> findByTreatyRef8(String treatyRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitAllocation> findByTreatyRef9(String treatyRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitAllocation> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitAllocation> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitAllocation> findByAllocationNo6(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<TransitAllocation> findByAllocationNo7(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<TransitAllocation> findByTransitRef5(String transitRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitAllocation> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitAllocation> findByTransitRef6(String transitRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitAllocation> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitAllocation> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitAllocation> findByCountryCode3(String countryCode) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitAllocation> findByInsuredName4(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitAllocation> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitAllocation> findByTransitRef7(String transitRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitAllocation> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitAllocation> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitAllocation> findByTreatyRef10(String treatyRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitAllocation> findByPortOfLoading7(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitAllocation> findByCountryCode4(String countryCode) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitAllocation> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitAllocation> findByCancelledFlag8(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitAllocation> findByInsuredName5(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitAllocation> findByTreatyRef11(String treatyRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitAllocation> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitAllocation> findByCountryCode5(String countryCode) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitAllocation> findByTreatyRef12(String treatyRef) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitAllocation> findByPortOfLoading8(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitAllocation> findByCancelledFlag9(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, TRANSIT_REF, INSURED_NAME, TREATY_REF, RATE_PCT FROM ELW.TRANSIT_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
