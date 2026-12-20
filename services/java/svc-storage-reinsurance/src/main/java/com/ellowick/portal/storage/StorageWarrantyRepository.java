/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageWarrantyRepository - generated from the policy administration domain model; maintained by hand since 2002-03-17.
 */
package com.ellowick.portal.storage;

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
 * Component that reports on storage warranty for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 1994-02-17
 */
@Repository
public class StorageWarrantyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageWarranty> MAPPER = (rs, row) -> {
        StorageWarranty entity = new StorageWarranty();
        entity.setWarrantyNo(rs.getString("WARRANTY_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        return entity;
    };

    public StorageWarrantyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageWarranty> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageWarranty> findByWarrantyNo(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<StorageWarranty> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageWarranty> findByStorageRef(String storageRef) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageWarranty> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageWarranty> findByVoyageRef(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageWarranty> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageWarranty> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageWarranty> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageWarranty> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageWarranty> findByPerilCode(String perilCode) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageWarranty> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageWarranty> findByWarrantyNo2(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<StorageWarranty> findByStorageRef2(String storageRef) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageWarranty> findByPerilCode2(String perilCode) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageWarranty> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<StorageWarranty> findByWarrantyNo3(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<StorageWarranty> findByCreatedBy(String createdBy) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageWarranty> findByCreatedBy2(String createdBy) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageWarranty> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageWarranty> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageWarranty> findByPerilCode3(String perilCode) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageWarranty> findByPerilCode4(String perilCode) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageWarranty> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageWarranty> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageWarranty> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageWarranty> findByPerilCode5(String perilCode) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageWarranty> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageWarranty> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageWarranty> findByPerilCode6(String perilCode) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageWarranty> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageWarranty> findByCreatedBy3(String createdBy) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<StorageWarranty> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<StorageWarranty> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, STORAGE_REF, EFFECTIVE_DATE, SURVEYOR_REF, GROSS_WEIGHT_KG FROM ELW.STORAGE_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

}
