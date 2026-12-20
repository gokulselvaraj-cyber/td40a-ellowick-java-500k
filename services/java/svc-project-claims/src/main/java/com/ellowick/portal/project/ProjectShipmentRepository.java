/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectShipmentRepository - generated from the policy administration domain model; maintained by hand since 2002-02-13.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates project shipment once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 1994-12-06
 */
@Repository
public class ProjectShipmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectShipment> MAPPER = (rs, row) -> {
        ProjectShipment entity = new ProjectShipment();
        entity.setShipmentNo(rs.getString("SHIPMENT_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        return entity;
    };

    public ProjectShipmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectShipment> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectShipment> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectShipment> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectShipment> findByProjectRef(String projectRef) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectShipment> findByLineCount(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectShipment> findByProjectRef2(String projectRef) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectShipment> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectShipment> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectShipment> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectShipment> findByProjectRef3(String projectRef) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectShipment> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectShipment> findByLineCount2(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectShipment> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectShipment> findByShipmentNo(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ProjectShipment> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectShipment> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectShipment> findByVesselName(String vesselName) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectShipment> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectShipment> findByShipmentNo2(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ProjectShipment> findByShipmentNo3(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ProjectShipment> findByShipmentNo4(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ProjectShipment> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectShipment> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectShipment> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectShipment> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectShipment> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectShipment> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectShipment> findByLineCount3(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectShipment> findByShipmentNo5(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ProjectShipment> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectShipment> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectShipment> findByLineCount4(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectShipment> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectShipment> findByShipmentNo6(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ProjectShipment> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectShipment> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectShipment> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectShipment> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectShipment> findByProjectRef4(String projectRef) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectShipment> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectShipment> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectShipment> findByLineCount5(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectShipment> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectShipment> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectShipment> findByVesselName2(String vesselName) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectShipment> findByShipmentNo7(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ProjectShipment> findByProjectRef5(String projectRef) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectShipment> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectShipment> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectShipment> findByShipmentNo8(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<ProjectShipment> findByProjectRef6(String projectRef) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectShipment> findByVesselName3(String vesselName) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ProjectShipment> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT SHIPMENT_NO, PROJECT_REF, EFFECTIVE_DATE, SUM_INSURED, LINE_COUNT FROM ELW.PROJECT_SHIPMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

}
