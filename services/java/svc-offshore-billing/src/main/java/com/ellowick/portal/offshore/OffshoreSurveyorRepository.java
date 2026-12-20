/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreSurveyorRepository - generated from the policy administration domain model; maintained by hand since 1998-10-28.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches offshore surveyor for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 1996-05-11
 */
@Repository
public class OffshoreSurveyorRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreSurveyor> MAPPER = (rs, row) -> {
        OffshoreSurveyor entity = new OffshoreSurveyor();
        entity.setSurveyorNo(rs.getString("SURVEYOR_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public OffshoreSurveyorRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreSurveyor> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreSurveyor> findByCreatedBy(String createdBy) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreSurveyor> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreSurveyor> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreSurveyor> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreSurveyor> findByCargoClass(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreSurveyor> findByContainerCount(int containerCount) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreSurveyor> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreSurveyor> findByCargoClass2(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreSurveyor> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreSurveyor> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreSurveyor> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreSurveyor> findByCreatedBy2(String createdBy) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreSurveyor> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreSurveyor> findByCargoClass3(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreSurveyor> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreSurveyor> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreSurveyor> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreSurveyor> findByContainerCount2(int containerCount) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreSurveyor> findByLineCount(int lineCount) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreSurveyor> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreSurveyor> findByCreatedBy3(String createdBy) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreSurveyor> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreSurveyor> findByCargoClass4(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreSurveyor> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreSurveyor> findBySurveyorNo(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<OffshoreSurveyor> findByLineCount2(int lineCount) {
        String sql = "SELECT SURVEYOR_NO, OFFSHORE_REF, LINE_COUNT, CONTAINER_COUNT, PORT_OF_DISCHARGE FROM ELW.OFFSHORE_SURVEYOR WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

}
