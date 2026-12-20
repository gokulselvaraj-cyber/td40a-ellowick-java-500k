/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineQuoteRepository - generated from the policy administration domain model; maintained by hand since 2018-05-21.
 */
package com.ellowick.portal.marine;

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
 * Component that reverses marine quote once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2004-01-25
 */
@Repository
public class MarineQuoteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineQuote> MAPPER = (rs, row) -> {
        MarineQuote entity = new MarineQuote();
        entity.setQuoteNo(rs.getString("QUOTE_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        return entity;
    };

    public MarineQuoteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineQuote> findByCargoClass(String cargoClass) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineQuote> findByCargoClass2(String cargoClass) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineQuote> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineQuote> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineQuote> findByCargoClass3(String cargoClass) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineQuote> findByStatusCode(String statusCode) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineQuote> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineQuote> findByCargoClass4(String cargoClass) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineQuote> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineQuote> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineQuote> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineQuote> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineQuote> findByMarineRef(String marineRef) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineQuote> findByCountryCode(String countryCode) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineQuote> findByCountryCode2(String countryCode) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineQuote> findByStatusCode2(String statusCode) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineQuote> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineQuote> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineQuote> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineQuote> findByCargoClass5(String cargoClass) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineQuote> findByCountryCode3(String countryCode) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineQuote> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT QUOTE_NO, MARINE_REF, QUANTITY, RESERVE_AMOUNT, COUNTRY_CODE FROM ELW.MARINE_QUOTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

}
