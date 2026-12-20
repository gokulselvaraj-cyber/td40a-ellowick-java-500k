/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineCarrierRepository - generated from the policy administration domain model; maintained by hand since 1995-12-07.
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
 * Component that screens marine carrier so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2008-11-23
 */
@Repository
public class MarineCarrierRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineCarrier> MAPPER = (rs, row) -> {
        MarineCarrier entity = new MarineCarrier();
        entity.setCarrierNo(rs.getString("CARRIER_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public MarineCarrierRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineCarrier> findByPriority(int priority) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineCarrier> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineCarrier> findByCountryCode(String countryCode) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCarrier> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineCarrier> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCarrier> findByCarrierNo(String carrierNo) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<MarineCarrier> findByCarrierNo2(String carrierNo) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<MarineCarrier> findByCarrierNo3(String carrierNo) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<MarineCarrier> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineCarrier> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCarrier> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineCarrier> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineCarrier> findByLineCount(int lineCount) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineCarrier> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineCarrier> findByInsuredName(String insuredName) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineCarrier> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineCarrier> findByInsuredName2(String insuredName) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineCarrier> findByPriority2(int priority) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineCarrier> findByMarineRef(String marineRef) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCarrier> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineCarrier> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineCarrier> findByMarineRef2(String marineRef) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCarrier> findByLineCount2(int lineCount) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineCarrier> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineCarrier> findByInsuredName3(String insuredName) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineCarrier> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineCarrier> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineCarrier> findByCarrierNo4(String carrierNo) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<MarineCarrier> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCarrier> findByMarineRef3(String marineRef) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCarrier> findByLineCount3(int lineCount) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineCarrier> findByCountryCode2(String countryCode) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCarrier> findByCountryCode3(String countryCode) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCarrier> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineCarrier> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineCarrier> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineCarrier> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<MarineCarrier> findByLineCount4(int lineCount) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineCarrier> findByCountryCode4(String countryCode) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCarrier> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineCarrier> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineCarrier> findByPriority3(int priority) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineCarrier> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineCarrier> findByMarineRef4(String marineRef) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCarrier> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineCarrier> findByMarineRef5(String marineRef) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCarrier> findByCountryCode5(String countryCode) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCarrier> findByCarrierNo5(String carrierNo) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<MarineCarrier> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineCarrier> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCarrier> findByLineCount5(int lineCount) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineCarrier> findByCountryCode6(String countryCode) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCarrier> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineCarrier> findByMarineRef6(String marineRef) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCarrier> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineCarrier> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCarrier> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineCarrier> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineCarrier> findByLineCount6(int lineCount) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineCarrier> findByCarrierNo6(String carrierNo) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<MarineCarrier> findByInsuredName4(String insuredName) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineCarrier> findByInsuredName5(String insuredName) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineCarrier> findByCarrierNo7(String carrierNo) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<MarineCarrier> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineCarrier> findByCountryCode7(String countryCode) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCarrier> findByLineCount7(int lineCount) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineCarrier> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineCarrier> findByInsuredName6(String insuredName) {
        String sql = "SELECT CARRIER_NO, MARINE_REF, CURRENCY_CODE, PRIORITY, LINE_COUNT FROM ELW.MARINE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

}
