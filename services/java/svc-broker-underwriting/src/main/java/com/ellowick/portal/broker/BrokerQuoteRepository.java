/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerQuoteRepository - generated from the policy administration domain model; maintained by hand since 2017-06-11.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates broker quote once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2013-05-01
 */
@Repository
public class BrokerQuoteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerQuote> MAPPER = (rs, row) -> {
        BrokerQuote entity = new BrokerQuote();
        entity.setQuoteNo(rs.getString("QUOTE_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public BrokerQuoteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerQuote> findByQuoteNo(String quoteNo) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE QUOTE_NO = ?";
        return jdbc.query(sql, MAPPER, quoteNo);
    }

    public List<BrokerQuote> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerQuote> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerQuote> findByTreatyRef(String treatyRef) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerQuote> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerQuote> findByPriority(int priority) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerQuote> findByPriority2(int priority) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerQuote> findByPerilCode(String perilCode) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerQuote> findByPriority3(int priority) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerQuote> findByBrokerRef(String brokerRef) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerQuote> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerQuote> findByPerilCode2(String perilCode) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerQuote> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerQuote> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerQuote> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerQuote> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerQuote> findByQuoteNo2(String quoteNo) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE QUOTE_NO = ?";
        return jdbc.query(sql, MAPPER, quoteNo);
    }

    public List<BrokerQuote> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerQuote> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerQuote> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT QUOTE_NO, BROKER_REF, EFFECTIVE_DATE, RESERVE_AMOUNT, TREATY_REF FROM ELW.BROKER_QUOTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

}
