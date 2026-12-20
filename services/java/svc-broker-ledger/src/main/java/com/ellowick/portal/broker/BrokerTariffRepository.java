/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerTariffRepository - generated from the policy administration domain model; maintained by hand since 2004-11-14.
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
 * Component that reconciles broker tariff ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2013-10-03
 */
@Repository
public class BrokerTariffRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerTariff> MAPPER = (rs, row) -> {
        BrokerTariff entity = new BrokerTariff();
        entity.setTariffNo(rs.getString("TARIFF_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public BrokerTariffRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerTariff> findByContactEmail(String contactEmail) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerTariff> findByCargoClass(String cargoClass) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerTariff> findByCargoClass2(String cargoClass) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerTariff> findByBrokerRef(String brokerRef) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerTariff> findByTariffNo(String tariffNo) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<BrokerTariff> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerTariff> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerTariff> findByPriority(int priority) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerTariff> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerTariff> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerTariff> findByCargoClass3(String cargoClass) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerTariff> findByQuantity(int quantity) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerTariff> findByContainerCount(int containerCount) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerTariff> findByContactEmail2(String contactEmail) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerTariff> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerTariff> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerTariff> findByPriority2(int priority) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerTariff> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerTariff> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerTariff> findByCargoClass4(String cargoClass) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerTariff> findByPriority3(int priority) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerTariff> findByCargoClass5(String cargoClass) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerTariff> findByContainerCount2(int containerCount) {
        String sql = "SELECT TARIFF_NO, BROKER_REF, RESERVE_AMOUNT, QUANTITY, CONTACT_EMAIL FROM ELW.BROKER_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

}
