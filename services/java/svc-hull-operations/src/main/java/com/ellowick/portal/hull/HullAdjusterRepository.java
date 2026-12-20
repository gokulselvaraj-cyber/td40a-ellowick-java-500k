/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullAdjusterRepository - generated from the policy administration domain model; maintained by hand since 2016-05-15.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches hull adjuster when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2024-01-21
 */
@Repository
public class HullAdjusterRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullAdjuster> MAPPER = (rs, row) -> {
        HullAdjuster entity = new HullAdjuster();
        entity.setAdjusterNo(rs.getString("ADJUSTER_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public HullAdjusterRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullAdjuster> findByBrokerRef(String brokerRef) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullAdjuster> findByQuantity(int quantity) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullAdjuster> findByContainerCount(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullAdjuster> findByAdjusterNo(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<HullAdjuster> findByHullRef(String hullRef) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullAdjuster> findByCreatedBy(String createdBy) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullAdjuster> findByPriority(int priority) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullAdjuster> findByPriority2(int priority) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullAdjuster> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullAdjuster> findByHullRef2(String hullRef) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullAdjuster> findByPerilCode(String perilCode) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullAdjuster> findByQuantity2(int quantity) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullAdjuster> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullAdjuster> findByPriority3(int priority) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullAdjuster> findByPriority4(int priority) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullAdjuster> findByCreatedBy2(String createdBy) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullAdjuster> findByCreatedBy3(String createdBy) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<HullAdjuster> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullAdjuster> findByContainerCount2(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullAdjuster> findByQuantity3(int quantity) {
        String sql = "SELECT ADJUSTER_NO, HULL_REF, PERIL_CODE, TREATY_REF, CREATED_BY FROM ELW.HULL_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
