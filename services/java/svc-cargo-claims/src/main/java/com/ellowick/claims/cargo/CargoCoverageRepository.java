/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoCoverageRepository - generated from the policy administration domain model; maintained by hand since 1998-06-10.
 */
package com.ellowick.claims.cargo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches cargo coverage ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2002-10-20
 */
@Repository
public class CargoCoverageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoCoverage> MAPPER = (rs, row) -> {
        CargoCoverage entity = new CargoCoverage();
        entity.setCoverageNo(rs.getString("COVERAGE_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public CargoCoverageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoCoverage> findByCoverageNo(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<CargoCoverage> findByCargoRef(String cargoRef) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCoverage> findByContactEmail(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoCoverage> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoCoverage> findByContactEmail2(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoCoverage> findByRemarks(String remarks) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoCoverage> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoCoverage> findByCoverageNo2(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<CargoCoverage> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoCoverage> findByVesselName(String vesselName) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoCoverage> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoCoverage> findByRemarks2(String remarks) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoCoverage> findByContainerCount(int containerCount) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoCoverage> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoCoverage> findByInsuredName(String insuredName) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoCoverage> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<CargoCoverage> findByVesselName2(String vesselName) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoCoverage> findByVesselName3(String vesselName) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoCoverage> findByContainerCount2(int containerCount) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoCoverage> findByContainerCount3(int containerCount) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoCoverage> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoCoverage> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoCoverage> findByRemarks3(String remarks) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoCoverage> findByContactEmail3(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoCoverage> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoCoverage> findByCoverageNo3(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, CARGO_REF, CONTACT_EMAIL, VESSEL_NAME, CONTAINER_COUNT FROM ELW.CARGO_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

}
