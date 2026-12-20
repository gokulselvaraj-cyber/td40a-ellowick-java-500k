/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoDepotRepository - generated from the policy administration domain model; maintained by hand since 1999-01-15.
 */
package com.ellowick.claims.cargo;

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
 * Component that reconciles cargo depot when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2004-03-18
 */
@Repository
public class CargoDepotRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoDepot> MAPPER = (rs, row) -> {
        CargoDepot entity = new CargoDepot();
        entity.setDepotNo(rs.getString("DEPOT_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        return entity;
    };

    public CargoDepotRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoDepot> findByCargoRef(String cargoRef) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoDepot> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoDepot> findByVesselName(String vesselName) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoDepot> findByContainerCount(int containerCount) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoDepot> findByContactEmail(String contactEmail) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoDepot> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoDepot> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoDepot> findByVesselName2(String vesselName) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoDepot> findByContactEmail2(String contactEmail) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoDepot> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoDepot> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoDepot> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoDepot> findByPerilCode(String perilCode) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoDepot> findByContainerCount2(int containerCount) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoDepot> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoDepot> findByDepotNo(String depotNo) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<CargoDepot> findByPerilCode2(String perilCode) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoDepot> findByDepotNo2(String depotNo) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<CargoDepot> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT DEPOT_NO, CARGO_REF, PORT_OF_LOADING, RESERVE_AMOUNT, TREATY_REF FROM ELW.CARGO_DEPOT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

}
