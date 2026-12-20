/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitInstalmentRepository - generated from the policy administration domain model; maintained by hand since 2008-08-02.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens transit instalment for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2007-10-09
 */
@Repository
public class TransitInstalmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitInstalment> MAPPER = (rs, row) -> {
        TransitInstalment entity = new TransitInstalment();
        entity.setInstalmentNo(rs.getString("INSTALMENT_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public TransitInstalmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitInstalment> findByInstalmentNo(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<TransitInstalment> findByInstalmentNo2(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<TransitInstalment> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitInstalment> findByTransitRef(String transitRef) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitInstalment> findByContainerCount(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitInstalment> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitInstalment> findByPerilCode(String perilCode) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitInstalment> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitInstalment> findByInstalmentNo3(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<TransitInstalment> findByContainerCount2(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitInstalment> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitInstalment> findByPerilCode2(String perilCode) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitInstalment> findByContactEmail(String contactEmail) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitInstalment> findByPerilCode3(String perilCode) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitInstalment> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitInstalment> findByPriority(int priority) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitInstalment> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitInstalment> findByQuantity(int quantity) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitInstalment> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitInstalment> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitInstalment> findByRemarks(String remarks) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<TransitInstalment> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitInstalment> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<TransitInstalment> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitInstalment> findByInstalmentNo4(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<TransitInstalment> findByContactEmail2(String contactEmail) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitInstalment> findByInstalmentNo5(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<TransitInstalment> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitInstalment> findByQuantity2(int quantity) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitInstalment> findByRemarks2(String remarks) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<TransitInstalment> findByPriority2(int priority) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitInstalment> findByPerilCode4(String perilCode) {
        String sql = "SELECT INSTALMENT_NO, TRANSIT_REF, QUANTITY, TAX_AMOUNT, REMARKS FROM ELW.TRANSIT_INSTALMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
