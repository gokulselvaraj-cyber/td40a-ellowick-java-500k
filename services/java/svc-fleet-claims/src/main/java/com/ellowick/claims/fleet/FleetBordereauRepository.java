/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetBordereauRepository - generated from the policy administration domain model; maintained by hand since 2025-03-03.
 */
package com.ellowick.claims.fleet;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on fleet bordereau for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 1994-01-17
 */
@Repository
public class FleetBordereauRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetBordereau> MAPPER = (rs, row) -> {
        FleetBordereau entity = new FleetBordereau();
        entity.setBordereauNo(rs.getString("BORDEREAU_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        return entity;
    };

    public FleetBordereauRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetBordereau> findByPriority(int priority) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetBordereau> findByVoyageRef(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetBordereau> findByBordereauNo(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<FleetBordereau> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetBordereau> findByContactEmail(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetBordereau> findByInsuredName(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetBordereau> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<FleetBordereau> findByContainerCount(int containerCount) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetBordereau> findByQuantity(int quantity) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetBordereau> findByContainerCount2(int containerCount) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetBordereau> findByContactEmail2(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetBordereau> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetBordereau> findByPerilCode(String perilCode) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetBordereau> findByBordereauNo2(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<FleetBordereau> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<FleetBordereau> findByContainerCount3(int containerCount) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetBordereau> findByContactEmail3(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetBordereau> findByQuantity2(int quantity) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetBordereau> findByPerilCode2(String perilCode) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetBordereau> findByContactEmail4(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetBordereau> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetBordereau> findByContactEmail5(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetBordereau> findByContactEmail6(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetBordereau> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetBordereau> findByPerilCode3(String perilCode) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetBordereau> findByFleetRef(String fleetRef) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetBordereau> findByStatusCode(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetBordereau> findByFleetRef2(String fleetRef) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetBordereau> findByStatusCode2(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetBordereau> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetBordereau> findByContactEmail7(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetBordereau> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetBordereau> findByFleetRef3(String fleetRef) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetBordereau> findByBordereauNo3(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<FleetBordereau> findByBordereauNo4(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<FleetBordereau> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<FleetBordereau> findByPerilCode4(String perilCode) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetBordereau> findByPerilCode5(String perilCode) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetBordereau> findByInsuredName2(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetBordereau> findByBordereauNo5(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<FleetBordereau> findByContactEmail8(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetBordereau> findByPerilCode6(String perilCode) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetBordereau> findByInsuredName3(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetBordereau> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<FleetBordereau> findByBordereauNo6(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<FleetBordereau> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetBordereau> findByBordereauNo7(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<FleetBordereau> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetBordereau> findByInsuredName4(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetBordereau> findByPriority2(int priority) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetBordereau> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetBordereau> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetBordereau> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetBordereau> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetBordereau> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetBordereau> findByPriority3(int priority) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<FleetBordereau> findByFleetRef4(String fleetRef) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetBordereau> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetBordereau> findByStatusCode3(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetBordereau> findByStatusCode4(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetBordereau> findByContactEmail9(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetBordereau> findByStatusCode5(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetBordereau> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetBordereau> findByBordereauNo8(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<FleetBordereau> findByInsuredName5(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetBordereau> findByFleetRef5(String fleetRef) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetBordereau> findByQuantity3(int quantity) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetBordereau> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<FleetBordereau> findByBordereauNo9(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, FLEET_REF, PERIL_CODE, CONTACT_EMAIL, PRIORITY FROM ELW.FLEET_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

}
