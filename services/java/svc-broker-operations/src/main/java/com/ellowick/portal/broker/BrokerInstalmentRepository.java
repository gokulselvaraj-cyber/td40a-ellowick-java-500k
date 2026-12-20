/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerInstalmentRepository - generated from the policy administration domain model; maintained by hand since 1999-03-08.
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
 * Component that loads broker instalment for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2024-05-13
 */
@Repository
public class BrokerInstalmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerInstalment> MAPPER = (rs, row) -> {
        BrokerInstalment entity = new BrokerInstalment();
        entity.setInstalmentNo(rs.getString("INSTALMENT_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public BrokerInstalmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerInstalment> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerInstalment> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerInstalment> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerInstalment> findByTreatyRef(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerInstalment> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerInstalment> findByInstalmentNo(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<BrokerInstalment> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerInstalment> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerInstalment> findByInstalmentNo2(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<BrokerInstalment> findByInstalmentNo3(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<BrokerInstalment> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerInstalment> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerInstalment> findByLineCount(int lineCount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerInstalment> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerInstalment> findByBrokerRef(String brokerRef) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerInstalment> findByCreatedBy(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerInstalment> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerInstalment> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerInstalment> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerInstalment> findByContainerCount(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerInstalment> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerInstalment> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerInstalment> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerInstalment> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerInstalment> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerInstalment> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerInstalment> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerInstalment> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerInstalment> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerInstalment> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerInstalment> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerInstalment> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerInstalment> findByContainerCount2(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerInstalment> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerInstalment> findByLineCount2(int lineCount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerInstalment> findByCreatedBy2(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerInstalment> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerInstalment> findByInstalmentNo4(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<BrokerInstalment> findByLineCount3(int lineCount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerInstalment> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerInstalment> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerInstalment> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerInstalment> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerInstalment> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerInstalment> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, BROKER_REF, QUANTITY, UPDATED_TS, GROSS_AMOUNT FROM ELW.BROKER_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

}
