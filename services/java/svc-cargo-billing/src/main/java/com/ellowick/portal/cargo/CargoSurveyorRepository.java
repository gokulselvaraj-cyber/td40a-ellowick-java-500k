/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoSurveyorRepository - generated from the policy administration domain model; maintained by hand since 1997-12-09.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates cargo surveyor for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2013-09-14
 */
@Repository
public class CargoSurveyorRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoSurveyor> MAPPER = (rs, row) -> {
        CargoSurveyor entity = new CargoSurveyor();
        entity.setSurveyorNo(rs.getString("SURVEYOR_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        return entity;
    };

    public CargoSurveyorRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoSurveyor> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoSurveyor> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoSurveyor> findByVesselName(String vesselName) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoSurveyor> findByCargoClass(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoSurveyor> findByCountryCode(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoSurveyor> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoSurveyor> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoSurveyor> findBySurveyorNo(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<CargoSurveyor> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoSurveyor> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoSurveyor> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoSurveyor> findBySurveyorNo2(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<CargoSurveyor> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoSurveyor> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoSurveyor> findByInsuredName(String insuredName) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoSurveyor> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoSurveyor> findByCountryCode2(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoSurveyor> findByCargoRef(String cargoRef) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoSurveyor> findByVesselName2(String vesselName) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoSurveyor> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoSurveyor> findByCountryCode3(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoSurveyor> findByInsuredName2(String insuredName) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoSurveyor> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoSurveyor> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoSurveyor> findByInsuredName3(String insuredName) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoSurveyor> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoSurveyor> findByCountryCode4(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoSurveyor> findByPerilCode(String perilCode) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoSurveyor> findByVesselName3(String vesselName) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoSurveyor> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoSurveyor> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoSurveyor> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoSurveyor> findByCountryCode5(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoSurveyor> findByCargoClass2(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoSurveyor> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoSurveyor> findByCargoRef2(String cargoRef) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoSurveyor> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoSurveyor> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoSurveyor> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoSurveyor> findByVesselName4(String vesselName) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoSurveyor> findByCreatedTs8(Instant createdTs) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoSurveyor> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoSurveyor> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT SURVEYOR_NO, CARGO_REF, TREATY_REF, CURRENCY_CODE, INSURED_NAME FROM ELW.CARGO_SURVEYOR WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
