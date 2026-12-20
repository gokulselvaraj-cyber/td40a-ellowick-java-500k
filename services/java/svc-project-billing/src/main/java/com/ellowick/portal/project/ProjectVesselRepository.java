/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectVesselRepository - generated from the policy administration domain model; maintained by hand since 2003-11-21.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads project vessel when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2009-03-12
 */
@Repository
public class ProjectVesselRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectVessel> MAPPER = (rs, row) -> {
        ProjectVessel entity = new ProjectVessel();
        entity.setVesselNo(rs.getString("VESSEL_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public ProjectVesselRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectVessel> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectVessel> findByVesselNo(String vesselNo) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<ProjectVessel> findByVesselNo2(String vesselNo) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<ProjectVessel> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectVessel> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectVessel> findByQuantity(int quantity) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectVessel> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectVessel> findByLineCount(int lineCount) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectVessel> findByProjectRef(String projectRef) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectVessel> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectVessel> findByPriority(int priority) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectVessel> findByLineCount2(int lineCount) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectVessel> findByProjectRef2(String projectRef) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectVessel> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectVessel> findByVesselNo3(String vesselNo) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<ProjectVessel> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectVessel> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectVessel> findByLineCount3(int lineCount) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectVessel> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectVessel> findByCountryCode(String countryCode) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectVessel> findByCreatedBy(String createdBy) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectVessel> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectVessel> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectVessel> findByLineCount4(int lineCount) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectVessel> findByBrokerRef(String brokerRef) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectVessel> findByCountryCode2(String countryCode) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectVessel> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectVessel> findByLineCount5(int lineCount) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectVessel> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectVessel> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectVessel> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectVessel> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT VESSEL_NO, PROJECT_REF, SURVEYOR_REF, PRIORITY, PORT_OF_LOADING FROM ELW.PROJECT_VESSEL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

}
