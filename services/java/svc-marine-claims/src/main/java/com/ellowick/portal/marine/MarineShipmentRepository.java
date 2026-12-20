/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineShipmentRepository - generated from the policy administration domain model; maintained by hand since 2018-10-21.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on marine shipment after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2018-11-26
 */
@Repository
public class MarineShipmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineShipment> MAPPER = (rs, row) -> {
        MarineShipment entity = new MarineShipment();
        entity.setShipmentNo(rs.getString("SHIPMENT_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public MarineShipmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineShipment> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineShipment> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineShipment> findByCountryCode(String countryCode) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineShipment> findByLineCount(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineShipment> findByCountryCode2(String countryCode) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineShipment> findByCountryCode3(String countryCode) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineShipment> findByLineCount2(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineShipment> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineShipment> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineShipment> findByPriority(int priority) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineShipment> findByPriority2(int priority) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineShipment> findByPriority3(int priority) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineShipment> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineShipment> findByShipmentNo(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<MarineShipment> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineShipment> findByPriority4(int priority) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineShipment> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineShipment> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineShipment> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineShipment> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineShipment> findByRemarks(String remarks) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineShipment> findByRemarks2(String remarks) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineShipment> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineShipment> findByLineCount3(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineShipment> findByCountryCode4(String countryCode) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineShipment> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineShipment> findByRemarks3(String remarks) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineShipment> findByPerilCode(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineShipment> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineShipment> findByPriority5(int priority) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineShipment> findByShipmentNo2(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<MarineShipment> findByPerilCode2(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineShipment> findByShipmentNo3(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<MarineShipment> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineShipment> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineShipment> findByRemarks4(String remarks) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineShipment> findByShipmentNo4(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<MarineShipment> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineShipment> findByPerilCode3(String perilCode) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineShipment> findByShipmentNo5(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<MarineShipment> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineShipment> findByShipmentNo6(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<MarineShipment> findByCountryCode5(String countryCode) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineShipment> findByRemarks5(String remarks) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineShipment> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineShipment> findByShipmentNo7(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<MarineShipment> findByPriority6(int priority) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineShipment> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineShipment> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineShipment> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineShipment> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineShipment> findByMarineRef(String marineRef) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineShipment> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineShipment> findByShipmentNo8(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<MarineShipment> findByShipmentNo9(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<MarineShipment> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineShipment> findByShipmentNo10(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<MarineShipment> findByRemarks6(String remarks) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineShipment> findByPriority7(int priority) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineShipment> findByCountryCode6(String countryCode) {
        String sql = "SELECT SHIPMENT_NO, MARINE_REF, PRIORITY, SUM_INSURED, GROSS_AMOUNT FROM ELW.MARINE_SHIPMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
