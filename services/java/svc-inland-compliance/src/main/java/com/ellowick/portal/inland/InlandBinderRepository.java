/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandBinderRepository - generated from the policy administration domain model; maintained by hand since 2006-05-11.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches inland binder before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2013-03-15
 */
@Repository
public class InlandBinderRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandBinder> MAPPER = (rs, row) -> {
        InlandBinder entity = new InlandBinder();
        entity.setBinderNo(rs.getString("BINDER_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public InlandBinderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandBinder> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandBinder> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandBinder> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandBinder> findByInlandRef(String inlandRef) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandBinder> findByBinderNo(String binderNo) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<InlandBinder> findByVesselName(String vesselName) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBinder> findByVesselName2(String vesselName) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBinder> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandBinder> findByBinderNo2(String binderNo) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<InlandBinder> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandBinder> findByInlandRef2(String inlandRef) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandBinder> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandBinder> findByVesselName3(String vesselName) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBinder> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandBinder> findByInlandRef3(String inlandRef) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandBinder> findByVesselName4(String vesselName) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBinder> findByInlandRef4(String inlandRef) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandBinder> findByVesselName5(String vesselName) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBinder> findByCountryCode(String countryCode) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandBinder> findByVesselName6(String vesselName) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBinder> findByVesselName7(String vesselName) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBinder> findByBinderNo3(String binderNo) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<InlandBinder> findByVesselName8(String vesselName) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBinder> findByPriority(int priority) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandBinder> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandBinder> findByCountryCode2(String countryCode) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandBinder> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandBinder> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandBinder> findByCountryCode3(String countryCode) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandBinder> findByPerilCode(String perilCode) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandBinder> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandBinder> findByVesselName9(String vesselName) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBinder> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandBinder> findByBinderNo4(String binderNo) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<InlandBinder> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandBinder> findByInlandRef5(String inlandRef) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandBinder> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandBinder> findByPriority2(int priority) {
        String sql = "SELECT BINDER_NO, INLAND_REF, VESSEL_NAME, PRIORITY, PERIL_CODE FROM ELW.INLAND_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
