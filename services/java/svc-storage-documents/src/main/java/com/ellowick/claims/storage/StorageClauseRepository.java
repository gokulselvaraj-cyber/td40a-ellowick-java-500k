/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageClauseRepository - generated from the policy administration domain model; maintained by hand since 2022-05-18.
 */
package com.ellowick.claims.storage;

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
 * Component that loads storage clause for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 1997-10-10
 */
@Repository
public class StorageClauseRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageClause> MAPPER = (rs, row) -> {
        StorageClause entity = new StorageClause();
        entity.setClauseNo(rs.getString("CLAUSE_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public StorageClauseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageClause> findByPriority(int priority) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageClause> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageClause> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageClause> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageClause> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageClause> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageClause> findByClauseNo(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<StorageClause> findByQuantity(int quantity) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageClause> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageClause> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageClause> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageClause> findByClauseNo2(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<StorageClause> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageClause> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageClause> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<StorageClause> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageClause> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<StorageClause> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageClause> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageClause> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageClause> findByPriority2(int priority) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageClause> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageClause> findByInsuredName(String insuredName) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageClause> findByClauseNo3(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<StorageClause> findByInsuredName2(String insuredName) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageClause> findBySurveyorRef7(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageClause> findByPriority3(int priority) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<StorageClause> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageClause> findByStorageRef(String storageRef) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageClause> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<StorageClause> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAUSE_NO, STORAGE_REF, GROSS_WEIGHT_KG, QUANTITY, INSURED_NAME FROM ELW.STORAGE_CLAUSE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

}
