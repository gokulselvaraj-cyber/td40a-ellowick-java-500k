/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineCurrencyRepository - generated from the policy administration domain model; maintained by hand since 2012-12-16.
 */
package com.ellowick.claims.marine;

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
 * Component that loads marine currency once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 1997-03-07
 */
@Repository
public class MarineCurrencyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineCurrency> MAPPER = (rs, row) -> {
        MarineCurrency entity = new MarineCurrency();
        entity.setCurrencyNo(rs.getString("CURRENCY_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public MarineCurrencyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineCurrency> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineCurrency> findByCurrencyNo(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<MarineCurrency> findByStatusCode(String statusCode) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineCurrency> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineCurrency> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineCurrency> findByMarineRef(String marineRef) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCurrency> findByMarineRef2(String marineRef) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCurrency> findByLineCount(int lineCount) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineCurrency> findByMarineRef3(String marineRef) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCurrency> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineCurrency> findByLineCount2(int lineCount) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineCurrency> findByLineCount3(int lineCount) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineCurrency> findByInsuredName(String insuredName) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineCurrency> findByMarineRef4(String marineRef) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCurrency> findByLineCount4(int lineCount) {
        String sql = "SELECT CURRENCY_NO, MARINE_REF, LIEN_FLAG, RATE_PCT, BROKER_REF FROM ELW.MARINE_CURRENCY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

}
