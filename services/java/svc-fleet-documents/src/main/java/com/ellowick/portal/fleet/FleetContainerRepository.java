/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetContainerRepository - generated from the policy administration domain model; maintained by hand since 1999-12-12.
 */
package com.ellowick.portal.fleet;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives fleet container before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2018-12-04
 */
@Repository
public class FleetContainerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetContainer> MAPPER = (rs, row) -> {
        FleetContainer entity = new FleetContainer();
        entity.setContainerNo(rs.getString("CONTAINER_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        return entity;
    };

    public FleetContainerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetContainer> findByFleetRef(String fleetRef) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetContainer> findByPerilCode(String perilCode) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetContainer> findByCargoClass(String cargoClass) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetContainer> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetContainer> findByContainerNo(String containerNo) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<FleetContainer> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetContainer> findByContainerCount(int containerCount) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetContainer> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetContainer> findByContainerNo2(String containerNo) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<FleetContainer> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetContainer> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetContainer> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetContainer> findByContainerNo3(String containerNo) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<FleetContainer> findByCountryCode(String countryCode) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetContainer> findByContainerNo4(String containerNo) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<FleetContainer> findByCountryCode2(String countryCode) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetContainer> findByContainerCount2(int containerCount) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetContainer> findByFleetRef2(String fleetRef) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetContainer> findByContainerNo5(String containerNo) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<FleetContainer> findByCargoClass3(String cargoClass) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetContainer> findByContainerNo6(String containerNo) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<FleetContainer> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetContainer> findByPerilCode2(String perilCode) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetContainer> findByContainerNo7(String containerNo) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<FleetContainer> findByContainerCount3(int containerCount) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetContainer> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetContainer> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetContainer> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetContainer> findByContainerCount4(int containerCount) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetContainer> findByFleetRef3(String fleetRef) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetContainer> findByPerilCode3(String perilCode) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetContainer> findByCountryCode3(String countryCode) {
        String sql = "SELECT CONTAINER_NO, FLEET_REF, CONTAINER_COUNT, VESSEL_NAME, CURRENCY_CODE FROM ELW.FLEET_CONTAINER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
