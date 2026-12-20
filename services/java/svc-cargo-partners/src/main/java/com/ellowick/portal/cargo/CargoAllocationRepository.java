/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoAllocationRepository - generated from the policy administration domain model; maintained by hand since 2013-03-15.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates cargo allocation when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2007-09-06
 */
@Repository
public class CargoAllocationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoAllocation> MAPPER = (rs, row) -> {
        CargoAllocation entity = new CargoAllocation();
        entity.setAllocationNo(rs.getString("ALLOCATION_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public CargoAllocationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoAllocation> findByContactEmail(String contactEmail) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoAllocation> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoAllocation> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoAllocation> findByVesselName(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoAllocation> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoAllocation> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoAllocation> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoAllocation> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoAllocation> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoAllocation> findByCargoRef(String cargoRef) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoAllocation> findByVesselName2(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoAllocation> findByRemarks(String remarks) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoAllocation> findByRemarks2(String remarks) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoAllocation> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoAllocation> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoAllocation> findByAllocationNo(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<CargoAllocation> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoAllocation> findByVesselName3(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoAllocation> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoAllocation> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoAllocation> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoAllocation> findByVesselName4(String vesselName) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoAllocation> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoAllocation> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoAllocation> findByContactEmail2(String contactEmail) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoAllocation> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoAllocation> findByContactEmail3(String contactEmail) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoAllocation> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoAllocation> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoAllocation> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoAllocation> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoAllocation> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<CargoAllocation> findByAllocationNo2(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, CARGO_REF, VESSEL_NAME, TAX_AMOUNT, LIEN_FLAG FROM ELW.CARGO_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

}
