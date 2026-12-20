/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerDocumentRepository - generated from the policy administration domain model; maintained by hand since 2005-04-21.
 */
package com.ellowick.claims.broker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts broker document so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2025-04-22
 */
@Repository
public class BrokerDocumentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerDocument> MAPPER = (rs, row) -> {
        BrokerDocument entity = new BrokerDocument();
        entity.setDocumentNo(rs.getString("DOCUMENT_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public BrokerDocumentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerDocument> findByPriority(int priority) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerDocument> findByQuantity(int quantity) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerDocument> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerDocument> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerDocument> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerDocument> findByBrokerRef(String brokerRef) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerDocument> findByPriority2(int priority) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerDocument> findByCreatedBy(String createdBy) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerDocument> findByDocumentNo(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<BrokerDocument> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerDocument> findByDocumentNo2(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<BrokerDocument> findByQuantity2(int quantity) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerDocument> findByPriority3(int priority) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerDocument> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerDocument> findByPriority4(int priority) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerDocument> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerDocument> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerDocument> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerDocument> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerDocument> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerDocument> findByQuantity3(int quantity) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerDocument> findByTreatyRef(String treatyRef) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerDocument> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerDocument> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerDocument> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerDocument> findByDocumentNo3(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<BrokerDocument> findByPerilCode(String perilCode) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerDocument> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerDocument> findByPriority5(int priority) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerDocument> findByPriority6(int priority) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerDocument> findByCreatedBy2(String createdBy) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerDocument> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerDocument> findByPerilCode2(String perilCode) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerDocument> findByCreatedBy3(String createdBy) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerDocument> findByCreatedBy4(String createdBy) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerDocument> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerDocument> findByDocumentNo4(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<BrokerDocument> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerDocument> findByQuantity4(int quantity) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<BrokerDocument> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerDocument> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerDocument> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerDocument> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerDocument> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerDocument> findByCreatedBy5(String createdBy) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerDocument> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerDocument> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerDocument> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerDocument> findByGrossAmount9(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerDocument> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerDocument> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerDocument> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT DOCUMENT_NO, BROKER_REF, PORT_OF_DISCHARGE, TREATY_REF, PERIL_CODE FROM ELW.BROKER_DOCUMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

}
