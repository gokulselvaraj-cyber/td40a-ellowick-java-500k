/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreAdjusterRepository - generated from the policy administration domain model; maintained by hand since 2002-04-11.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens offshore adjuster after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2019-11-08
 */
@Repository
public class OffshoreAdjusterRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreAdjuster> MAPPER = (rs, row) -> {
        OffshoreAdjuster entity = new OffshoreAdjuster();
        entity.setAdjusterNo(rs.getString("ADJUSTER_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public OffshoreAdjusterRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreAdjuster> findByContainerCount(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreAdjuster> findByCargoClass(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreAdjuster> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreAdjuster> findByPriority(int priority) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreAdjuster> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreAdjuster> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreAdjuster> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreAdjuster> findByContainerCount2(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreAdjuster> findByCargoClass2(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreAdjuster> findByContainerCount3(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreAdjuster> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreAdjuster> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreAdjuster> findByAdjusterNo(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<OffshoreAdjuster> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreAdjuster> findByCargoClass3(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreAdjuster> findByQuantity(int quantity) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreAdjuster> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreAdjuster> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreAdjuster> findByAdjusterNo2(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<OffshoreAdjuster> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreAdjuster> findByContactEmail(String contactEmail) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreAdjuster> findByContainerCount4(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreAdjuster> findByAdjusterNo3(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<OffshoreAdjuster> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreAdjuster> findByQuantity2(int quantity) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreAdjuster> findByAdjusterNo4(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<OffshoreAdjuster> findByContainerCount5(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreAdjuster> findByContainerCount6(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreAdjuster> findByContainerCount7(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreAdjuster> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreAdjuster> findByPriority2(int priority) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreAdjuster> findByAdjusterNo5(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<OffshoreAdjuster> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreAdjuster> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreAdjuster> findByCargoClass4(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreAdjuster> findByAdjusterNo6(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<OffshoreAdjuster> findByContainerCount8(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreAdjuster> findByContainerCount9(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreAdjuster> findByCreatedTs8(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreAdjuster> findByPriority3(int priority) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreAdjuster> findByAdjusterNo7(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<OffshoreAdjuster> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT ADJUSTER_NO, OFFSHORE_REF, APPROVED_FLAG, CONTAINER_COUNT, CARGO_CLASS FROM ELW.OFFSHORE_ADJUSTER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

}
