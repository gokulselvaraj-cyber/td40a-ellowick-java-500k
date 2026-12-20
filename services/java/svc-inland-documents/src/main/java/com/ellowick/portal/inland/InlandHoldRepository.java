/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandHoldRepository - generated from the policy administration domain model; maintained by hand since 2003-12-06.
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
 * Component that extracts inland hold for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2006-06-20
 */
@Repository
public class InlandHoldRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandHold> MAPPER = (rs, row) -> {
        InlandHold entity = new InlandHold();
        entity.setHoldNo(rs.getString("HOLD_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public InlandHoldRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandHold> findByRemarks(String remarks) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandHold> findByInsuredName(String insuredName) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandHold> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandHold> findByHoldNo(String holdNo) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE HOLD_NO = ?";
        return jdbc.query(sql, MAPPER, holdNo);
    }

    public List<InlandHold> findByInsuredName2(String insuredName) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandHold> findByRemarks2(String remarks) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandHold> findByCreatedBy(String createdBy) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandHold> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandHold> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandHold> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandHold> findByInlandRef(String inlandRef) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandHold> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandHold> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandHold> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandHold> findByCreatedBy2(String createdBy) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandHold> findByCreatedBy3(String createdBy) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandHold> findByInsuredName3(String insuredName) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandHold> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandHold> findByInlandRef2(String inlandRef) {
        String sql = "SELECT HOLD_NO, INLAND_REF, PORT_OF_DISCHARGE, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.INLAND_HOLD WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

}
