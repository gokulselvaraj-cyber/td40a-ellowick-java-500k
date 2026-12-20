/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreHoldRepository - generated from the policy administration domain model; maintained by hand since 1996-01-11.
 */
package com.ellowick.portal.offshore;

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
 * Component that enriches offshore hold so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2014-03-22
 */
@Repository
public class OffshoreHoldRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreHold> MAPPER = (rs, row) -> {
        OffshoreHold entity = new OffshoreHold();
        entity.setHoldNo(rs.getString("HOLD_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public OffshoreHoldRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreHold> findByCountryCode(String countryCode) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreHold> findByVoyageRef(String voyageRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreHold> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreHold> findByHoldNo(String holdNo) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<OffshoreHold> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreHold> findByVesselName(String vesselName) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreHold> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreHold> findByHoldNo2(String holdNo) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<OffshoreHold> findByLineCount(int lineCount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreHold> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreHold> findByVesselName2(String vesselName) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreHold> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreHold> findByLineCount2(int lineCount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreHold> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreHold> findByVesselName3(String vesselName) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreHold> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreHold> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreHold> findByVesselName4(String vesselName) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreHold> findByVesselName5(String vesselName) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreHold> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreHold> findByCountryCode2(String countryCode) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreHold> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreHold> findByLineCount3(int lineCount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreHold> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreHold> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreHold> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreHold> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreHold> findByCountryCode3(String countryCode) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreHold> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreHold> findByLineCount4(int lineCount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreHold> findByVesselName6(String vesselName) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreHold> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreHold> findByCountryCode4(String countryCode) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreHold> findByLineCount5(int lineCount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreHold> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreHold> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreHold> findByLineCount6(int lineCount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreHold> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreHold> findByVesselName7(String vesselName) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreHold> findByVoyageRef7(String voyageRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreHold> findByHoldNo3(String holdNo) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<OffshoreHold> findByVesselName8(String vesselName) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreHold> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreHold> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreHold> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreHold> findByLineCount7(int lineCount) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreHold> findByHoldNo4(String holdNo) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<OffshoreHold> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreHold> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreHold> findByPortOfLoading7(String portOfLoading) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreHold> findByHoldNo5(String holdNo) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<OffshoreHold> findByCountryCode5(String countryCode) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreHold> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreHold> findByOffshoreRef6(String offshoreRef) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreHold> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT HOLD_NO, OFFSHORE_REF, GROSS_AMOUNT, COUNTRY_CODE, LINE_COUNT FROM ELW.OFFSHORE_HOLD WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

}
