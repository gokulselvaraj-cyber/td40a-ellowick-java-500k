/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageQuoteRepository - generated from the policy administration domain model; maintained by hand since 1995-05-19.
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
 * Component that validates storage quote when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2007-10-04
 */
@Repository
public class StorageQuoteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageQuote> MAPPER = (rs, row) -> {
        StorageQuote entity = new StorageQuote();
        entity.setQuoteNo(rs.getString("QUOTE_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public StorageQuoteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageQuote> findByBrokerRef(String brokerRef) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageQuote> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageQuote> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageQuote> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageQuote> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageQuote> findByQuoteNo(String quoteNo) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE QUOTE_NO = ?";
        return jdbc.query(sql, MAPPER, quoteNo);
    }

    public List<StorageQuote> findByCreatedBy(String createdBy) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageQuote> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageQuote> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageQuote> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageQuote> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageQuote> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<StorageQuote> findByQuoteNo2(String quoteNo) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE QUOTE_NO = ?";
        return jdbc.query(sql, MAPPER, quoteNo);
    }

    public List<StorageQuote> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageQuote> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageQuote> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageQuote> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageQuote> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageQuote> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageQuote> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageQuote> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageQuote> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageQuote> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageQuote> findByCreatedBy2(String createdBy) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageQuote> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageQuote> findByQuoteNo3(String quoteNo) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE QUOTE_NO = ?";
        return jdbc.query(sql, MAPPER, quoteNo);
    }

    public List<StorageQuote> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageQuote> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageQuote> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT QUOTE_NO, STORAGE_REF, CREATED_TS, SURVEYOR_REF, APPROVED_FLAG FROM ELW.STORAGE_QUOTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

}
