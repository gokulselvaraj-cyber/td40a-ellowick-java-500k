/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullSalvageRepository - generated from the policy administration domain model; maintained by hand since 2004-11-16.
 */
package com.ellowick.claims.hull;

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
 * Component that enriches hull salvage when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2020-05-09
 */
@Repository
public class HullSalvageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullSalvage> MAPPER = (rs, row) -> {
        HullSalvage entity = new HullSalvage();
        entity.setSalvageNo(rs.getString("SALVAGE_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public HullSalvageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullSalvage> findByHullRef(String hullRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullSalvage> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullSalvage> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullSalvage> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullSalvage> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullSalvage> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullSalvage> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullSalvage> findBySalvageNo(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<HullSalvage> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullSalvage> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullSalvage> findByCreatedBy(String createdBy) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullSalvage> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullSalvage> findByHullRef2(String hullRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullSalvage> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullSalvage> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullSalvage> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullSalvage> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullSalvage> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullSalvage> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullSalvage> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullSalvage> findByHullRef3(String hullRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullSalvage> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullSalvage> findBySalvageNo2(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<HullSalvage> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullSalvage> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullSalvage> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullSalvage> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullSalvage> findBySurveyorRef7(String surveyorRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullSalvage> findBySurveyorRef8(String surveyorRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullSalvage> findByHullRef4(String hullRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullSalvage> findBySalvageNo3(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<HullSalvage> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullSalvage> findBySurveyorRef9(String surveyorRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullSalvage> findByCreatedBy2(String createdBy) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullSalvage> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullSalvage> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullSalvage> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullSalvage> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullSalvage> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullSalvage> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT SALVAGE_NO, HULL_REF, RESERVE_AMOUNT, LIEN_FLAG, EFFECTIVE_DATE FROM ELW.HULL_SALVAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
