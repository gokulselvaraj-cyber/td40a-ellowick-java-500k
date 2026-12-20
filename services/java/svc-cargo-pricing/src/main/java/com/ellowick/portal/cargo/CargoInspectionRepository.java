/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoInspectionRepository - generated from the policy administration domain model; maintained by hand since 2004-05-08.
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
 * Component that posts cargo inspection after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2010-07-26
 */
@Repository
public class CargoInspectionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoInspection> MAPPER = (rs, row) -> {
        CargoInspection entity = new CargoInspection();
        entity.setInspectionNo(rs.getString("INSPECTION_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public CargoInspectionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoInspection> findByContainerCount(int containerCount) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoInspection> findByVesselName(String vesselName) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoInspection> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoInspection> findByVesselName2(String vesselName) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoInspection> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoInspection> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoInspection> findByCargoRef(String cargoRef) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoInspection> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoInspection> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoInspection> findByQuantity(int quantity) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoInspection> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoInspection> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoInspection> findByInspectionNo(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<CargoInspection> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoInspection> findByInspectionNo2(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<CargoInspection> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoInspection> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoInspection> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoInspection> findByInspectionNo3(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<CargoInspection> findByQuantity2(int quantity) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoInspection> findByCargoRef2(String cargoRef) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoInspection> findByQuantity3(int quantity) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoInspection> findByInspectionNo4(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<CargoInspection> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoInspection> findByInspectionNo5(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<CargoInspection> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoInspection> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoInspection> findByCargoRef3(String cargoRef) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoInspection> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoInspection> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoInspection> findByVesselName3(String vesselName) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoInspection> findByCargoRef4(String cargoRef) {
        String sql = "SELECT INSPECTION_NO, CARGO_REF, CANCELLED_FLAG, PORT_OF_DISCHARGE, VESSEL_NAME FROM ELW.CARGO_INSPECTION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

}
