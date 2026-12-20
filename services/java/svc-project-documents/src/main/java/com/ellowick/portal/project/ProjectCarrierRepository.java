/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectCarrierRepository - generated from the policy administration domain model; maintained by hand since 1994-10-07.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on project carrier after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2025-06-04
 */
@Repository
public class ProjectCarrierRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectCarrier> MAPPER = (rs, row) -> {
        ProjectCarrier entity = new ProjectCarrier();
        entity.setCarrierNo(rs.getString("CARRIER_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public ProjectCarrierRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectCarrier> findByCarrierNo(String carrierNo) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<ProjectCarrier> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectCarrier> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectCarrier> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectCarrier> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCarrier> findByPriority(int priority) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCarrier> findByProjectRef(String projectRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCarrier> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectCarrier> findByProjectRef2(String projectRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCarrier> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCarrier> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectCarrier> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectCarrier> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectCarrier> findByCarrierNo2(String carrierNo) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<ProjectCarrier> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectCarrier> findByPriority2(int priority) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCarrier> findByPriority3(int priority) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCarrier> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectCarrier> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCarrier> findByCarrierNo3(String carrierNo) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<ProjectCarrier> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectCarrier> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectCarrier> findByProjectRef3(String projectRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCarrier> findByProjectRef4(String projectRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCarrier> findByProjectRef5(String projectRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCarrier> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectCarrier> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectCarrier> findByCarrierNo4(String carrierNo) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<ProjectCarrier> findByInsuredName(String insuredName) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectCarrier> findByPriority4(int priority) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCarrier> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCarrier> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectCarrier> findByProjectRef6(String projectRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCarrier> findByCarrierNo5(String carrierNo) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<ProjectCarrier> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCarrier> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectCarrier> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectCarrier> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectCarrier> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectCarrier> findByCarrierNo6(String carrierNo) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<ProjectCarrier> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectCarrier> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectCarrier> findByProjectRef7(String projectRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCarrier> findByInsuredName2(String insuredName) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectCarrier> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectCarrier> findByPriority5(int priority) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCarrier> findByPriority6(int priority) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCarrier> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectCarrier> findByVoyageRef7(String voyageRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectCarrier> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectCarrier> findByPriority7(int priority) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCarrier> findByPriority8(int priority) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCarrier> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectCarrier> findByVoyageRef8(String voyageRef) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectCarrier> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectCarrier> findByPriority9(int priority) {
        String sql = "SELECT CARRIER_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, VOYAGE_REF FROM ELW.PROJECT_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
