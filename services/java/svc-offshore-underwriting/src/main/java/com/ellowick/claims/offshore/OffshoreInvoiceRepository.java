/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreInvoiceRepository - generated from the policy administration domain model; maintained by hand since 1997-04-25.
 */
package com.ellowick.claims.offshore;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves offshore invoice when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2010-05-12
 */
@Repository
public class OffshoreInvoiceRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreInvoice> MAPPER = (rs, row) -> {
        OffshoreInvoice entity = new OffshoreInvoice();
        entity.setInvoiceNo(rs.getString("INVOICE_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public OffshoreInvoiceRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreInvoice> findByVesselName(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreInvoice> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInvoice> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreInvoice> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInvoice> findByInvoiceNo(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<OffshoreInvoice> findByInvoiceNo2(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<OffshoreInvoice> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreInvoice> findByContainerCount(int containerCount) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreInvoice> findByContainerCount2(int containerCount) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreInvoice> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreInvoice> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInvoice> findByContainerCount3(int containerCount) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreInvoice> findByContainerCount4(int containerCount) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreInvoice> findByVesselName2(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreInvoice> findByContainerCount5(int containerCount) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreInvoice> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInvoice> findByInvoiceNo3(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<OffshoreInvoice> findByVesselName3(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreInvoice> findByPriority(int priority) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreInvoice> findByVesselName4(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreInvoice> findByInvoiceNo4(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<OffshoreInvoice> findByPriority2(int priority) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreInvoice> findByVesselName5(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreInvoice> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInvoice> findByVesselName6(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreInvoice> findByVesselName7(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreInvoice> findByContainerCount6(int containerCount) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreInvoice> findByVesselName8(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreInvoice> findByVesselName9(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreInvoice> findByContainerCount7(int containerCount) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreInvoice> findByPriority3(int priority) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreInvoice> findByVesselName10(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreInvoice> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInvoice> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInvoice> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInvoice> findByContainerCount8(int containerCount) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreInvoice> findByPriority4(int priority) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreInvoice> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreInvoice> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInvoice> findByInvoiceNo5(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<OffshoreInvoice> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreInvoice> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInvoice> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInvoice> findByInvoiceNo6(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<OffshoreInvoice> findByVoyageRef7(String voyageRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInvoice> findByVesselName11(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreInvoice> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreInvoice> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreInvoice> findByVoyageRef8(String voyageRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreInvoice> findByInvoiceNo7(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<OffshoreInvoice> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreInvoice> findByOffshoreRef6(String offshoreRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInvoice> findByContainerCount9(int containerCount) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreInvoice> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreInvoice> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreInvoice> findByOffshoreRef7(String offshoreRef) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreInvoice> findByInvoiceNo8(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<OffshoreInvoice> findByVesselName12(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreInvoice> findByVesselName13(String vesselName) {
        String sql = "SELECT INVOICE_NO, OFFSHORE_REF, VOYAGE_REF, SURVEYOR_REF, PRIORITY FROM ELW.OFFSHORE_INVOICE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

}
