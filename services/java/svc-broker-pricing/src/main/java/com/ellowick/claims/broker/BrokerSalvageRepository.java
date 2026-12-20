/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerSalvageRepository - generated from the policy administration domain model; maintained by hand since 2017-03-03.
 */
package com.ellowick.claims.broker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads broker salvage when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2017-09-05
 */
@Repository
public class BrokerSalvageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerSalvage> MAPPER = (rs, row) -> {
        BrokerSalvage entity = new BrokerSalvage();
        entity.setSalvageNo(rs.getString("SALVAGE_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        return entity;
    };

    public BrokerSalvageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerSalvage> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerSalvage> findBySalvageNo(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<BrokerSalvage> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerSalvage> findByTreatyRef(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerSalvage> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerSalvage> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerSalvage> findByCountryCode(String countryCode) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerSalvage> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerSalvage> findBySalvageNo2(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<BrokerSalvage> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerSalvage> findByLineCount(int lineCount) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerSalvage> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerSalvage> findByLineCount2(int lineCount) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerSalvage> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerSalvage> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerSalvage> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerSalvage> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerSalvage> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerSalvage> findByLineCount3(int lineCount) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerSalvage> findByCountryCode2(String countryCode) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerSalvage> findBySalvageNo3(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<BrokerSalvage> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerSalvage> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerSalvage> findBySalvageNo4(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<BrokerSalvage> findByPriority(int priority) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerSalvage> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerSalvage> findByPriority2(int priority) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerSalvage> findBySalvageNo5(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<BrokerSalvage> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerSalvage> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerSalvage> findByLineCount4(int lineCount) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerSalvage> findByLineCount5(int lineCount) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerSalvage> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerSalvage> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerSalvage> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerSalvage> findByPriority3(int priority) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerSalvage> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<BrokerSalvage> findBySalvageNo6(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<BrokerSalvage> findByPerilCode(String perilCode) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerSalvage> findByPriority4(int priority) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerSalvage> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT SALVAGE_NO, BROKER_REF, PERIL_CODE, EFFECTIVE_DATE, LINE_COUNT FROM ELW.BROKER_SALVAGE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
