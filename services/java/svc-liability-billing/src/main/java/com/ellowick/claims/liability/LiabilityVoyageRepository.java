/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityVoyageRepository - generated from the policy administration domain model; maintained by hand since 1997-05-11.
 */
package com.ellowick.claims.liability;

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
 * Component that reconciles liability voyage for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2024-07-16
 */
@Repository
public class LiabilityVoyageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityVoyage> MAPPER = (rs, row) -> {
        LiabilityVoyage entity = new LiabilityVoyage();
        entity.setVoyageNo(rs.getString("VOYAGE_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        return entity;
    };

    public LiabilityVoyageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityVoyage> findByBrokerRef(String brokerRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityVoyage> findByContainerCount(int containerCount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityVoyage> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityVoyage> findByLineCount(int lineCount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityVoyage> findByContainerCount2(int containerCount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityVoyage> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityVoyage> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityVoyage> findByCreatedBy(String createdBy) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityVoyage> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityVoyage> findByLineCount2(int lineCount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityVoyage> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityVoyage> findByVoyageNo(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<LiabilityVoyage> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityVoyage> findByCreatedBy2(String createdBy) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityVoyage> findByVoyageNo2(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<LiabilityVoyage> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityVoyage> findByVoyageNo3(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<LiabilityVoyage> findByLineCount3(int lineCount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityVoyage> findByCreatedBy3(String createdBy) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityVoyage> findByCreatedBy4(String createdBy) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityVoyage> findByCreatedBy5(String createdBy) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityVoyage> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityVoyage> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityVoyage> findByCreatedBy6(String createdBy) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityVoyage> findByContainerCount3(int containerCount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityVoyage> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityVoyage> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityVoyage> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityVoyage> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityVoyage> findByCreatedBy7(String createdBy) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityVoyage> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityVoyage> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityVoyage> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityVoyage> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityVoyage> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityVoyage> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityVoyage> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityVoyage> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityVoyage> findByBrokerRef8(String brokerRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityVoyage> findByBrokerRef9(String brokerRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityVoyage> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityVoyage> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityVoyage> findByVoyageNo4(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<LiabilityVoyage> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityVoyage> findByLineCount4(int lineCount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityVoyage> findByBrokerRef10(String brokerRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityVoyage> findByCreatedBy8(String createdBy) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityVoyage> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityVoyage> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityVoyage> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityVoyage> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityVoyage> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityVoyage> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityVoyage> findByCreatedBy9(String createdBy) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityVoyage> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityVoyage> findByLineCount5(int lineCount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityVoyage> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityVoyage> findByLiabilityRef6(String liabilityRef) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityVoyage> findByVoyageNo5(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<LiabilityVoyage> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, LIABILITY_REF, CREATED_BY, CONTAINER_COUNT, LINE_COUNT FROM ELW.LIABILITY_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

}
