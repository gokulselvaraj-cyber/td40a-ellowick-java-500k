/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityShipmentRepository - generated from the policy administration domain model; maintained by hand since 2009-05-23.
 */
package com.ellowick.portal.liability;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives liability shipment for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 1995-03-07
 */
@Repository
public class LiabilityShipmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityShipment> MAPPER = (rs, row) -> {
        LiabilityShipment entity = new LiabilityShipment();
        entity.setShipmentNo(rs.getString("SHIPMENT_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public LiabilityShipmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityShipment> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityShipment> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityShipment> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityShipment> findByVesselName(String vesselName) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityShipment> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityShipment> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityShipment> findByQuantity(int quantity) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityShipment> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityShipment> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityShipment> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityShipment> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityShipment> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityShipment> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityShipment> findByVesselName2(String vesselName) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityShipment> findByVesselName3(String vesselName) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityShipment> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityShipment> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityShipment> findByQuantity2(int quantity) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityShipment> findByVesselName4(String vesselName) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityShipment> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityShipment> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityShipment> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityShipment> findByCargoClass(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityShipment> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityShipment> findByVesselName5(String vesselName) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityShipment> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityShipment> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityShipment> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityShipment> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityShipment> findByShipmentNo(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<LiabilityShipment> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityShipment> findByCargoClass2(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityShipment> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityShipment> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityShipment> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityShipment> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityShipment> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityShipment> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityShipment> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityShipment> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityShipment> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityShipment> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityShipment> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityShipment> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityShipment> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityShipment> findByShipmentNo2(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<LiabilityShipment> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityShipment> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityShipment> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityShipment> findByShipmentNo3(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<LiabilityShipment> findByShipmentNo4(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<LiabilityShipment> findByShipmentNo5(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<LiabilityShipment> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityShipment> findByShipmentNo6(String shipmentNo) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SHIPMENT_NO = ?";
        return jdbc.query(sql, MAPPER, shipmentNo);
    }

    public List<LiabilityShipment> findByRatePct8(BigDecimal ratePct) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityShipment> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityShipment> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityShipment> findByQuantity3(int quantity) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityShipment> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityShipment> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityShipment> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityShipment> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityShipment> findByRatePct9(BigDecimal ratePct) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityShipment> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityShipment> findByCargoClass3(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityShipment> findByVesselName6(String vesselName) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityShipment> findByRatePct10(BigDecimal ratePct) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityShipment> findByCargoClass4(String cargoClass) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityShipment> findByVesselName7(String vesselName) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityShipment> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityShipment> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT SHIPMENT_NO, LIABILITY_REF, QUANTITY, EXPIRY_DATE, VOYAGE_REF FROM ELW.LIABILITY_SHIPMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
