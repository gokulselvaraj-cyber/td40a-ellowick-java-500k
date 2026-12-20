/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerPortRepository - generated from the policy administration domain model; maintained by hand since 2015-03-11.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags broker port once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2003-02-06
 */
@Repository
public class BrokerPortRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerPort> MAPPER = (rs, row) -> {
        BrokerPort entity = new BrokerPort();
        entity.setPortNo(rs.getString("PORT_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public BrokerPortRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerPort> findByQuantity(int quantity) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerPort> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerPort> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerPort> findByPortNo(String portNo) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<BrokerPort> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerPort> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerPort> findByTreatyRef(String treatyRef) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerPort> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerPort> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerPort> findByBrokerRef(String brokerRef) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerPort> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerPort> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerPort> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerPort> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerPort> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerPort> findByPortNo2(String portNo) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<BrokerPort> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerPort> findByPortNo3(String portNo) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<BrokerPort> findByQuantity2(int quantity) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerPort> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerPort> findByCargoClass(String cargoClass) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerPort> findByCargoClass2(String cargoClass) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerPort> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerPort> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerPort> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerPort> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerPort> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerPort> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerPort> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerPort> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerPort> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerPort> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT PORT_NO, BROKER_REF, LIEN_FLAG, CARGO_CLASS, CURRENCY_CODE FROM ELW.BROKER_PORT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
