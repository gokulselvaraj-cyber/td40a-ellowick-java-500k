/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectManifestRepository - generated from the policy administration domain model; maintained by hand since 1994-11-07.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates project manifest for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2009-10-20
 */
@Repository
public class ProjectManifestRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectManifest> MAPPER = (rs, row) -> {
        ProjectManifest entity = new ProjectManifest();
        entity.setManifestNo(rs.getString("MANIFEST_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public ProjectManifestRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectManifest> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectManifest> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectManifest> findByVoyageRef(String voyageRef) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectManifest> findByCountryCode(String countryCode) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectManifest> findByCountryCode2(String countryCode) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectManifest> findByInsuredName(String insuredName) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectManifest> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectManifest> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectManifest> findByProjectRef(String projectRef) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectManifest> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectManifest> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectManifest> findByProjectRef2(String projectRef) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectManifest> findByCountryCode3(String countryCode) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectManifest> findByQuantity(int quantity) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectManifest> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectManifest> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectManifest> findByProjectRef3(String projectRef) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectManifest> findByCountryCode4(String countryCode) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectManifest> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectManifest> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectManifest> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectManifest> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectManifest> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectManifest> findByInsuredName2(String insuredName) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectManifest> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectManifest> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectManifest> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectManifest> findByCountryCode5(String countryCode) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectManifest> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectManifest> findByInsuredName3(String insuredName) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectManifest> findByProjectRef4(String projectRef) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectManifest> findByCountryCode6(String countryCode) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectManifest> findByCountryCode7(String countryCode) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectManifest> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectManifest> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectManifest> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectManifest> findByQuantity2(int quantity) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectManifest> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectManifest> findByLineCount(int lineCount) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectManifest> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectManifest> findByProjectRef5(String projectRef) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectManifest> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT MANIFEST_NO, PROJECT_REF, INSURED_NAME, SURVEYOR_REF, TAX_AMOUNT FROM ELW.PROJECT_MANIFEST WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

}
