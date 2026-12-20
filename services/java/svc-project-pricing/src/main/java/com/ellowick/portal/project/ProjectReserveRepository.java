/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectReserveRepository - generated from the policy administration domain model; maintained by hand since 2019-12-11.
 */
package com.ellowick.portal.project;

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
 * Component that loads project reserve after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2018-09-18
 */
@Repository
public class ProjectReserveRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectReserve> MAPPER = (rs, row) -> {
        ProjectReserve entity = new ProjectReserve();
        entity.setReserveNo(rs.getString("RESERVE_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public ProjectReserveRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectReserve> findByQuantity(int quantity) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectReserve> findByStatusCode(String statusCode) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectReserve> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReserve> findByLineCount(int lineCount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectReserve> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReserve> findByStatusCode2(String statusCode) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectReserve> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectReserve> findByReserveNo(String reserveNo) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ProjectReserve> findByContainerCount(int containerCount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectReserve> findByReserveNo2(String reserveNo) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ProjectReserve> findByStatusCode3(String statusCode) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectReserve> findByQuantity2(int quantity) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectReserve> findByLineCount2(int lineCount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectReserve> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectReserve> findByContainerCount2(int containerCount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectReserve> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectReserve> findByQuantity3(int quantity) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectReserve> findByBrokerRef(String brokerRef) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReserve> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectReserve> findByLineCount3(int lineCount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectReserve> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReserve> findByLineCount4(int lineCount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectReserve> findByContainerCount3(int containerCount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectReserve> findByReserveNo3(String reserveNo) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ProjectReserve> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectReserve> findByReserveNo4(String reserveNo) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ProjectReserve> findByReserveNo5(String reserveNo) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ProjectReserve> findByVoyageRef(String voyageRef) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectReserve> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectReserve> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectReserve> findByContainerCount4(int containerCount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectReserve> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReserve> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReserve> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectReserve> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReserve> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectReserve> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReserve> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectReserve> findByProjectRef(String projectRef) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectReserve> findByLineCount5(int lineCount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectReserve> findByStatusCode4(String statusCode) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectReserve> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectReserve> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectReserve> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectReserve> findByReserveNo6(String reserveNo) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ProjectReserve> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReserve> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReserve> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReserve> findByReserveNo7(String reserveNo) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ProjectReserve> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectReserve> findByReserveNo8(String reserveNo) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<ProjectReserve> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectReserve> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectReserve> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectReserve> findByQuantity4(int quantity) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectReserve> findByLineCount6(int lineCount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectReserve> findByProjectRef2(String projectRef) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectReserve> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectReserve> findByCreatedTs8(Instant createdTs) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReserve> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectReserve> findByStatusCode5(String statusCode) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectReserve> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReserve> findByStatusCode6(String statusCode) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectReserve> findByStatusCode7(String statusCode) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectReserve> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT RESERVE_NO, PROJECT_REF, CONTAINER_COUNT, CREATED_TS, GROSS_AMOUNT FROM ELW.PROJECT_RESERVE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

}
