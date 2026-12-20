/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageLedgerRepository - generated from the policy administration domain model; maintained by hand since 2007-07-13.
 */
package com.ellowick.portal.storage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads storage ledger for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2025-09-03
 */
@Repository
public class StorageLedgerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageLedger> MAPPER = (rs, row) -> {
        StorageLedger entity = new StorageLedger();
        entity.setLedgerNo(rs.getString("LEDGER_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public StorageLedgerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageLedger> findByBrokerRef(String brokerRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageLedger> findByStorageRef(String storageRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageLedger> findByStorageRef2(String storageRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageLedger> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageLedger> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<StorageLedger> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<StorageLedger> findByContainerCount(int containerCount) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageLedger> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageLedger> findByContainerCount2(int containerCount) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageLedger> findByStorageRef3(String storageRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageLedger> findByStorageRef4(String storageRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageLedger> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageLedger> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageLedger> findByStorageRef5(String storageRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageLedger> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<StorageLedger> findByContainerCount3(int containerCount) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageLedger> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageLedger> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageLedger> findByContactEmail(String contactEmail) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageLedger> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<StorageLedger> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageLedger> findByLedgerNo(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<StorageLedger> findByStorageRef6(String storageRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageLedger> findByContainerCount4(int containerCount) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageLedger> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageLedger> findByLedgerNo2(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<StorageLedger> findByContactEmail2(String contactEmail) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageLedger> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageLedger> findByContactEmail3(String contactEmail) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageLedger> findByStorageRef7(String storageRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageLedger> findByContactEmail4(String contactEmail) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageLedger> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageLedger> findByStorageRef8(String storageRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageLedger> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageLedger> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<StorageLedger> findByStorageRef9(String storageRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageLedger> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageLedger> findByLedgerNo3(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<StorageLedger> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageLedger> findByContactEmail5(String contactEmail) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageLedger> findByLedgerNo4(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<StorageLedger> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageLedger> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageLedger> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageLedger> findByStorageRef10(String storageRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageLedger> findByContainerCount5(int containerCount) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageLedger> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageLedger> findByContactEmail6(String contactEmail) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageLedger> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT LEDGER_NO, STORAGE_REF, EXPIRY_DATE, APPROVED_FLAG, CONTACT_EMAIL FROM ELW.STORAGE_LEDGER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
