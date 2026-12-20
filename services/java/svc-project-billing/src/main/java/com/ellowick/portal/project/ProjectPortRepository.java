/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectPortRepository - generated from the policy administration domain model; maintained by hand since 2012-04-04.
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
 * Component that loads project port once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2025-03-08
 */
@Repository
public class ProjectPortRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectPort> MAPPER = (rs, row) -> {
        ProjectPort entity = new ProjectPort();
        entity.setPortNo(rs.getString("PORT_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public ProjectPortRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectPort> findByBrokerRef(String brokerRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectPort> findByPriority(int priority) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectPort> findByProjectRef(String projectRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPort> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectPort> findByQuantity(int quantity) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectPort> findByRemarks(String remarks) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectPort> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectPort> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectPort> findByTreatyRef(String treatyRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectPort> findByProjectRef2(String projectRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPort> findByCountryCode(String countryCode) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectPort> findByPriority2(int priority) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectPort> findByInsuredName(String insuredName) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectPort> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectPort> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectPort> findByProjectRef3(String projectRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPort> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectPort> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectPort> findByRemarks2(String remarks) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectPort> findByInsuredName2(String insuredName) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectPort> findByProjectRef4(String projectRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPort> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectPort> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectPort> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectPort> findByProjectRef5(String projectRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPort> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectPort> findByRemarks3(String remarks) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectPort> findByProjectRef6(String projectRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPort> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectPort> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ProjectPort> findByInsuredName3(String insuredName) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectPort> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectPort> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectPort> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectPort> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectPort> findByProjectRef7(String projectRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectPort> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT PORT_NO, PROJECT_REF, PRIORITY, BROKER_REF, EFFECTIVE_DATE FROM ELW.PROJECT_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

}
