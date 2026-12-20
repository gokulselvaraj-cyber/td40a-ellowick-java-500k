/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandManifestRepository - generated from the policy administration domain model; maintained by hand since 2011-02-04.
 */
package com.ellowick.portal.inland;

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
 * Component that flags inland manifest for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2000-03-18
 */
@Repository
public class InlandManifestRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandManifest> MAPPER = (rs, row) -> {
        InlandManifest entity = new InlandManifest();
        entity.setManifestNo(rs.getString("MANIFEST_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public InlandManifestRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandManifest> findByManifestNo(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<InlandManifest> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandManifest> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandManifest> findByCargoClass(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandManifest> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandManifest> findByStatusCode(String statusCode) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandManifest> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandManifest> findByManifestNo2(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<InlandManifest> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandManifest> findByManifestNo3(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<InlandManifest> findByCargoClass2(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandManifest> findByContainerCount(int containerCount) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandManifest> findByContainerCount2(int containerCount) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandManifest> findByInlandRef(String inlandRef) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandManifest> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandManifest> findByStatusCode2(String statusCode) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandManifest> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandManifest> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandManifest> findByInlandRef2(String inlandRef) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandManifest> findByStatusCode3(String statusCode) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandManifest> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandManifest> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandManifest> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandManifest> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandManifest> findByCargoClass3(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandManifest> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandManifest> findByVesselName(String vesselName) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandManifest> findByCargoClass4(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandManifest> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandManifest> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandManifest> findByCountryCode(String countryCode) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandManifest> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT MANIFEST_NO, INLAND_REF, STATUS_CODE, PORT_OF_LOADING, NET_AMOUNT FROM ELW.INLAND_MANIFEST WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

}
