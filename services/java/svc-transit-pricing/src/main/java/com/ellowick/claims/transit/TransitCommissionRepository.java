/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitCommissionRepository - generated from the policy administration domain model; maintained by hand since 1996-09-04.
 */
package com.ellowick.claims.transit;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates transit commission for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 1996-07-19
 */
@Repository
public class TransitCommissionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitCommission> MAPPER = (rs, row) -> {
        TransitCommission entity = new TransitCommission();
        entity.setCommissionNo(rs.getString("COMMISSION_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public TransitCommissionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitCommission> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCommission> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCommission> findByCommissionNo(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<TransitCommission> findByCommissionNo2(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<TransitCommission> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCommission> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitCommission> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCommission> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCommission> findByCommissionNo3(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<TransitCommission> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCommission> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitCommission> findByTransitRef(String transitRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitCommission> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCommission> findByTransitRef2(String transitRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitCommission> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCommission> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCommission> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitCommission> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCommission> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCommission> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitCommission> findByCreatedBy(String createdBy) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitCommission> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCommission> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCommission> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitCommission> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCommission> findByCommissionNo4(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<TransitCommission> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCommission> findByGrossWeightKg7(BigDecimal grossWeightKg) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCommission> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitCommission> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCommission> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCommission> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitCommission> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCommission> findByCreatedBy2(String createdBy) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitCommission> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCommission> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitCommission> findByCommissionNo5(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<TransitCommission> findByCreatedBy3(String createdBy) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitCommission> findByGrossWeightKg8(BigDecimal grossWeightKg) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCommission> findByCancelledFlag8(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCommission> findByTransitRef3(String transitRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitCommission> findByTransitRef4(String transitRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitCommission> findByCommissionNo6(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<TransitCommission> findByCreatedBy4(String createdBy) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitCommission> findByCreatedBy5(String createdBy) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitCommission> findBySurveyorRef7(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCommission> findByCancelledFlag9(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCommission> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitCommission> findByTransitRef5(String transitRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitCommission> findByCommissionNo7(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<TransitCommission> findByCreatedBy6(String createdBy) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitCommission> findByTransitRef6(String transitRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitCommission> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitCommission> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitCommission> findByCommissionNo8(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<TransitCommission> findByGrossWeightKg9(BigDecimal grossWeightKg) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCommission> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitCommission> findByTransitRef7(String transitRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitCommission> findByCancelledFlag10(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCommission> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitCommission> findByGrossWeightKg10(BigDecimal grossWeightKg) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitCommission> findByCancelledFlag11(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitCommission> findBySurveyorRef8(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitCommission> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitCommission> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<TransitCommission> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitCommission> findByCreatedBy7(String createdBy) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitCommission> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT COMMISSION_NO, TRANSIT_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, CANCELLED_FLAG FROM ELW.TRANSIT_COMMISSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
