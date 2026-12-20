/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineContainerRepository - generated from the policy administration domain model; maintained by hand since 2008-06-09.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts marine container after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 1996-06-11
 */
@Repository
public class MarineContainerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineContainer> MAPPER = (rs, row) -> {
        MarineContainer entity = new MarineContainer();
        entity.setContainerNo(rs.getString("CONTAINER_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public MarineContainerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineContainer> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineContainer> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineContainer> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineContainer> findByContainerNo(String containerNo) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<MarineContainer> findByQuantity(int quantity) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineContainer> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineContainer> findByMarineRef(String marineRef) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineContainer> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineContainer> findByContactEmail(String contactEmail) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineContainer> findByMarineRef2(String marineRef) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineContainer> findByPerilCode(String perilCode) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineContainer> findByPerilCode2(String perilCode) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineContainer> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineContainer> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineContainer> findByMarineRef3(String marineRef) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineContainer> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineContainer> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineContainer> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineContainer> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineContainer> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineContainer> findByQuantity2(int quantity) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineContainer> findByPerilCode3(String perilCode) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineContainer> findByContainerNo2(String containerNo) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<MarineContainer> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineContainer> findByPerilCode4(String perilCode) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineContainer> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineContainer> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineContainer> findByPerilCode5(String perilCode) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineContainer> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineContainer> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineContainer> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineContainer> findByQuantity3(int quantity) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineContainer> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineContainer> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineContainer> findByMarineRef4(String marineRef) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineContainer> findByApprovedFlag8(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineContainer> findByContainerNo3(String containerNo) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<MarineContainer> findByQuantity4(int quantity) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineContainer> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineContainer> findByContainerNo4(String containerNo) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<MarineContainer> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineContainer> findByApprovedFlag9(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineContainer> findByContainerNo5(String containerNo) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<MarineContainer> findByApprovedFlag10(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineContainer> findByPerilCode6(String perilCode) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineContainer> findByMarineRef5(String marineRef) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineContainer> findByPerilCode7(String perilCode) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineContainer> findByApprovedFlag11(boolean approvedFlag) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineContainer> findByContainerNo6(String containerNo) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<MarineContainer> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineContainer> findByContainerNo7(String containerNo) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<MarineContainer> findByContactEmail5(String contactEmail) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineContainer> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineContainer> findByPerilCode8(String perilCode) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<MarineContainer> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineContainer> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineContainer> findByQuantity5(int quantity) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineContainer> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineContainer> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineContainer> findByGrossAmount9(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineContainer> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CONTAINER_NO, MARINE_REF, VOYAGE_REF, APPROVED_FLAG, PERIL_CODE FROM ELW.MARINE_CONTAINER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

}
