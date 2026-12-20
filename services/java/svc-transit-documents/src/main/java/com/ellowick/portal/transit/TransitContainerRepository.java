/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitContainerRepository - generated from the policy administration domain model; maintained by hand since 2005-10-05.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves transit container for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2012-01-14
 */
@Repository
public class TransitContainerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitContainer> MAPPER = (rs, row) -> {
        TransitContainer entity = new TransitContainer();
        entity.setContainerNo(rs.getString("CONTAINER_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public TransitContainerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitContainer> findByCargoClass(String cargoClass) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitContainer> findByVesselName(String vesselName) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitContainer> findByVesselName2(String vesselName) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitContainer> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitContainer> findByContactEmail(String contactEmail) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitContainer> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitContainer> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitContainer> findByVesselName3(String vesselName) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitContainer> findByStatusCode(String statusCode) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitContainer> findByContainerNo(String containerNo) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<TransitContainer> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitContainer> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitContainer> findByVesselName4(String vesselName) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitContainer> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitContainer> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitContainer> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitContainer> findByCountryCode(String countryCode) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitContainer> findByCountryCode2(String countryCode) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitContainer> findByCountryCode3(String countryCode) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitContainer> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitContainer> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<TransitContainer> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitContainer> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitContainer> findByTransitRef(String transitRef) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitContainer> findByVesselName5(String vesselName) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<TransitContainer> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitContainer> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitContainer> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitContainer> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitContainer> findByCountryCode4(String countryCode) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitContainer> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT CONTAINER_NO, TRANSIT_REF, NET_AMOUNT, CONTACT_EMAIL, LIEN_FLAG FROM ELW.TRANSIT_CONTAINER WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

}
