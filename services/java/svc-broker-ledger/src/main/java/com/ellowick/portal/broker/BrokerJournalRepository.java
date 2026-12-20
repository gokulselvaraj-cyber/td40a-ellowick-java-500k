/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerJournalRepository - generated from the policy administration domain model; maintained by hand since 2003-04-10.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on broker journal after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2020-07-13
 */
@Repository
public class BrokerJournalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerJournal> MAPPER = (rs, row) -> {
        BrokerJournal entity = new BrokerJournal();
        entity.setJournalNo(rs.getString("JOURNAL_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public BrokerJournalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerJournal> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerJournal> findByInsuredName(String insuredName) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerJournal> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerJournal> findByContainerCount(int containerCount) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerJournal> findByContainerCount2(int containerCount) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerJournal> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerJournal> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerJournal> findByInsuredName2(String insuredName) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerJournal> findByContainerCount3(int containerCount) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerJournal> findByTreatyRef(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerJournal> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerJournal> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerJournal> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerJournal> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerJournal> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerJournal> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerJournal> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerJournal> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerJournal> findByBrokerRef(String brokerRef) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerJournal> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerJournal> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT JOURNAL_NO, BROKER_REF, INSURED_NAME, TREATY_REF, GROSS_WEIGHT_KG FROM ELW.BROKER_JOURNAL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

}
