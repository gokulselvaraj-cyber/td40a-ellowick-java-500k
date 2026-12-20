/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectDocumentRepository - generated from the policy administration domain model; maintained by hand since 2018-04-27.
 */
package com.ellowick.claims.project;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates project document for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 1994-03-17
 */
@Repository
public class ProjectDocumentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectDocument> MAPPER = (rs, row) -> {
        ProjectDocument entity = new ProjectDocument();
        entity.setDocumentNo(rs.getString("DOCUMENT_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public ProjectDocumentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectDocument> findByDocumentNo(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<ProjectDocument> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectDocument> findByDocumentNo2(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<ProjectDocument> findByCreatedBy(String createdBy) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectDocument> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectDocument> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ProjectDocument> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ProjectDocument> findByDocumentNo3(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<ProjectDocument> findByRemarks(String remarks) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectDocument> findByBrokerRef(String brokerRef) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectDocument> findByProjectRef(String projectRef) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectDocument> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectDocument> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectDocument> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectDocument> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectDocument> findByQuantity(int quantity) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectDocument> findByRemarks2(String remarks) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectDocument> findByRemarks3(String remarks) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectDocument> findByInsuredName(String insuredName) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectDocument> findByDocumentNo4(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<ProjectDocument> findByInsuredName2(String insuredName) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectDocument> findByProjectRef2(String projectRef) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectDocument> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT DOCUMENT_NO, PROJECT_REF, UPDATED_TS, SUM_INSURED, CREATED_BY FROM ELW.PROJECT_DOCUMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
