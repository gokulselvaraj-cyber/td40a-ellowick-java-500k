/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectInstalmentRepository - generated from the policy administration domain model; maintained by hand since 1994-02-26.
 */
package com.ellowick.portal.project;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates project instalment once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2014-04-06
 */
@Repository
public class ProjectInstalmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectInstalment> MAPPER = (rs, row) -> {
        ProjectInstalment entity = new ProjectInstalment();
        entity.setInstalmentNo(rs.getString("INSTALMENT_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public ProjectInstalmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectInstalment> findByCountryCode(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInstalment> findByCountryCode2(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInstalment> findByCountryCode3(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInstalment> findByProjectRef(String projectRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectInstalment> findByProjectRef2(String projectRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectInstalment> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectInstalment> findByCountryCode4(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInstalment> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectInstalment> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectInstalment> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInstalment> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectInstalment> findByCreatedBy(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectInstalment> findByInstalmentNo(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ProjectInstalment> findByCountryCode5(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInstalment> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectInstalment> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInstalment> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectInstalment> findByTreatyRef(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectInstalment> findByCountryCode6(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInstalment> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectInstalment> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInstalment> findByInstalmentNo2(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ProjectInstalment> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectInstalment> findByCountryCode7(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInstalment> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInstalment> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectInstalment> findByCountryCode8(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInstalment> findByInstalmentNo3(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ProjectInstalment> findByInstalmentNo4(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ProjectInstalment> findByInstalmentNo5(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ProjectInstalment> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInstalment> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectInstalment> findByProjectRef3(String projectRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectInstalment> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectInstalment> findByProjectRef4(String projectRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectInstalment> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectInstalment> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectInstalment> findByCreatedBy2(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectInstalment> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectInstalment> findByCountryCode9(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInstalment> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInstalment> findByCountryCode10(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInstalment> findByCountryCode11(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInstalment> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectInstalment> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectInstalment> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectInstalment> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectInstalment> findByInstalmentNo6(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ProjectInstalment> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectInstalment> findByCreatedBy3(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectInstalment> findByProjectRef5(String projectRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectInstalment> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectInstalment> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectInstalment> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectInstalment> findByProjectRef6(String projectRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectInstalment> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectInstalment> findByTreatyRef8(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectInstalment> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInstalment> findByProjectRef7(String projectRef) {
        String sql = "SELECT INSTALMENT_NO, PROJECT_REF, EXPIRY_DATE, TREATY_REF, COUNTRY_CODE FROM ELW.PROJECT_INSTALMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

}
