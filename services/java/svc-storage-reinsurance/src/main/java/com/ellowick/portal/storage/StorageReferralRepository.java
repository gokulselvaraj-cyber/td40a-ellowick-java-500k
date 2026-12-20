/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageReferralRepository - generated from the policy administration domain model; maintained by hand since 2011-01-28.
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
 * Component that posts storage referral before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2004-11-18
 */
@Repository
public class StorageReferralRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageReferral> MAPPER = (rs, row) -> {
        StorageReferral entity = new StorageReferral();
        entity.setReferralNo(rs.getString("REFERRAL_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public StorageReferralRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageReferral> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageReferral> findByStorageRef(String storageRef) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReferral> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageReferral> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageReferral> findByStorageRef2(String storageRef) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReferral> findByStorageRef3(String storageRef) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReferral> findByReferralNo(String referralNo) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<StorageReferral> findByContactEmail(String contactEmail) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageReferral> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageReferral> findByInsuredName(String insuredName) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageReferral> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageReferral> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageReferral> findByStorageRef4(String storageRef) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReferral> findByContactEmail2(String contactEmail) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageReferral> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageReferral> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageReferral> findByContactEmail3(String contactEmail) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageReferral> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageReferral> findByContactEmail4(String contactEmail) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageReferral> findByStorageRef5(String storageRef) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReferral> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageReferral> findByCreatedBy(String createdBy) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageReferral> findByStorageRef6(String storageRef) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageReferral> findByInsuredName2(String insuredName) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageReferral> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageReferral> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageReferral> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageReferral> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageReferral> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageReferral> findByInsuredName3(String insuredName) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageReferral> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageReferral> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageReferral> findByReferralNo2(String referralNo) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<StorageReferral> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageReferral> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageReferral> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageReferral> findByReferralNo3(String referralNo) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<StorageReferral> findByContactEmail5(String contactEmail) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageReferral> findByContactEmail6(String contactEmail) {
        String sql = "SELECT REFERRAL_NO, STORAGE_REF, SURVEYOR_REF, INSURED_NAME, CREATED_BY FROM ELW.STORAGE_REFERRAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
