/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandCarrierRepository - generated from the policy administration domain model; maintained by hand since 2006-10-21.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates inland carrier for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 1994-11-25
 */
@Repository
public class InlandCarrierRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandCarrier> MAPPER = (rs, row) -> {
        InlandCarrier entity = new InlandCarrier();
        entity.setCarrierNo(rs.getString("CARRIER_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        return entity;
    };

    public InlandCarrierRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandCarrier> findByContactEmail(String contactEmail) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCarrier> findByPriority(int priority) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandCarrier> findByPriority2(int priority) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandCarrier> findByStatusCode(String statusCode) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandCarrier> findByContainerCount(int containerCount) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandCarrier> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandCarrier> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandCarrier> findByInlandRef(String inlandRef) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCarrier> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandCarrier> findByPriority3(int priority) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandCarrier> findByCarrierNo(String carrierNo) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<InlandCarrier> findByCarrierNo2(String carrierNo) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<InlandCarrier> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCarrier> findByInlandRef2(String inlandRef) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCarrier> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCarrier> findByInlandRef3(String inlandRef) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCarrier> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandCarrier> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandCarrier> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandCarrier> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCarrier> findByCarrierNo3(String carrierNo) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<InlandCarrier> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandCarrier> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandCarrier> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandCarrier> findByStatusCode2(String statusCode) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandCarrier> findByInlandRef4(String inlandRef) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCarrier> findByInlandRef5(String inlandRef) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCarrier> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandCarrier> findByCarrierNo4(String carrierNo) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<InlandCarrier> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandCarrier> findByContainerCount2(int containerCount) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandCarrier> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandCarrier> findByContainerCount3(int containerCount) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandCarrier> findByPriority4(int priority) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandCarrier> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCarrier> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandCarrier> findByPriority5(int priority) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandCarrier> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCarrier> findByContactEmail5(String contactEmail) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCarrier> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandCarrier> findByInlandRef6(String inlandRef) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCarrier> findByStatusCode3(String statusCode) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandCarrier> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandCarrier> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCarrier> findByContactEmail6(String contactEmail) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandCarrier> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandCarrier> findByCarrierNo5(String carrierNo) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<InlandCarrier> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandCarrier> findByCarrierNo6(String carrierNo) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<InlandCarrier> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCarrier> findByContainerCount4(int containerCount) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandCarrier> findByContactEmail7(String contactEmail) {
        String sql = "SELECT CARRIER_NO, INLAND_REF, GROSS_WEIGHT_KG, PRIORITY, VOYAGE_REF FROM ELW.INLAND_CARRIER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
