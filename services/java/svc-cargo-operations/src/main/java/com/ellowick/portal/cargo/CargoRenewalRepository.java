/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoRenewalRepository - generated from the policy administration domain model; maintained by hand since 2020-09-21.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates cargo renewal so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2007-05-20
 */
@Repository
public class CargoRenewalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoRenewal> MAPPER = (rs, row) -> {
        CargoRenewal entity = new CargoRenewal();
        entity.setRenewalNo(rs.getString("RENEWAL_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public CargoRenewalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoRenewal> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoRenewal> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoRenewal> findByInsuredName(String insuredName) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoRenewal> findByInsuredName2(String insuredName) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoRenewal> findByPerilCode(String perilCode) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoRenewal> findByContainerCount(int containerCount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoRenewal> findByLineCount(int lineCount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoRenewal> findByContainerCount2(int containerCount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoRenewal> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<CargoRenewal> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<CargoRenewal> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoRenewal> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoRenewal> findByRenewalNo(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<CargoRenewal> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<CargoRenewal> findByPerilCode2(String perilCode) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoRenewal> findByCargoRef(String cargoRef) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoRenewal> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<CargoRenewal> findByPerilCode3(String perilCode) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoRenewal> findByCargoRef2(String cargoRef) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoRenewal> findByCargoRef3(String cargoRef) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoRenewal> findByPerilCode4(String perilCode) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoRenewal> findByContainerCount3(int containerCount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoRenewal> findByCargoRef4(String cargoRef) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoRenewal> findByRenewalNo2(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<CargoRenewal> findByPerilCode5(String perilCode) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoRenewal> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<CargoRenewal> findByRenewalNo3(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<CargoRenewal> findByContainerCount4(int containerCount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoRenewal> findByContainerCount5(int containerCount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoRenewal> findByContainerCount6(int containerCount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoRenewal> findByCargoClass(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoRenewal> findByRenewalNo4(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<CargoRenewal> findByCargoRef5(String cargoRef) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoRenewal> findByContainerCount7(int containerCount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoRenewal> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoRenewal> findByContainerCount8(int containerCount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoRenewal> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoRenewal> findByInsuredName3(String insuredName) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoRenewal> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoRenewal> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoRenewal> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoRenewal> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoRenewal> findByPerilCode6(String perilCode) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoRenewal> findByCargoClass2(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoRenewal> findByCargoRef6(String cargoRef) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoRenewal> findByInsuredName4(String insuredName) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoRenewal> findByLineCount2(int lineCount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoRenewal> findByLineCount3(int lineCount) {
        String sql = "SELECT RENEWAL_NO, CARGO_REF, SURVEYOR_REF, LINE_COUNT, GROSS_AMOUNT FROM ELW.CARGO_RENEWAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

}
