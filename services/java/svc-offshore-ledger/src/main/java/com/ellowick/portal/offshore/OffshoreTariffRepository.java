/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreTariffRepository - generated from the policy administration domain model; maintained by hand since 2013-11-26.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates offshore tariff before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 1998-02-12
 */
@Repository
public class OffshoreTariffRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreTariff> MAPPER = (rs, row) -> {
        OffshoreTariff entity = new OffshoreTariff();
        entity.setTariffNo(rs.getString("TARIFF_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public OffshoreTariffRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreTariff> findByLineCount(int lineCount) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreTariff> findByBrokerRef(String brokerRef) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreTariff> findByVesselName(String vesselName) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreTariff> findByLineCount2(int lineCount) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreTariff> findByVesselName2(String vesselName) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreTariff> findByLineCount3(int lineCount) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreTariff> findByTariffNo(String tariffNo) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<OffshoreTariff> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreTariff> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreTariff> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreTariff> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreTariff> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreTariff> findByLineCount4(int lineCount) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreTariff> findByContainerCount(int containerCount) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreTariff> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreTariff> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreTariff> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreTariff> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreTariff> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreTariff> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreTariff> findByContactEmail(String contactEmail) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreTariff> findByTariffNo2(String tariffNo) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<OffshoreTariff> findByTariffNo3(String tariffNo) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<OffshoreTariff> findByTariffNo4(String tariffNo) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<OffshoreTariff> findByTariffNo5(String tariffNo) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<OffshoreTariff> findByVesselName3(String vesselName) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreTariff> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreTariff> findByVesselName4(String vesselName) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreTariff> findByVesselName5(String vesselName) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreTariff> findByContainerCount2(int containerCount) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreTariff> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreTariff> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreTariff> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreTariff> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreTariff> findByUpdatedTs8(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreTariff> findByUpdatedTs9(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreTariff> findByContainerCount3(int containerCount) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreTariff> findByUpdatedTs10(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreTariff> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreTariff> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreTariff> findByTariffNo6(String tariffNo) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<OffshoreTariff> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreTariff> findByContainerCount4(int containerCount) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreTariff> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreTariff> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreTariff> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreTariff> findByContactEmail2(String contactEmail) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreTariff> findByLineCount5(int lineCount) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreTariff> findByTariffNo7(String tariffNo) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<OffshoreTariff> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT TARIFF_NO, OFFSHORE_REF, PORT_OF_LOADING, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.OFFSHORE_TARIFF WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

}
