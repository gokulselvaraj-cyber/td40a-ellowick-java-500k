/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectRouteRepository - generated from the policy administration domain model; maintained by hand since 2006-03-15.
 */
package com.ellowick.claims.project;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles project route for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 1997-06-27
 */
@Repository
public class ProjectRouteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectRoute> MAPPER = (rs, row) -> {
        ProjectRoute entity = new ProjectRoute();
        entity.setRouteNo(rs.getString("ROUTE_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setRemarks(rs.getString("REMARKS"));
        return entity;
    };

    public ProjectRouteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectRoute> findByProjectRef(String projectRef) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectRoute> findByRouteNo(String routeNo) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<ProjectRoute> findByContainerCount(int containerCount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectRoute> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectRoute> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectRoute> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectRoute> findByProjectRef2(String projectRef) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectRoute> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectRoute> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectRoute> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectRoute> findByProjectRef3(String projectRef) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectRoute> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectRoute> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectRoute> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectRoute> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectRoute> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectRoute> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectRoute> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectRoute> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectRoute> findByProjectRef4(String projectRef) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectRoute> findByRouteNo2(String routeNo) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<ProjectRoute> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectRoute> findByProjectRef5(String projectRef) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectRoute> findByProjectRef6(String projectRef) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectRoute> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectRoute> findByContainerCount2(int containerCount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectRoute> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectRoute> findByRemarks(String remarks) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectRoute> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectRoute> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectRoute> findByProjectRef7(String projectRef) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectRoute> findByProjectRef8(String projectRef) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectRoute> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectRoute> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectRoute> findByContainerCount3(int containerCount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectRoute> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectRoute> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ProjectRoute> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectRoute> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectRoute> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, PROJECT_REF, DEDUCTIBLE_AMOUNT, GROSS_WEIGHT_KG, GROSS_AMOUNT FROM ELW.PROJECT_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
