/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerSlipRepository - generated from the policy administration domain model; maintained by hand since 1998-05-01.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads broker slip when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2013-05-19
 */
@Repository
public class BrokerSlipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerSlip> MAPPER = (rs, row) -> {
        BrokerSlip entity = new BrokerSlip();
        entity.setSlipNo(rs.getString("SLIP_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public BrokerSlipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerSlip> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerSlip> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerSlip> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerSlip> findBySlipNo(String slipNo) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<BrokerSlip> findByStatusCode(String statusCode) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerSlip> findByBrokerRef(String brokerRef) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerSlip> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerSlip> findByPerilCode(String perilCode) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerSlip> findByPerilCode2(String perilCode) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerSlip> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerSlip> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerSlip> findByPerilCode3(String perilCode) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerSlip> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerSlip> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerSlip> findByVesselName(String vesselName) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerSlip> findByVesselName2(String vesselName) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<BrokerSlip> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerSlip> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerSlip> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<BrokerSlip> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerSlip> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerSlip> findByPerilCode4(String perilCode) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerSlip> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerSlip> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerSlip> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<BrokerSlip> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerSlip> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerSlip> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT SLIP_NO, BROKER_REF, PORT_OF_LOADING, DEDUCTIBLE_AMOUNT, RESERVE_AMOUNT FROM ELW.BROKER_SLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

}
