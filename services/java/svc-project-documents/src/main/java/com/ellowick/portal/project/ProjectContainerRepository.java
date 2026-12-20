/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectContainerRepository - generated from the policy administration domain model; maintained by hand since 2025-01-06.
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
 * Component that reconciles project container for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2013-12-19
 */
@Repository
public class ProjectContainerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectContainer> MAPPER = (rs, row) -> {
        ProjectContainer entity = new ProjectContainer();
        entity.setContainerNo(rs.getString("CONTAINER_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public ProjectContainerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectContainer> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectContainer> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectContainer> findByProjectRef(String projectRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectContainer> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectContainer> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectContainer> findByPerilCode(String perilCode) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectContainer> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectContainer> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectContainer> findByContainerNo(String containerNo) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<ProjectContainer> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectContainer> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectContainer> findByRemarks(String remarks) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectContainer> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectContainer> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectContainer> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectContainer> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectContainer> findByRemarks2(String remarks) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectContainer> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectContainer> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectContainer> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectContainer> findByPerilCode2(String perilCode) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectContainer> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectContainer> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectContainer> findByQuantity(int quantity) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectContainer> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectContainer> findByRemarks3(String remarks) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectContainer> findByContainerNo2(String containerNo) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<ProjectContainer> findByProjectRef2(String projectRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectContainer> findByPerilCode3(String perilCode) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectContainer> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectContainer> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectContainer> findByRemarks4(String remarks) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectContainer> findByProjectRef3(String projectRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectContainer> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectContainer> findByRemarks5(String remarks) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectContainer> findByProjectRef4(String projectRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectContainer> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectContainer> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectContainer> findByRemarks6(String remarks) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectContainer> findByContainerNo3(String containerNo) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<ProjectContainer> findByPerilCode4(String perilCode) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectContainer> findByQuantity2(int quantity) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectContainer> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectContainer> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectContainer> findByPerilCode5(String perilCode) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectContainer> findByPerilCode6(String perilCode) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectContainer> findByCreatedBy(String createdBy) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectContainer> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectContainer> findByContainerNo4(String containerNo) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<ProjectContainer> findByRemarks7(String remarks) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectContainer> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectContainer> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectContainer> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectContainer> findByPerilCode7(String perilCode) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ProjectContainer> findByRemarks8(String remarks) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectContainer> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectContainer> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT CONTAINER_NO, PROJECT_REF, QUANTITY, RESERVE_AMOUNT, PERIL_CODE FROM ELW.PROJECT_CONTAINER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
