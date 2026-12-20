/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoConditionRepository - generated from the policy administration domain model; maintained by hand since 2022-06-02.
 */
package com.ellowick.claims.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates cargo condition for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2006-08-12
 */
@Repository
public class CargoConditionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoCondition> MAPPER = (rs, row) -> {
        CargoCondition entity = new CargoCondition();
        entity.setConditionNo(rs.getString("CONDITION_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public CargoConditionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoCondition> findByConditionNo(String conditionNo) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<CargoCondition> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoCondition> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoCondition> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoCondition> findByContainerCount(int containerCount) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoCondition> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoCondition> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoCondition> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoCondition> findByCargoRef(String cargoRef) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCondition> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoCondition> findByConditionNo2(String conditionNo) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<CargoCondition> findByConditionNo3(String conditionNo) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<CargoCondition> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoCondition> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoCondition> findByConditionNo4(String conditionNo) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<CargoCondition> findByContainerCount2(int containerCount) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoCondition> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoCondition> findByCreatedBy(String createdBy) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoCondition> findByCargoRef2(String cargoRef) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCondition> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoCondition> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoCondition> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoCondition> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoCondition> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoCondition> findByConditionNo5(String conditionNo) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<CargoCondition> findByCargoRef3(String cargoRef) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCondition> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoCondition> findByCargoRef4(String cargoRef) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCondition> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<CargoCondition> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoCondition> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoCondition> findByVesselName(String vesselName) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoCondition> findByVesselName2(String vesselName) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoCondition> findByCargoRef5(String cargoRef) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCondition> findByCargoRef6(String cargoRef) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCondition> findByVesselName3(String vesselName) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoCondition> findByVesselName4(String vesselName) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoCondition> findByVesselName5(String vesselName) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoCondition> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoCondition> findByQuantity(int quantity) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoCondition> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoCondition> findByCargoRef7(String cargoRef) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCondition> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoCondition> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoCondition> findByContainerCount3(int containerCount) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoCondition> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoCondition> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoCondition> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoCondition> findByConditionNo6(String conditionNo) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CONDITION_NO = ?";
        return jdbc.query(sql, MAPPER, conditionNo);
    }

    public List<CargoCondition> findByQuantity2(int quantity) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoCondition> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoCondition> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoCondition> findByContainerCount4(int containerCount) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoCondition> findByVesselName6(String vesselName) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoCondition> findByVesselName7(String vesselName) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoCondition> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoCondition> findBySumInsured8(BigDecimal sumInsured) {
        String sql = "SELECT CONDITION_NO, CARGO_REF, CONTAINER_COUNT, CREATED_TS, CREATED_BY FROM ELW.CARGO_CONDITION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

}
