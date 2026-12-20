/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoInstalmentRepository - generated from the policy administration domain model; maintained by hand since 1999-06-03.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on cargo instalment for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2023-02-14
 */
@Repository
public class CargoInstalmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoInstalment> MAPPER = (rs, row) -> {
        CargoInstalment entity = new CargoInstalment();
        entity.setInstalmentNo(rs.getString("INSTALMENT_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public CargoInstalmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoInstalment> findByQuantity(int quantity) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoInstalment> findByCargoClass(String cargoClass) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoInstalment> findByCargoRef(String cargoRef) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoInstalment> findByCreatedBy(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoInstalment> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoInstalment> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoInstalment> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoInstalment> findByCargoRef2(String cargoRef) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoInstalment> findByInstalmentNo(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<CargoInstalment> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoInstalment> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoInstalment> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoInstalment> findByCreatedBy2(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoInstalment> findByCargoClass2(String cargoClass) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoInstalment> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoInstalment> findByCargoRef3(String cargoRef) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoInstalment> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoInstalment> findByQuantity2(int quantity) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoInstalment> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoInstalment> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoInstalment> findByCargoRef4(String cargoRef) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoInstalment> findByStatusCode(String statusCode) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoInstalment> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoInstalment> findByCreatedBy3(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoInstalment> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoInstalment> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoInstalment> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoInstalment> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoInstalment> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoInstalment> findByCargoRef5(String cargoRef) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoInstalment> findByCargoRef6(String cargoRef) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoInstalment> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoInstalment> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoInstalment> findByInstalmentNo2(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<CargoInstalment> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoInstalment> findByCargoRef7(String cargoRef) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoInstalment> findByInstalmentNo3(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<CargoInstalment> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoInstalment> findByStatusCode2(String statusCode) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoInstalment> findByQuantity3(int quantity) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoInstalment> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoInstalment> findByStatusCode3(String statusCode) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoInstalment> findByStatusCode4(String statusCode) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoInstalment> findByQuantity4(int quantity) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoInstalment> findByStatusCode5(String statusCode) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoInstalment> findByCreatedBy4(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoInstalment> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoInstalment> findByCargoClass3(String cargoClass) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoInstalment> findByInstalmentNo4(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<CargoInstalment> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoInstalment> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoInstalment> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoInstalment> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, CARGO_REF, CARGO_CLASS, CANCELLED_FLAG, SETTLEMENT_DATE FROM ELW.CARGO_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

}
