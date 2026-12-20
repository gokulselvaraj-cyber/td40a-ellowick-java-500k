/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineDocumentRepository - generated from the policy administration domain model; maintained by hand since 2008-08-15.
 */
package com.ellowick.claims.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts marine document ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2023-04-26
 */
@Repository
public class MarineDocumentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineDocument> MAPPER = (rs, row) -> {
        MarineDocument entity = new MarineDocument();
        entity.setDocumentNo(rs.getString("DOCUMENT_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public MarineDocumentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineDocument> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineDocument> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDocument> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDocument> findByContainerCount(int containerCount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineDocument> findByCountryCode(String countryCode) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineDocument> findByDocumentNo(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<MarineDocument> findByContainerCount2(int containerCount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineDocument> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineDocument> findByMarineRef(String marineRef) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDocument> findByDocumentNo2(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<MarineDocument> findByCountryCode2(String countryCode) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineDocument> findByDocumentNo3(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<MarineDocument> findByCargoClass(String cargoClass) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineDocument> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineDocument> findByRemarks(String remarks) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineDocument> findByMarineRef2(String marineRef) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDocument> findByContainerCount3(int containerCount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineDocument> findByMarineRef3(String marineRef) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDocument> findByContactEmail(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineDocument> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineDocument> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineDocument> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDocument> findByDocumentNo4(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<MarineDocument> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDocument> findByContainerCount4(int containerCount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineDocument> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDocument> findByContainerCount5(int containerCount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineDocument> findByCountryCode3(String countryCode) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineDocument> findByContainerCount6(int containerCount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineDocument> findByContainerCount7(int containerCount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineDocument> findByCargoClass2(String cargoClass) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineDocument> findByCargoClass3(String cargoClass) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineDocument> findByContactEmail2(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineDocument> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDocument> findByContactEmail3(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineDocument> findByRemarks2(String remarks) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineDocument> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineDocument> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineDocument> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineDocument> findByDocumentNo5(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<MarineDocument> findByMarineRef4(String marineRef) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDocument> findByCountryCode4(String countryCode) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineDocument> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineDocument> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineDocument> findByMarineRef5(String marineRef) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDocument> findByMarineRef6(String marineRef) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDocument> findByCountryCode5(String countryCode) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineDocument> findByRemarks3(String remarks) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineDocument> findByContactEmail4(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineDocument> findByDocumentNo6(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<MarineDocument> findByMarineRef7(String marineRef) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDocument> findByContainerCount8(int containerCount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineDocument> findByContainerCount9(int containerCount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineDocument> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineDocument> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineDocument> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDocument> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineDocument> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineDocument> findByCargoClass4(String cargoClass) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineDocument> findByContactEmail5(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineDocument> findByContactEmail6(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineDocument> findByCargoClass5(String cargoClass) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineDocument> findByMarineRef8(String marineRef) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDocument> findByCountryCode6(String countryCode) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineDocument> findByRemarks4(String remarks) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineDocument> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, MARINE_REF, CONTACT_EMAIL, GROSS_WEIGHT_KG, CARGO_CLASS FROM ELW.MARINE_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

}
