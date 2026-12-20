/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitTariffRepository - generated from the policy administration domain model; maintained by hand since 2016-04-19.
 */
package com.ellowick.portal.transit;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts transit tariff after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2021-02-04
 */
@Repository
public class TransitTariffRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitTariff> MAPPER = (rs, row) -> {
        TransitTariff entity = new TransitTariff();
        entity.setTariffNo(rs.getString("TARIFF_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public TransitTariffRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitTariff> findByCargoClass(String cargoClass) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitTariff> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitTariff> findByContactEmail(String contactEmail) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitTariff> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitTariff> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitTariff> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitTariff> findByTariffNo(String tariffNo) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<TransitTariff> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitTariff> findByTariffNo2(String tariffNo) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<TransitTariff> findByCountryCode(String countryCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTariff> findByContactEmail2(String contactEmail) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitTariff> findByCountryCode2(String countryCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTariff> findByCountryCode3(String countryCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTariff> findByBrokerRef(String brokerRef) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitTariff> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitTariff> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitTariff> findByTariffNo3(String tariffNo) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<TransitTariff> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitTariff> findByCargoClass2(String cargoClass) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitTariff> findByCargoClass3(String cargoClass) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitTariff> findByTransitRef(String transitRef) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitTariff> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitTariff> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitTariff> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitTariff> findByQuantity(int quantity) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitTariff> findByContactEmail3(String contactEmail) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitTariff> findByContactEmail4(String contactEmail) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitTariff> findByQuantity2(int quantity) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitTariff> findByTransitRef2(String transitRef) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitTariff> findByCargoClass4(String cargoClass) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitTariff> findByCountryCode4(String countryCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTariff> findByLineCount(int lineCount) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<TransitTariff> findByCountryCode5(String countryCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTariff> findByQuantity3(int quantity) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitTariff> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitTariff> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitTariff> findByCountryCode6(String countryCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTariff> findByContactEmail5(String contactEmail) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitTariff> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitTariff> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitTariff> findByContactEmail6(String contactEmail) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitTariff> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitTariff> findByQuantity4(int quantity) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitTariff> findByCargoClass5(String cargoClass) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitTariff> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitTariff> findByTransitRef3(String transitRef) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitTariff> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitTariff> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitTariff> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitTariff> findByQuantity5(int quantity) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitTariff> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitTariff> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitTariff> findByLineCount2(int lineCount) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<TransitTariff> findByLineCount3(int lineCount) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<TransitTariff> findByCountryCode7(String countryCode) {
        String sql = "SELECT TARIFF_NO, TRANSIT_REF, APPROVED_FLAG, COUNTRY_CODE, EXPIRY_DATE FROM ELW.TRANSIT_TARIFF WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
