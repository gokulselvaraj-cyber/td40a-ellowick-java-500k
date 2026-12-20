/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoClaimRepository - generated from the policy administration domain model; maintained by hand since 2022-05-27.
 */
package com.ellowick.portal.cargo;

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
 * Component that re-rates cargo claim after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2003-05-24
 */
@Repository
public class CargoClaimRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoClaim> MAPPER = (rs, row) -> {
        CargoClaim entity = new CargoClaim();
        entity.setClaimNo(rs.getString("CLAIM_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public CargoClaimRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoClaim> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CLAIM_NO, CARGO_REF, QUANTITY, CONTAINER_COUNT, BROKER_REF FROM ELW.CARGO_CLAIM WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoClaim> findByClaimNo(String claimNo) {
        String sql = "SELECT CLAIM_NO, CARGO_REF, QUANTITY, CONTAINER_COUNT, BROKER_REF FROM ELW.CARGO_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<CargoClaim> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CLAIM_NO, CARGO_REF, QUANTITY, CONTAINER_COUNT, BROKER_REF FROM ELW.CARGO_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoClaim> findByCargoRef(String cargoRef) {
        String sql = "SELECT CLAIM_NO, CARGO_REF, QUANTITY, CONTAINER_COUNT, BROKER_REF FROM ELW.CARGO_CLAIM WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoClaim> findByPerilCode(String perilCode) {
        String sql = "SELECT CLAIM_NO, CARGO_REF, QUANTITY, CONTAINER_COUNT, BROKER_REF FROM ELW.CARGO_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoClaim> findByCargoRef2(String cargoRef) {
        String sql = "SELECT CLAIM_NO, CARGO_REF, QUANTITY, CONTAINER_COUNT, BROKER_REF FROM ELW.CARGO_CLAIM WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoClaim> findByPriority(int priority) {
        String sql = "SELECT CLAIM_NO, CARGO_REF, QUANTITY, CONTAINER_COUNT, BROKER_REF FROM ELW.CARGO_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoClaim> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAIM_NO, CARGO_REF, QUANTITY, CONTAINER_COUNT, BROKER_REF FROM ELW.CARGO_CLAIM WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoClaim> findByPriority2(int priority) {
        String sql = "SELECT CLAIM_NO, CARGO_REF, QUANTITY, CONTAINER_COUNT, BROKER_REF FROM ELW.CARGO_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoClaim> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CLAIM_NO, CARGO_REF, QUANTITY, CONTAINER_COUNT, BROKER_REF FROM ELW.CARGO_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoClaim> findByCargoRef3(String cargoRef) {
        String sql = "SELECT CLAIM_NO, CARGO_REF, QUANTITY, CONTAINER_COUNT, BROKER_REF FROM ELW.CARGO_CLAIM WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoClaim> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT CLAIM_NO, CARGO_REF, QUANTITY, CONTAINER_COUNT, BROKER_REF FROM ELW.CARGO_CLAIM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

}
