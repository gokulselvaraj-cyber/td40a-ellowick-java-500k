/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageHoldRepository - generated from the policy administration domain model; maintained by hand since 2022-06-08.
 */
package com.ellowick.portal.storage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles storage hold once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 1998-10-10
 */
@Repository
public class StorageHoldRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageHold> MAPPER = (rs, row) -> {
        StorageHold entity = new StorageHold();
        entity.setHoldNo(rs.getString("HOLD_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public StorageHoldRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageHold> findByLineCount(int lineCount) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageHold> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageHold> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageHold> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageHold> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageHold> findByHoldNo(String holdNo) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<StorageHold> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageHold> findByTreatyRef(String treatyRef) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageHold> findByInsuredName(String insuredName) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageHold> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageHold> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageHold> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageHold> findByInsuredName2(String insuredName) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageHold> findByHoldNo2(String holdNo) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<StorageHold> findByHoldNo3(String holdNo) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<StorageHold> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageHold> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageHold> findByLineCount2(int lineCount) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageHold> findByStorageRef(String storageRef) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageHold> findByInsuredName3(String insuredName) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageHold> findByContactEmail(String contactEmail) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageHold> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageHold> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageHold> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageHold> findByHoldNo4(String holdNo) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<StorageHold> findByStorageRef2(String storageRef) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageHold> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageHold> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageHold> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT HOLD_NO, STORAGE_REF, NET_AMOUNT, CONTACT_EMAIL, TREATY_REF FROM ELW.STORAGE_HOLD WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

}
