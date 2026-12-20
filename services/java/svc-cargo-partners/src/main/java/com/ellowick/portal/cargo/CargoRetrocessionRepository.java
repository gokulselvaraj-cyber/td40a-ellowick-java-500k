/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoRetrocessionRepository - generated from the policy administration domain model; maintained by hand since 2017-02-04.
 */
package com.ellowick.portal.cargo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates cargo retrocession ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 1997-10-17
 */
@Repository
public class CargoRetrocessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoRetrocession> MAPPER = (rs, row) -> {
        CargoRetrocession entity = new CargoRetrocession();
        entity.setRetrocessionNo(rs.getString("RETROCESSION_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public CargoRetrocessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoRetrocession> findByBrokerRef(String brokerRef) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoRetrocession> findByCargoRef(String cargoRef) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoRetrocession> findByRetrocessionNo(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<CargoRetrocession> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoRetrocession> findByCreatedBy(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoRetrocession> findByRetrocessionNo2(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<CargoRetrocession> findByCargoRef2(String cargoRef) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoRetrocession> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoRetrocession> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoRetrocession> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoRetrocession> findByCountryCode(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoRetrocession> findByCountryCode2(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoRetrocession> findByCargoClass(String cargoClass) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoRetrocession> findByCreatedBy2(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoRetrocession> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoRetrocession> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoRetrocession> findByRetrocessionNo3(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<CargoRetrocession> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoRetrocession> findByCargoClass2(String cargoClass) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoRetrocession> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoRetrocession> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoRetrocession> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoRetrocession> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoRetrocession> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoRetrocession> findByCargoRef3(String cargoRef) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoRetrocession> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoRetrocession> findByCreatedBy3(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoRetrocession> findByRetrocessionNo4(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<CargoRetrocession> findByRetrocessionNo5(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<CargoRetrocession> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoRetrocession> findByRetrocessionNo6(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<CargoRetrocession> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoRetrocession> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoRetrocession> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoRetrocession> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoRetrocession> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoRetrocession> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoRetrocession> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT RETROCESSION_NO, CARGO_REF, COUNTRY_CODE, BROKER_REF, PORT_OF_DISCHARGE FROM ELW.CARGO_RETROCESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

}
