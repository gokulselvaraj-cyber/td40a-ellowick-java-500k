/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineIncidentRepository - generated from the policy administration domain model; maintained by hand since 1997-11-06.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches marine incident for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2011-12-07
 */
@Repository
public class MarineIncidentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineIncident> MAPPER = (rs, row) -> {
        MarineIncident entity = new MarineIncident();
        entity.setIncidentNo(rs.getString("INCIDENT_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public MarineIncidentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineIncident> findByMarineRef(String marineRef) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineIncident> findByLineCount(int lineCount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineIncident> findByMarineRef2(String marineRef) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineIncident> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineIncident> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineIncident> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineIncident> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineIncident> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineIncident> findByIncidentNo(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<MarineIncident> findByStatusCode(String statusCode) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineIncident> findByLineCount2(int lineCount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineIncident> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineIncident> findByInsuredName(String insuredName) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineIncident> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineIncident> findByIncidentNo2(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<MarineIncident> findByStatusCode2(String statusCode) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineIncident> findByStatusCode3(String statusCode) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineIncident> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineIncident> findByMarineRef3(String marineRef) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineIncident> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineIncident> findByLineCount3(int lineCount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineIncident> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineIncident> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineIncident> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineIncident> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineIncident> findByIncidentNo3(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<MarineIncident> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineIncident> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineIncident> findByLineCount4(int lineCount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineIncident> findByIncidentNo4(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<MarineIncident> findByInsuredName2(String insuredName) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineIncident> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineIncident> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineIncident> findByMarineRef4(String marineRef) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineIncident> findByStatusCode4(String statusCode) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineIncident> findByVoyageRef7(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineIncident> findByVoyageRef8(String voyageRef) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineIncident> findByStatusCode5(String statusCode) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineIncident> findByInsuredName3(String insuredName) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineIncident> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineIncident> findByStatusCode6(String statusCode) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineIncident> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineIncident> findByInsuredName4(String insuredName) {
        String sql = "SELECT INCIDENT_NO, MARINE_REF, INSURED_NAME, EFFECTIVE_DATE, VOYAGE_REF FROM ELW.MARINE_INCIDENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

}
