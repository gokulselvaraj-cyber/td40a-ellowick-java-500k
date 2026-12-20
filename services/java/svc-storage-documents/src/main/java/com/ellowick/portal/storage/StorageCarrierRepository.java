/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageCarrierRepository - generated from the policy administration domain model; maintained by hand since 1997-05-23.
 */
package com.ellowick.portal.storage;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens storage carrier so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2014-03-05
 */
@Repository
public class StorageCarrierRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageCarrier> MAPPER = (rs, row) -> {
        StorageCarrier entity = new StorageCarrier();
        entity.setCarrierNo(rs.getString("CARRIER_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public StorageCarrierRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageCarrier> findByRemarks(String remarks) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageCarrier> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageCarrier> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCarrier> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageCarrier> findByInsuredName(String insuredName) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageCarrier> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageCarrier> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCarrier> findByInsuredName2(String insuredName) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageCarrier> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageCarrier> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCarrier> findByRemarks2(String remarks) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageCarrier> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageCarrier> findByCarrierNo(String carrierNo) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<StorageCarrier> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageCarrier> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageCarrier> findByRemarks3(String remarks) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageCarrier> findByCreatedBy(String createdBy) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCarrier> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageCarrier> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageCarrier> findByInsuredName3(String insuredName) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageCarrier> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageCarrier> findByStorageRef(String storageRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageCarrier> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCarrier> findByCarrierNo2(String carrierNo) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<StorageCarrier> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCarrier> findByInsuredName4(String insuredName) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageCarrier> findByRemarks4(String remarks) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageCarrier> findByCarrierNo3(String carrierNo) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<StorageCarrier> findByCreatedBy3(String createdBy) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCarrier> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageCarrier> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCarrier> findByStorageRef2(String storageRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageCarrier> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCarrier> findByInsuredName5(String insuredName) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageCarrier> findByCarrierNo4(String carrierNo) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<StorageCarrier> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageCarrier> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageCarrier> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCarrier> findByInsuredName6(String insuredName) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageCarrier> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageCarrier> findByStorageRef3(String storageRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageCarrier> findByCreatedBy4(String createdBy) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCarrier> findByRemarks5(String remarks) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageCarrier> findByStorageRef4(String storageRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageCarrier> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageCarrier> findByCreatedBy5(String createdBy) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCarrier> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageCarrier> findByCreatedBy6(String createdBy) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCarrier> findByCarrierNo5(String carrierNo) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<StorageCarrier> findByInsuredName7(String insuredName) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageCarrier> findByCarrierNo6(String carrierNo) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<StorageCarrier> findByCreatedBy7(String createdBy) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCarrier> findByInsuredName8(String insuredName) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageCarrier> findByCreatedTs8(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCarrier> findByStorageRef5(String storageRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageCarrier> findByStorageRef6(String storageRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageCarrier> findByCreatedTs9(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCarrier> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageCarrier> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageCarrier> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageCarrier> findByCarrierNo7(String carrierNo) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<StorageCarrier> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageCarrier> findByCreatedTs10(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCarrier> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageCarrier> findByCreatedBy8(String createdBy) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageCarrier> findByStorageRef7(String storageRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageCarrier> findByBrokerRef8(String brokerRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageCarrier> findByBrokerRef9(String brokerRef) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageCarrier> findByCreatedTs11(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, STORAGE_REF, CREATED_TS, BROKER_REF, INSURED_NAME FROM ELW.STORAGE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

}
