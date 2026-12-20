/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectPerilRepository - generated from the policy administration domain model; maintained by hand since 2002-02-09.
 */
package com.ellowick.portal.project;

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
 * Component that reverses project peril once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2002-08-05
 */
@Repository
public class ProjectPerilRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectPeril> MAPPER = (rs, row) -> {
        ProjectPeril entity = new ProjectPeril();
        entity.setPerilNo(rs.getString("PERIL_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public ProjectPerilRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectPeril> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectPeril> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectPeril> findByContainerCount(int containerCount) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectPeril> findByPerilNo(String perilNo) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<ProjectPeril> findByInsuredName(String insuredName) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectPeril> findByPerilNo2(String perilNo) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<ProjectPeril> findByProjectRef(String projectRef) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPeril> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectPeril> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectPeril> findByProjectRef2(String projectRef) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPeril> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectPeril> findByInsuredName2(String insuredName) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectPeril> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectPeril> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectPeril> findByProjectRef3(String projectRef) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPeril> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectPeril> findByContactEmail(String contactEmail) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectPeril> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectPeril> findByInsuredName3(String insuredName) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectPeril> findByVesselName(String vesselName) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectPeril> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectPeril> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectPeril> findByContactEmail2(String contactEmail) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectPeril> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectPeril> findByContainerCount2(int containerCount) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectPeril> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectPeril> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectPeril> findByVesselName2(String vesselName) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectPeril> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectPeril> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectPeril> findByInsuredName4(String insuredName) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectPeril> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectPeril> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectPeril> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectPeril> findByPerilNo3(String perilNo) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<ProjectPeril> findByPerilNo4(String perilNo) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<ProjectPeril> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectPeril> findByPerilNo5(String perilNo) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<ProjectPeril> findByProjectRef4(String projectRef) {
        String sql = "SELECT PERIL_NO, PROJECT_REF, SETTLEMENT_DATE, CURRENCY_CODE, GROSS_WEIGHT_KG FROM ELW.PROJECT_PERIL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

}
