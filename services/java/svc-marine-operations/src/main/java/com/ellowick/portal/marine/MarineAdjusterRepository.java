/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineAdjusterRepository - generated from the policy administration domain model; maintained by hand since 2015-03-12.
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
 * Component that reports on marine adjuster for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2025-03-28
 */
@Repository
public class MarineAdjusterRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineAdjuster> MAPPER = (rs, row) -> {
        MarineAdjuster entity = new MarineAdjuster();
        entity.setAdjusterNo(rs.getString("ADJUSTER_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public MarineAdjusterRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineAdjuster> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAdjuster> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineAdjuster> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineAdjuster> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineAdjuster> findByAdjusterNo(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<MarineAdjuster> findByPriority(int priority) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAdjuster> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineAdjuster> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineAdjuster> findByPriority2(int priority) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAdjuster> findByAdjusterNo2(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<MarineAdjuster> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAdjuster> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineAdjuster> findByContainerCount(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineAdjuster> findByMarineRef(String marineRef) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAdjuster> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineAdjuster> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAdjuster> findByContainerCount2(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineAdjuster> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineAdjuster> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAdjuster> findByAdjusterNo3(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<MarineAdjuster> findByAdjusterNo4(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<MarineAdjuster> findByPriority3(int priority) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAdjuster> findByAdjusterNo5(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<MarineAdjuster> findByContainerCount3(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineAdjuster> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineAdjuster> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineAdjuster> findByPriority4(int priority) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAdjuster> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineAdjuster> findByCreatedTs8(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineAdjuster> findByAdjusterNo6(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<MarineAdjuster> findByAdjusterNo7(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<MarineAdjuster> findByTreatyRef(String treatyRef) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineAdjuster> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineAdjuster> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineAdjuster> findByAdjusterNo8(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<MarineAdjuster> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineAdjuster> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineAdjuster> findByContainerCount4(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineAdjuster> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineAdjuster> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineAdjuster> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAdjuster> findByAdjusterNo9(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<MarineAdjuster> findByMarineRef2(String marineRef) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAdjuster> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineAdjuster> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAdjuster> findByMarineRef3(String marineRef) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAdjuster> findByCreatedTs9(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineAdjuster> findByContainerCount5(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineAdjuster> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAdjuster> findByCreatedTs10(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineAdjuster> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineAdjuster> findByAdjusterNo10(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<MarineAdjuster> findByCreatedTs11(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineAdjuster> findByCreatedTs12(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineAdjuster> findByMarineRef4(String marineRef) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAdjuster> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineAdjuster> findByAdjusterNo11(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<MarineAdjuster> findByRatePct8(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineAdjuster> findByAdjusterNo12(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<MarineAdjuster> findByRatePct9(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineAdjuster> findByContainerCount6(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineAdjuster> findByMarineRef5(String marineRef) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAdjuster> findByPriority5(int priority) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineAdjuster> findByMarineRef6(String marineRef) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineAdjuster> findByContainerCount7(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineAdjuster> findByRatePct10(BigDecimal ratePct) {
        String sql = "SELECT ADJUSTER_NO, MARINE_REF, CONTAINER_COUNT, CREATED_TS, TREATY_REF FROM ELW.MARINE_ADJUSTER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

}
