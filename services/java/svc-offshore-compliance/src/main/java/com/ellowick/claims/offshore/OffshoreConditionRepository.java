/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreConditionRepository - generated from the policy administration domain model; maintained by hand since 1997-09-10.
 */
package com.ellowick.claims.offshore;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts offshore condition ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2003-09-28
 */
@Repository
public class OffshoreConditionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreCondition> MAPPER = (rs, row) -> {
        OffshoreCondition entity = new OffshoreCondition();
        entity.setConditionNo(rs.getString("CONDITION_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public OffshoreConditionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreCondition> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreCondition> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreCondition> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreCondition> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreCondition> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCondition> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreCondition> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCondition> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreCondition> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreCondition> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreCondition> findByCreatedBy(String createdBy) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreCondition> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreCondition> findByContainerCount(int containerCount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreCondition> findByConditionNo(String conditionNo) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<OffshoreCondition> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreCondition> findByConditionNo2(String conditionNo) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<OffshoreCondition> findByPriority(int priority) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreCondition> findByConditionNo3(String conditionNo) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<OffshoreCondition> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreCondition> findByPriority2(int priority) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreCondition> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreCondition> findByContainerCount2(int containerCount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreCondition> findByPriority3(int priority) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreCondition> findByPriority4(int priority) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreCondition> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreCondition> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreCondition> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreCondition> findByPriority5(int priority) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreCondition> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreCondition> findByCreatedBy3(String createdBy) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreCondition> findByCreatedBy4(String createdBy) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreCondition> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreCondition> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreCondition> findByContainerCount3(int containerCount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreCondition> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCondition> findByContainerCount4(int containerCount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreCondition> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreCondition> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreCondition> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreCondition> findByPriority6(int priority) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreCondition> findByConditionNo4(String conditionNo) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<OffshoreCondition> findByCreatedBy5(String createdBy) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreCondition> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreCondition> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreCondition> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreCondition> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreCondition> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreCondition> findByContainerCount5(int containerCount) {
        String sql = "SELECT CONDITION_NO, OFFSHORE_REF, SURVEYOR_REF, CREATED_BY, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

}
