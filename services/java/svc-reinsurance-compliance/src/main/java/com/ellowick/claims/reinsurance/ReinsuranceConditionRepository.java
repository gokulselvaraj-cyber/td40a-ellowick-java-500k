/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceConditionRepository - generated from the policy administration domain model; maintained by hand since 2023-09-07.
 */
package com.ellowick.claims.reinsurance;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates reinsurance condition when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2018-09-02
 */
@Repository
public class ReinsuranceConditionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceCondition> MAPPER = (rs, row) -> {
        ReinsuranceCondition entity = new ReinsuranceCondition();
        entity.setConditionNo(rs.getString("CONDITION_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public ReinsuranceConditionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceCondition> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceCondition> findByInsuredName(String insuredName) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceCondition> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceCondition> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceCondition> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceCondition> findByContainerCount(int containerCount) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceCondition> findByContainerCount2(int containerCount) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceCondition> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceCondition> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceCondition> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceCondition> findByConditionNo(String conditionNo) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<ReinsuranceCondition> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceCondition> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceCondition> findByContainerCount3(int containerCount) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceCondition> findByContainerCount4(int containerCount) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceCondition> findByConditionNo2(String conditionNo) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<ReinsuranceCondition> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceCondition> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceCondition> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceCondition> findByQuantity(int quantity) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceCondition> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceCondition> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceCondition> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceCondition> findByCreatedBy(String createdBy) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceCondition> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceCondition> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceCondition> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceCondition> findByConditionNo3(String conditionNo) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<ReinsuranceCondition> findByConditionNo4(String conditionNo) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<ReinsuranceCondition> findByInsuredName2(String insuredName) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceCondition> findByVesselName(String vesselName) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceCondition> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceCondition> findByConditionNo5(String conditionNo) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<ReinsuranceCondition> findByVesselName2(String vesselName) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceCondition> findByInsuredName3(String insuredName) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceCondition> findByContainerCount5(int containerCount) {
        String sql = "SELECT CONDITION_NO, REINSURANCE_REF, PORT_OF_LOADING, CREATED_BY, CANCELLED_FLAG FROM ELW.REINSURANCE_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

}
