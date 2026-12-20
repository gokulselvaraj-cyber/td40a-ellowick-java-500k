/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceSurveyorRepository - generated from the policy administration domain model; maintained by hand since 1997-11-20.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches reinsurance surveyor when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2023-10-10
 */
@Repository
public class ReinsuranceSurveyorRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceSurveyor> MAPPER = (rs, row) -> {
        ReinsuranceSurveyor entity = new ReinsuranceSurveyor();
        entity.setSurveyorNo(rs.getString("SURVEYOR_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        return entity;
    };

    public ReinsuranceSurveyorRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceSurveyor> findByStatusCode(String statusCode) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceSurveyor> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceSurveyor> findByPriority(int priority) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceSurveyor> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceSurveyor> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceSurveyor> findByPriority2(int priority) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceSurveyor> findBySurveyorNo(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<ReinsuranceSurveyor> findByStatusCode2(String statusCode) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceSurveyor> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSurveyor> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSurveyor> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSurveyor> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceSurveyor> findBySurveyorNo2(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<ReinsuranceSurveyor> findBySurveyorNo3(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<ReinsuranceSurveyor> findByStatusCode3(String statusCode) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceSurveyor> findByInsuredName(String insuredName) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceSurveyor> findByInsuredName2(String insuredName) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByStatusCode4(String statusCode) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceSurveyor> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceSurveyor> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceSurveyor> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSurveyor> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceSurveyor> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceSurveyor> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSurveyor> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount9(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount10(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByStatusCode5(String statusCode) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount11(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findBySurveyorNo4(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<ReinsuranceSurveyor> findByDeductibleAmount9(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSurveyor> findByDeductibleAmount10(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSurveyor> findByPriority3(int priority) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceSurveyor> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceSurveyor> findByReinsuranceRef5(String reinsuranceRef) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceSurveyor> findByStatusCode6(String statusCode) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceSurveyor> findByDeductibleAmount11(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSurveyor> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceSurveyor> findBySurveyorNo5(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<ReinsuranceSurveyor> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceSurveyor> findBySurveyorNo6(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<ReinsuranceSurveyor> findByPriority4(int priority) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceSurveyor> findByInsuredName3(String insuredName) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceSurveyor> findBySurveyorNo7(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<ReinsuranceSurveyor> findByDeductibleAmount12(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount12(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount13(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByReinsuranceRef6(String reinsuranceRef) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount14(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceSurveyor> findByGrossAmount15(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceSurveyor> findByReinsuranceRef7(String reinsuranceRef) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceSurveyor> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT SURVEYOR_NO, REINSURANCE_REF, PORT_OF_LOADING, PRIORITY, DEDUCTIBLE_AMOUNT FROM ELW.REINSURANCE_SURVEYOR WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
