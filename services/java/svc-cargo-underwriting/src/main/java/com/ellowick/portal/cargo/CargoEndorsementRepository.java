/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoEndorsementRepository - generated from the policy administration domain model; maintained by hand since 2023-09-23.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives cargo endorsement ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2024-08-20
 */
@Repository
public class CargoEndorsementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoEndorsement> MAPPER = (rs, row) -> {
        CargoEndorsement entity = new CargoEndorsement();
        entity.setEndorsementNo(rs.getString("ENDORSEMENT_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public CargoEndorsementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoEndorsement> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoEndorsement> findByTreatyRef(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoEndorsement> findByContainerCount(int containerCount) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoEndorsement> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoEndorsement> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoEndorsement> findByVoyageRef(String voyageRef) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoEndorsement> findByInsuredName(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoEndorsement> findByEndorsementNo(String endorsementNo) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE ENDORSEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, endorsementNo);
    }

    public List<CargoEndorsement> findByVesselName(String vesselName) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoEndorsement> findByCargoRef(String cargoRef) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoEndorsement> findByEndorsementNo2(String endorsementNo) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE ENDORSEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, endorsementNo);
    }

    public List<CargoEndorsement> findByContainerCount2(int containerCount) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoEndorsement> findByPriority(int priority) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoEndorsement> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<CargoEndorsement> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoEndorsement> findByContainerCount3(int containerCount) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<CargoEndorsement> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoEndorsement> findByCargoRef2(String cargoRef) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoEndorsement> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoEndorsement> findByInsuredName2(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoEndorsement> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoEndorsement> findByVesselName2(String vesselName) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoEndorsement> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoEndorsement> findByPriority2(int priority) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoEndorsement> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoEndorsement> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoEndorsement> findByContainerCount4(int containerCount) {
        String sql = "SELECT ENDORSEMENT_NO, CARGO_REF, INSURED_NAME, NET_AMOUNT, PRIORITY FROM ELW.CARGO_ENDORSEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

}
