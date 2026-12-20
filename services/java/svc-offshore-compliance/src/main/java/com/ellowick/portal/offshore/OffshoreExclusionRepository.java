/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreExclusionRepository - generated from the policy administration domain model; maintained by hand since 2001-11-06.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens offshore exclusion after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2020-05-26
 */
@Repository
public class OffshoreExclusionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreExclusion> MAPPER = (rs, row) -> {
        OffshoreExclusion entity = new OffshoreExclusion();
        entity.setExclusionNo(rs.getString("EXCLUSION_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public OffshoreExclusionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreExclusion> findByContainerCount(int containerCount) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreExclusion> findByInsuredName(String insuredName) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreExclusion> findByContactEmail(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreExclusion> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreExclusion> findByPerilCode(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreExclusion> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreExclusion> findByPerilCode2(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreExclusion> findByExclusionNo(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<OffshoreExclusion> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreExclusion> findByCreatedBy(String createdBy) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreExclusion> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreExclusion> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreExclusion> findByInsuredName2(String insuredName) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreExclusion> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreExclusion> findByExclusionNo2(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<OffshoreExclusion> findByContainerCount2(int containerCount) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreExclusion> findByContainerCount3(int containerCount) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreExclusion> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreExclusion> findByContactEmail2(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreExclusion> findByContactEmail3(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreExclusion> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreExclusion> findByExclusionNo3(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<OffshoreExclusion> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreExclusion> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreExclusion> findByInsuredName3(String insuredName) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreExclusion> findByContactEmail4(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreExclusion> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreExclusion> findByPerilCode3(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreExclusion> findByInsuredName4(String insuredName) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreExclusion> findByExclusionNo4(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<OffshoreExclusion> findByContactEmail5(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreExclusion> findByContainerCount4(int containerCount) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreExclusion> findByPerilCode4(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreExclusion> findByExclusionNo5(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<OffshoreExclusion> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreExclusion> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreExclusion> findByExpiryDate8(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreExclusion> findByPerilCode5(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreExclusion> findByExpiryDate9(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreExclusion> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreExclusion> findByContactEmail6(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreExclusion> findByCreatedBy2(String createdBy) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreExclusion> findByContactEmail7(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreExclusion> findByExpiryDate10(LocalDate expiryDate) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreExclusion> findByExclusionNo6(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<OffshoreExclusion> findByInsuredName5(String insuredName) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreExclusion> findByContactEmail8(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, OFFSHORE_REF, CREATED_BY, CONTACT_EMAIL, DEDUCTIBLE_AMOUNT FROM ELW.OFFSHORE_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
