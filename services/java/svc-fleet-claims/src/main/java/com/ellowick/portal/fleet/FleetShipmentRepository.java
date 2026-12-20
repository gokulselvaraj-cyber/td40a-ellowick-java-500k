/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetShipmentRepository - generated from the policy administration domain model; maintained by hand since 2004-12-19.
 */
package com.ellowick.portal.fleet;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates fleet shipment when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2020-09-23
 */
@Repository
public class FleetShipmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetShipment> MAPPER = (rs, row) -> {
        FleetShipment entity = new FleetShipment();
        entity.setShipmentNo(rs.getString("SHIPMENT_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public FleetShipmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetShipment> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetShipment> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetShipment> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetShipment> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetShipment> findByContactEmail(String contactEmail) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetShipment> findByFleetRef(String fleetRef) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetShipment> findByShipmentNo(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<FleetShipment> findByStatusCode(String statusCode) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetShipment> findByContactEmail2(String contactEmail) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetShipment> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetShipment> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetShipment> findByShipmentNo2(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<FleetShipment> findByShipmentNo3(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<FleetShipment> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetShipment> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetShipment> findByShipmentNo4(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<FleetShipment> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetShipment> findByLineCount(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetShipment> findByLineCount2(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetShipment> findByLineCount3(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetShipment> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetShipment> findByShipmentNo5(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<FleetShipment> findByStatusCode2(String statusCode) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<FleetShipment> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetShipment> findByFleetRef2(String fleetRef) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetShipment> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetShipment> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetShipment> findByLineCount4(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetShipment> findByFleetRef3(String fleetRef) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetShipment> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetShipment> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetShipment> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetShipment> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetShipment> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetShipment> findByContactEmail3(String contactEmail) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetShipment> findByShipmentNo6(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<FleetShipment> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetShipment> findByContactEmail4(String contactEmail) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetShipment> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<FleetShipment> findByLineCount5(int lineCount) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<FleetShipment> findByShipmentNo7(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<FleetShipment> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetShipment> findByShipmentNo8(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<FleetShipment> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetShipment> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<FleetShipment> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetShipment> findByFleetRef4(String fleetRef) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetShipment> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetShipment> findByPortOfLoading7(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, FLEET_REF, SURVEYOR_REF, LIEN_FLAG, STATUS_CODE FROM ELW.FLEET_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
