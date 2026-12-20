/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerCancellationRepository - generated from the policy administration domain model; maintained by hand since 1995-07-23.
 */
package com.ellowick.claims.broker;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves broker cancellation before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 1998-08-12
 */
@Repository
public class BrokerCancellationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerCancellation> MAPPER = (rs, row) -> {
        BrokerCancellation entity = new BrokerCancellation();
        entity.setCancellationNo(rs.getString("CANCELLATION_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setRemarks(rs.getString("REMARKS"));
        return entity;
    };

    public BrokerCancellationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerCancellation> findByRemarks(String remarks) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCancellation> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerCancellation> findByRemarks2(String remarks) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCancellation> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCancellation> findByCreatedBy(String createdBy) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerCancellation> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCancellation> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerCancellation> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerCancellation> findByContainerCount(int containerCount) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerCancellation> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerCancellation> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerCancellation> findByContainerCount2(int containerCount) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerCancellation> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerCancellation> findByCancellationNo(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<BrokerCancellation> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCancellation> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCancellation> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerCancellation> findByRemarks3(String remarks) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCancellation> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerCancellation> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCancellation> findByRemarks4(String remarks) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCancellation> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerCancellation> findByCancellationNo2(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<BrokerCancellation> findByRemarks5(String remarks) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCancellation> findByCancellationNo3(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<BrokerCancellation> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerCancellation> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerCancellation> findByRemarks6(String remarks) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCancellation> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCancellation> findByLineCount(int lineCount) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerCancellation> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerCancellation> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerCancellation> findByCreatedBy3(String createdBy) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerCancellation> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerCancellation> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerCancellation> findByCancellationNo4(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<BrokerCancellation> findByRemarks7(String remarks) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCancellation> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerCancellation> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerCancellation> findByCancellationNo5(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<BrokerCancellation> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerCancellation> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCancellation> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerCancellation> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerCancellation> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT CANCELLATION_NO, BROKER_REF, CURRENCY_CODE, CREATED_BY, LIEN_FLAG FROM ELW.BROKER_CANCELLATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
