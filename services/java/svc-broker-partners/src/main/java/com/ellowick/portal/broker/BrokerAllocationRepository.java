/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerAllocationRepository - generated from the policy administration domain model; maintained by hand since 2002-06-26.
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
 * Component that extracts broker allocation for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2002-03-26
 */
@Repository
public class BrokerAllocationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerAllocation> MAPPER = (rs, row) -> {
        BrokerAllocation entity = new BrokerAllocation();
        entity.setAllocationNo(rs.getString("ALLOCATION_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        return entity;
    };

    public BrokerAllocationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerAllocation> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerAllocation> findByAllocationNo(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<BrokerAllocation> findByContainerCount(int containerCount) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAllocation> findByCreatedBy(String createdBy) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerAllocation> findByBrokerRef(String brokerRef) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerAllocation> findByCargoClass(String cargoClass) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerAllocation> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerAllocation> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerAllocation> findByContactEmail(String contactEmail) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerAllocation> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerAllocation> findByAllocationNo2(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<BrokerAllocation> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerAllocation> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerAllocation> findByCreatedBy2(String createdBy) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerAllocation> findByAllocationNo3(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<BrokerAllocation> findByContainerCount2(int containerCount) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAllocation> findByAllocationNo4(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<BrokerAllocation> findByCreatedBy3(String createdBy) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerAllocation> findByCreatedBy4(String createdBy) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerAllocation> findByPriority(int priority) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerAllocation> findByContactEmail2(String contactEmail) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerAllocation> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerAllocation> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerAllocation> findByContactEmail3(String contactEmail) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerAllocation> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerAllocation> findByCargoClass2(String cargoClass) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerAllocation> findByCreatedBy5(String createdBy) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerAllocation> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerAllocation> findByCreatedBy6(String createdBy) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerAllocation> findByContainerCount3(int containerCount) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAllocation> findByContainerCount4(int containerCount) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerAllocation> findByCreatedBy7(String createdBy) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerAllocation> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<BrokerAllocation> findByCargoClass3(String cargoClass) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<BrokerAllocation> findByAllocationNo5(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<BrokerAllocation> findByAllocationNo6(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, BROKER_REF, GROSS_WEIGHT_KG, SURVEYOR_REF, NET_AMOUNT FROM ELW.BROKER_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

}
