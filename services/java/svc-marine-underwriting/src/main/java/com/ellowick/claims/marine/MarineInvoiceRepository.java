/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineInvoiceRepository - generated from the policy administration domain model; maintained by hand since 2009-07-28.
 */
package com.ellowick.claims.marine;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts marine invoice for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2016-01-02
 */
@Repository
public class MarineInvoiceRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineInvoice> MAPPER = (rs, row) -> {
        MarineInvoice entity = new MarineInvoice();
        entity.setInvoiceNo(rs.getString("INVOICE_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public MarineInvoiceRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineInvoice> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineInvoice> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineInvoice> findByPerilCode(String perilCode) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineInvoice> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInvoice> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineInvoice> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInvoice> findByCreatedBy(String createdBy) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineInvoice> findByInvoiceNo(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<MarineInvoice> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineInvoice> findByMarineRef(String marineRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInvoice> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineInvoice> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineInvoice> findByContactEmail(String contactEmail) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineInvoice> findByMarineRef2(String marineRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInvoice> findByMarineRef3(String marineRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInvoice> findByCreatedBy2(String createdBy) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineInvoice> findByMarineRef4(String marineRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInvoice> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInvoice> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineInvoice> findByContactEmail2(String contactEmail) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineInvoice> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineInvoice> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineInvoice> findByMarineRef5(String marineRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInvoice> findByContactEmail3(String contactEmail) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineInvoice> findByContactEmail4(String contactEmail) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineInvoice> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineInvoice> findByMarineRef6(String marineRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInvoice> findByInvoiceNo2(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<MarineInvoice> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInvoice> findByInvoiceNo3(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<MarineInvoice> findByCreatedBy3(String createdBy) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineInvoice> findByMarineRef7(String marineRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInvoice> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInvoice> findByMarineRef8(String marineRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInvoice> findByContainerCount(int containerCount) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineInvoice> findByMarineRef9(String marineRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInvoice> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineInvoice> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineInvoice> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineInvoice> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInvoice> findByMarineRef10(String marineRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInvoice> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineInvoice> findByPortOfDischarge7(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineInvoice> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineInvoice> findByCreatedBy4(String createdBy) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineInvoice> findByContactEmail5(String contactEmail) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineInvoice> findBySurveyorRef7(String surveyorRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInvoice> findByContainerCount2(int containerCount) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineInvoice> findByContainerCount3(int containerCount) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineInvoice> findByCreatedBy5(String createdBy) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineInvoice> findByPerilCode2(String perilCode) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineInvoice> findByMarineRef11(String marineRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInvoice> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineInvoice> findByPortOfDischarge8(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineInvoice> findByPortOfDischarge9(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineInvoice> findByPortOfDischarge10(String portOfDischarge) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineInvoice> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineInvoice> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineInvoice> findByPerilCode3(String perilCode) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineInvoice> findByMarineRef12(String marineRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInvoice> findByContainerCount4(int containerCount) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineInvoice> findByCreatedBy6(String createdBy) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineInvoice> findBySurveyorRef8(String surveyorRef) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInvoice> findByCreatedBy7(String createdBy) {
        String sql = "SELECT INVOICE_NO, MARINE_REF, CREATED_BY, CONTAINER_COUNT, CONTACT_EMAIL FROM ELW.MARINE_INVOICE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
