/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoShipmentRepository - generated from the policy administration domain model; maintained by hand since 2012-06-15.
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
 * Component that reverses cargo shipment once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2019-10-23
 */
@Repository
public class CargoShipmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoShipment> MAPPER = (rs, row) -> {
        CargoShipment entity = new CargoShipment();
        entity.setShipmentNo(rs.getString("SHIPMENT_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public CargoShipmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoShipment> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoShipment> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoShipment> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoShipment> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoShipment> findByCreatedBy(String createdBy) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoShipment> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoShipment> findByRemarks(String remarks) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoShipment> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoShipment> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoShipment> findByPriority(int priority) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoShipment> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoShipment> findByCargoRef(String cargoRef) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoShipment> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<CargoShipment> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<CargoShipment> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoShipment> findByPriority2(int priority) {
        String sql = "SELECT SHIPMENT_NO, CARGO_REF, LIEN_FLAG, CREATED_BY, RESERVE_AMOUNT FROM ELW.CARGO_SHIPMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
