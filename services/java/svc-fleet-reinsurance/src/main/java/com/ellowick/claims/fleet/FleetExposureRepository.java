/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetExposureRepository - generated from the policy administration domain model; maintained by hand since 2003-03-05.
 */
package com.ellowick.claims.fleet;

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
 * Component that reconciles fleet exposure before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2007-03-24
 */
@Repository
public class FleetExposureRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetExposure> MAPPER = (rs, row) -> {
        FleetExposure entity = new FleetExposure();
        entity.setExposureNo(rs.getString("EXPOSURE_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public FleetExposureRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetExposure> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetExposure> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetExposure> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExposure> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetExposure> findByVesselName(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetExposure> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetExposure> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExposure> findByInsuredName(String insuredName) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetExposure> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetExposure> findByContactEmail(String contactEmail) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExposure> findByContactEmail2(String contactEmail) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExposure> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExposure> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetExposure> findByVesselName2(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetExposure> findByFleetRef(String fleetRef) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetExposure> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetExposure> findByContactEmail3(String contactEmail) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExposure> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetExposure> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<FleetExposure> findByFleetRef2(String fleetRef) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetExposure> findByVesselName3(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetExposure> findByVesselName4(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetExposure> findByVesselName5(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetExposure> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExposure> findByVesselName6(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetExposure> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetExposure> findByInsuredName2(String insuredName) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetExposure> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetExposure> findByTreatyRef(String treatyRef) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetExposure> findByExposureNo(String exposureNo) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE EXPOSURE_NO = ?";
        return jdbc.query(sql, MAPPER, exposureNo);
    }

    public List<FleetExposure> findByVesselName7(String vesselName) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetExposure> findByContactEmail4(String contactEmail) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExposure> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetExposure> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetExposure> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetExposure> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetExposure> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetExposure> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetExposure> findByFleetRef3(String fleetRef) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetExposure> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetExposure> findByContactEmail5(String contactEmail) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<FleetExposure> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<FleetExposure> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetExposure> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT EXPOSURE_NO, FLEET_REF, EFFECTIVE_DATE, SETTLEMENT_DATE, INSURED_NAME FROM ELW.FLEET_EXPOSURE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

}
