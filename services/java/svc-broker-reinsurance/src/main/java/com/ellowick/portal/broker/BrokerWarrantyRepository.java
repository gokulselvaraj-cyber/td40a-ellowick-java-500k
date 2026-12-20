/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerWarrantyRepository - generated from the policy administration domain model; maintained by hand since 2003-01-01.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts broker warranty so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 1996-11-07
 */
@Repository
public class BrokerWarrantyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerWarranty> MAPPER = (rs, row) -> {
        BrokerWarranty entity = new BrokerWarranty();
        entity.setWarrantyNo(rs.getString("WARRANTY_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public BrokerWarrantyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerWarranty> findByInsuredName(String insuredName) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerWarranty> findByVoyageRef(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerWarranty> findByInsuredName2(String insuredName) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerWarranty> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerWarranty> findByContactEmail(String contactEmail) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerWarranty> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerWarranty> findByWarrantyNo(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<BrokerWarranty> findByBrokerRef(String brokerRef) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerWarranty> findByContactEmail2(String contactEmail) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerWarranty> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerWarranty> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerWarranty> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerWarranty> findByContactEmail3(String contactEmail) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerWarranty> findByWarrantyNo2(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<BrokerWarranty> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerWarranty> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerWarranty> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerWarranty> findByInsuredName3(String insuredName) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerWarranty> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerWarranty> findByVesselName(String vesselName) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerWarranty> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerWarranty> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerWarranty> findByInsuredName4(String insuredName) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerWarranty> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerWarranty> findByContactEmail4(String contactEmail) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerWarranty> findByWarrantyNo3(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<BrokerWarranty> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerWarranty> findByVesselName2(String vesselName) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerWarranty> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerWarranty> findByWarrantyNo4(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<BrokerWarranty> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerWarranty> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, BROKER_REF, INSURED_NAME, CONTAINER_COUNT, VESSEL_NAME FROM ELW.BROKER_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

}
