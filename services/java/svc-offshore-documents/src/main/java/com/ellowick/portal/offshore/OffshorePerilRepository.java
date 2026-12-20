/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshorePerilRepository - generated from the policy administration domain model; maintained by hand since 2024-03-03.
 */
package com.ellowick.portal.offshore;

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
 * Component that approves offshore peril when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2009-10-16
 */
@Repository
public class OffshorePerilRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshorePeril> MAPPER = (rs, row) -> {
        OffshorePeril entity = new OffshorePeril();
        entity.setPerilNo(rs.getString("PERIL_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        return entity;
    };

    public OffshorePerilRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshorePeril> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshorePeril> findByContainerCount(int containerCount) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePeril> findByContainerCount2(int containerCount) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePeril> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshorePeril> findByContainerCount3(int containerCount) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePeril> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshorePeril> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshorePeril> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePeril> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshorePeril> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshorePeril> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshorePeril> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePeril> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshorePeril> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshorePeril> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshorePeril> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshorePeril> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshorePeril> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshorePeril> findByContainerCount4(int containerCount) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePeril> findByContainerCount5(int containerCount) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshorePeril> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT PERIL_NO, OFFSHORE_REF, SURVEYOR_REF, CONTAINER_COUNT, PORT_OF_LOADING FROM ELW.OFFSHORE_PERIL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
