/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetCurrencyRepository - generated from the policy administration domain model; maintained by hand since 2000-11-09.
 */
package com.ellowick.claims.fleet;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags fleet currency when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2020-05-13
 */
@Repository
public class FleetCurrencyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetCurrency> MAPPER = (rs, row) -> {
        FleetCurrency entity = new FleetCurrency();
        entity.setCurrencyNo(rs.getString("CURRENCY_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public FleetCurrencyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetCurrency> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetCurrency> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetCurrency> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetCurrency> findByFleetRef(String fleetRef) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCurrency> findByStatusCode(String statusCode) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetCurrency> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetCurrency> findByCurrencyNo(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<FleetCurrency> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetCurrency> findByCreatedBy(String createdBy) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetCurrency> findByFleetRef2(String fleetRef) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCurrency> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetCurrency> findByCurrencyNo2(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<FleetCurrency> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetCurrency> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetCurrency> findByLineCount(int lineCount) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetCurrency> findByQuantity(int quantity) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetCurrency> findByStatusCode2(String statusCode) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetCurrency> findByCurrencyNo3(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<FleetCurrency> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetCurrency> findByQuantity2(int quantity) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetCurrency> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetCurrency> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetCurrency> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetCurrency> findByStatusCode3(String statusCode) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetCurrency> findByLineCount2(int lineCount) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetCurrency> findByQuantity3(int quantity) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetCurrency> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetCurrency> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetCurrency> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetCurrency> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetCurrency> findByFleetRef3(String fleetRef) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCurrency> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetCurrency> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetCurrency> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetCurrency> findByQuantity4(int quantity) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetCurrency> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetCurrency> findByCreatedBy3(String createdBy) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetCurrency> findByCurrencyNo4(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<FleetCurrency> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetCurrency> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetCurrency> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetCurrency> findByCurrencyNo5(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<FleetCurrency> findByStatusCode4(String statusCode) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetCurrency> findByLineCount3(int lineCount) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetCurrency> findByCurrencyNo6(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<FleetCurrency> findByFleetRef4(String fleetRef) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetCurrency> findByStatusCode5(String statusCode) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetCurrency> findByCreatedBy4(String createdBy) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetCurrency> findByStatusCode6(String statusCode) {
        String sql = "SELECT CURRENCY_NO, FLEET_REF, CURRENCY_CODE, CREATED_TS, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

}
