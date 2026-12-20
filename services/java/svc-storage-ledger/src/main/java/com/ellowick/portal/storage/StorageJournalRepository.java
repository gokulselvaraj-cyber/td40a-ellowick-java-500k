/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageJournalRepository - generated from the policy administration domain model; maintained by hand since 1997-06-02.
 */
package com.ellowick.portal.storage;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates storage journal for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2008-03-22
 */
@Repository
public class StorageJournalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageJournal> MAPPER = (rs, row) -> {
        StorageJournal entity = new StorageJournal();
        entity.setJournalNo(rs.getString("JOURNAL_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public StorageJournalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageJournal> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageJournal> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageJournal> findByStatusCode(String statusCode) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageJournal> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageJournal> findByCargoClass(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageJournal> findByJournalNo(String journalNo) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<StorageJournal> findByInsuredName(String insuredName) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageJournal> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageJournal> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageJournal> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageJournal> findByRemarks(String remarks) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageJournal> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageJournal> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageJournal> findByInsuredName2(String insuredName) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageJournal> findByCargoClass2(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageJournal> findByJournalNo2(String journalNo) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<StorageJournal> findByInsuredName3(String insuredName) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageJournal> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageJournal> findByStorageRef(String storageRef) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageJournal> findByCargoClass3(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageJournal> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageJournal> findByRemarks2(String remarks) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageJournal> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageJournal> findByInsuredName4(String insuredName) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageJournal> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageJournal> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageJournal> findByCargoClass4(String cargoClass) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageJournal> findByStatusCode2(String statusCode) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageJournal> findByRemarks3(String remarks) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageJournal> findByRemarks4(String remarks) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageJournal> findByStatusCode3(String statusCode) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageJournal> findByRemarks5(String remarks) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageJournal> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageJournal> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageJournal> findByStorageRef2(String storageRef) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageJournal> findByRemarks6(String remarks) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageJournal> findByStatusCode4(String statusCode) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<StorageJournal> findByJournalNo3(String journalNo) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<StorageJournal> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageJournal> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageJournal> findByRemarks7(String remarks) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageJournal> findByJournalNo4(String journalNo) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<StorageJournal> findByStorageRef3(String storageRef) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageJournal> findByStorageRef4(String storageRef) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageJournal> findByRemarks8(String remarks) {
        String sql = "SELECT JOURNAL_NO, STORAGE_REF, SETTLEMENT_DATE, APPROVED_FLAG, REMARKS FROM ELW.STORAGE_JOURNAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
