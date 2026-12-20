/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitSalvageRepository - generated from the policy administration domain model; maintained by hand since 2022-05-26.
 */
package com.ellowick.claims.transit;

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
 * Component that reports on transit salvage for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2014-02-03
 */
@Repository
public class TransitSalvageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitSalvage> MAPPER = (rs, row) -> {
        TransitSalvage entity = new TransitSalvage();
        entity.setSalvageNo(rs.getString("SALVAGE_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        return entity;
    };

    public TransitSalvageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitSalvage> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitSalvage> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitSalvage> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitSalvage> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitSalvage> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitSalvage> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitSalvage> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitSalvage> findByTreatyRef(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitSalvage> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitSalvage> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitSalvage> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitSalvage> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitSalvage> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitSalvage> findBySalvageNo(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<TransitSalvage> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitSalvage> findByTransitRef(String transitRef) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitSalvage> findByTransitRef2(String transitRef) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitSalvage> findBySalvageNo2(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<TransitSalvage> findByTransitRef3(String transitRef) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitSalvage> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitSalvage> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitSalvage> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitSalvage> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitSalvage> findByTransitRef4(String transitRef) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitSalvage> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<TransitSalvage> findByContainerCount(int containerCount) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitSalvage> findBySalvageNo3(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<TransitSalvage> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitSalvage> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, TRANSIT_REF, CREATED_TS, RATE_PCT, DEDUCTIBLE_AMOUNT FROM ELW.TRANSIT_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

}
