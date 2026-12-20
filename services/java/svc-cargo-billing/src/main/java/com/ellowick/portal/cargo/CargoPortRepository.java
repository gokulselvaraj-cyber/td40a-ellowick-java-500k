/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoPortRepository - generated from the policy administration domain model; maintained by hand since 2002-12-27.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads cargo port when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2000-07-01
 */
@Repository
public class CargoPortRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoPort> MAPPER = (rs, row) -> {
        CargoPort entity = new CargoPort();
        entity.setPortNo(rs.getString("PORT_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public CargoPortRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoPort> findByPortNo(String portNo) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<CargoPort> findByPortNo2(String portNo) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<CargoPort> findByPortNo3(String portNo) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<CargoPort> findByCargoRef(String cargoRef) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoPort> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoPort> findByInsuredName(String insuredName) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoPort> findByCargoRef2(String cargoRef) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoPort> findByBrokerRef(String brokerRef) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoPort> findByCargoClass(String cargoClass) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoPort> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoPort> findByPortNo4(String portNo) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE PORT_NO = ?";
        return jdbc.query(sql, MAPPER, portNo);
    }

    public List<CargoPort> findByQuantity(int quantity) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoPort> findByCargoRef3(String cargoRef) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoPort> findByCargoClass2(String cargoClass) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoPort> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoPort> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoPort> findByPerilCode(String perilCode) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoPort> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoPort> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT PORT_NO, CARGO_REF, QUANTITY, PERIL_CODE, GROSS_AMOUNT FROM ELW.CARGO_PORT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

}
