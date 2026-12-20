/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetInsuredRepository - generated from the policy administration domain model; maintained by hand since 1995-03-12.
 */
package com.ellowick.claims.fleet;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on fleet insured when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2005-08-13
 */
@Repository
public class FleetInsuredRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetInsured> MAPPER = (rs, row) -> {
        FleetInsured entity = new FleetInsured();
        entity.setInsuredNo(rs.getString("INSURED_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public FleetInsuredRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetInsured> findByTreatyRef(String treatyRef) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetInsured> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetInsured> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetInsured> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetInsured> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetInsured> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetInsured> findByCreatedBy(String createdBy) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetInsured> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetInsured> findByCargoClass(String cargoClass) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetInsured> findByCreatedBy2(String createdBy) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetInsured> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetInsured> findByInsuredNo(String insuredNo) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<FleetInsured> findByCreatedBy3(String createdBy) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetInsured> findByFleetRef(String fleetRef) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetInsured> findByCargoClass2(String cargoClass) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetInsured> findByFleetRef2(String fleetRef) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetInsured> findByCargoClass3(String cargoClass) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetInsured> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetInsured> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetInsured> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetInsured> findByContainerCount(int containerCount) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetInsured> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetInsured> findByFleetRef3(String fleetRef) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetInsured> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetInsured> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetInsured> findByContainerCount2(int containerCount) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetInsured> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetInsured> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetInsured> findByCargoClass4(String cargoClass) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetInsured> findByContainerCount3(int containerCount) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetInsured> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetInsured> findByInsuredNo2(String insuredNo) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<FleetInsured> findByFleetRef4(String fleetRef) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetInsured> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetInsured> findByInsuredNo3(String insuredNo) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<FleetInsured> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetInsured> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetInsured> findByCancelledFlag8(boolean cancelledFlag) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<FleetInsured> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetInsured> findByCargoClass5(String cargoClass) {
        String sql = "SELECT INSURED_NO, FLEET_REF, CREATED_BY, CONTAINER_COUNT, CARGO_CLASS FROM ELW.FLEET_INSURED WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

}
