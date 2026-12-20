/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageCurrencyRepository - generated from the policy administration domain model; maintained by hand since 1994-09-14.
 */
package com.ellowick.claims.storage;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles storage currency for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2019-05-28
 */
@Repository
public class StorageCurrencyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageCurrency> MAPPER = (rs, row) -> {
        StorageCurrency entity = new StorageCurrency();
        entity.setCurrencyNo(rs.getString("CURRENCY_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        return entity;
    };

    public StorageCurrencyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageCurrency> findByCurrencyNo(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<StorageCurrency> findByPriority(int priority) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageCurrency> findByContactEmail(String contactEmail) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCurrency> findByStorageRef(String storageRef) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageCurrency> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageCurrency> findByStorageRef2(String storageRef) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageCurrency> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageCurrency> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageCurrency> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageCurrency> findByPriority2(int priority) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageCurrency> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCurrency> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCurrency> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCurrency> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageCurrency> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageCurrency> findByStorageRef3(String storageRef) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageCurrency> findByCurrencyNo2(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<StorageCurrency> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageCurrency> findByCurrencyNo3(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<StorageCurrency> findByCurrencyNo4(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<StorageCurrency> findByStatusCode(String statusCode) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageCurrency> findByStatusCode2(String statusCode) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageCurrency> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCurrency> findByContainerCount(int containerCount) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageCurrency> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageCurrency> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageCurrency> findByContainerCount2(int containerCount) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageCurrency> findByCurrencyNo5(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<StorageCurrency> findByStatusCode3(String statusCode) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageCurrency> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCurrency> findByCurrencyNo6(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<StorageCurrency> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageCurrency> findByCurrencyNo7(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<StorageCurrency> findByStatusCode4(String statusCode) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageCurrency> findByPriority3(int priority) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageCurrency> findByStatusCode5(String statusCode) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageCurrency> findByContainerCount3(int containerCount) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageCurrency> findByContainerCount4(int containerCount) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<StorageCurrency> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageCurrency> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageCurrency> findByCurrencyNo8(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<StorageCurrency> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageCurrency> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageCurrency> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageCurrency> findByCurrencyNo9(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<StorageCurrency> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageCurrency> findByStatusCode6(String statusCode) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageCurrency> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageCurrency> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCurrency> findByContactEmail5(String contactEmail) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCurrency> findByPriority4(int priority) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageCurrency> findByPriority5(int priority) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageCurrency> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageCurrency> findByCurrencyNo10(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, STORAGE_REF, PRIORITY, STATUS_CODE, CONTACT_EMAIL FROM ELW.STORAGE_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

}
