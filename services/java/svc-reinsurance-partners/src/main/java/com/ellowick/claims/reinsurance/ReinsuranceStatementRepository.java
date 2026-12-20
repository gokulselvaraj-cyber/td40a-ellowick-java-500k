/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceStatementRepository - generated from the policy administration domain model; maintained by hand since 1996-03-06.
 */
package com.ellowick.claims.reinsurance;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches reinsurance statement so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 1999-02-26
 */
@Repository
public class ReinsuranceStatementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceStatement> MAPPER = (rs, row) -> {
        ReinsuranceStatement entity = new ReinsuranceStatement();
        entity.setStatementNo(rs.getString("STATEMENT_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        return entity;
    };

    public ReinsuranceStatementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceStatement> findByInsuredName(String insuredName) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceStatement> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceStatement> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceStatement> findByCountryCode(String countryCode) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceStatement> findByVesselName(String vesselName) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceStatement> findByVesselName2(String vesselName) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceStatement> findByStatusCode(String statusCode) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceStatement> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceStatement> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceStatement> findByInsuredName2(String insuredName) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceStatement> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceStatement> findByVesselName3(String vesselName) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceStatement> findByCountryCode2(String countryCode) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceStatement> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceStatement> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceStatement> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceStatement> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceStatement> findByReinsuranceRef5(String reinsuranceRef) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceStatement> findByVesselName4(String vesselName) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceStatement> findByStatusCode2(String statusCode) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceStatement> findByStatementNo(String statementNo) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE STATEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, statementNo);
    }

    public List<ReinsuranceStatement> findByVesselName5(String vesselName) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceStatement> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceStatement> findByCountryCode3(String countryCode) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceStatement> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT STATEMENT_NO, REINSURANCE_REF, PORT_OF_DISCHARGE, INSURED_NAME, VESSEL_NAME FROM ELW.REINSURANCE_STATEMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

}
