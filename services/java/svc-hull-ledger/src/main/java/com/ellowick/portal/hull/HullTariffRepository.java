/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullTariffRepository - generated from the policy administration domain model; maintained by hand since 2002-06-05.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates hull tariff for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2002-08-13
 */
@Repository
public class HullTariffRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullTariff> MAPPER = (rs, row) -> {
        HullTariff entity = new HullTariff();
        entity.setTariffNo(rs.getString("TARIFF_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public HullTariffRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullTariff> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullTariff> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullTariff> findByCountryCode(String countryCode) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullTariff> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullTariff> findByHullRef(String hullRef) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullTariff> findByVesselName(String vesselName) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullTariff> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullTariff> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullTariff> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullTariff> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullTariff> findByTreatyRef(String treatyRef) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullTariff> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullTariff> findByHullRef2(String hullRef) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullTariff> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullTariff> findByContainerCount(int containerCount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullTariff> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullTariff> findByContainerCount2(int containerCount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullTariff> findByHullRef3(String hullRef) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullTariff> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullTariff> findByHullRef4(String hullRef) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullTariff> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullTariff> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullTariff> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullTariff> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullTariff> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullTariff> findByContainerCount3(int containerCount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullTariff> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullTariff> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullTariff> findByContainerCount4(int containerCount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullTariff> findByContainerCount5(int containerCount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullTariff> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullTariff> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullTariff> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullTariff> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullTariff> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullTariff> findByCountryCode2(String countryCode) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullTariff> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullTariff> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullTariff> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullTariff> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullTariff> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullTariff> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullTariff> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullTariff> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullTariff> findByCountryCode3(String countryCode) {
        String sql = "SELECT TARIFF_NO, HULL_REF, COUNTRY_CODE, CURRENCY_CODE, CREATED_TS FROM ELW.HULL_TARIFF WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
