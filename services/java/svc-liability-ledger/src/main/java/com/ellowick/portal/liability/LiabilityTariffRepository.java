/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityTariffRepository - generated from the policy administration domain model; maintained by hand since 2004-06-22.
 */
package com.ellowick.portal.liability;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads liability tariff for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2018-01-13
 */
@Repository
public class LiabilityTariffRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityTariff> MAPPER = (rs, row) -> {
        LiabilityTariff entity = new LiabilityTariff();
        entity.setTariffNo(rs.getString("TARIFF_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public LiabilityTariffRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityTariff> findByBrokerRef(String brokerRef) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityTariff> findByTariffNo(String tariffNo) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<LiabilityTariff> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityTariff> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityTariff> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityTariff> findByVesselName(String vesselName) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityTariff> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityTariff> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityTariff> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityTariff> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityTariff> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityTariff> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityTariff> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityTariff> findByContainerCount(int containerCount) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityTariff> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityTariff> findByTariffNo2(String tariffNo) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<LiabilityTariff> findByContainerCount2(int containerCount) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityTariff> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityTariff> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityTariff> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityTariff> findByContainerCount3(int containerCount) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityTariff> findByVesselName2(String vesselName) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityTariff> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityTariff> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityTariff> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityTariff> findByTariffNo3(String tariffNo) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<LiabilityTariff> findByContainerCount4(int containerCount) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityTariff> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityTariff> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityTariff> findByTariffNo4(String tariffNo) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<LiabilityTariff> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityTariff> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityTariff> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityTariff> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityTariff> findByContainerCount5(int containerCount) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityTariff> findByPortOfLoading7(String portOfLoading) {
        String sql = "SELECT TARIFF_NO, LIABILITY_REF, LIEN_FLAG, PORT_OF_DISCHARGE, CONTAINER_COUNT FROM ELW.LIABILITY_TARIFF WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
