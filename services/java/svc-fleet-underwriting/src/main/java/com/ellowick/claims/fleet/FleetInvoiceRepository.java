/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetInvoiceRepository - generated from the policy administration domain model; maintained by hand since 2011-02-17.
 */
package com.ellowick.claims.fleet;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts fleet invoice once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2000-08-07
 */
@Repository
public class FleetInvoiceRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetInvoice> MAPPER = (rs, row) -> {
        FleetInvoice entity = new FleetInvoice();
        entity.setInvoiceNo(rs.getString("INVOICE_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public FleetInvoiceRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetInvoice> findByFleetRef(String fleetRef) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetInvoice> findByFleetRef2(String fleetRef) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetInvoice> findByCountryCode(String countryCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetInvoice> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInvoice> findByInvoiceNo(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<FleetInvoice> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInvoice> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInvoice> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetInvoice> findByCargoClass(String cargoClass) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetInvoice> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetInvoice> findByPerilCode(String perilCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetInvoice> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetInvoice> findByCountryCode2(String countryCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetInvoice> findByCargoClass2(String cargoClass) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetInvoice> findByFleetRef3(String fleetRef) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetInvoice> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInvoice> findByCountryCode3(String countryCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetInvoice> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetInvoice> findByCountryCode4(String countryCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetInvoice> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetInvoice> findByPerilCode2(String perilCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetInvoice> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetInvoice> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInvoice> findByPerilCode3(String perilCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetInvoice> findByCountryCode5(String countryCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetInvoice> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetInvoice> findByCargoClass3(String cargoClass) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetInvoice> findByInvoiceNo2(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<FleetInvoice> findByInvoiceNo3(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<FleetInvoice> findByCountryCode6(String countryCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetInvoice> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInvoice> findByInvoiceNo4(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<FleetInvoice> findByCountryCode7(String countryCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetInvoice> findByPerilCode4(String perilCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetInvoice> findByCargoClass4(String cargoClass) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetInvoice> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetInvoice> findByApprovedFlag8(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetInvoice> findByFleetRef4(String fleetRef) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetInvoice> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInvoice> findByInvoiceNo5(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<FleetInvoice> findByPerilCode5(String perilCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetInvoice> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetInvoice> findByCountryCode8(String countryCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetInvoice> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetInvoice> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetInvoice> findByInvoiceNo6(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<FleetInvoice> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<FleetInvoice> findByInvoiceNo7(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<FleetInvoice> findByApprovedFlag9(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetInvoice> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetInvoice> findByApprovedFlag10(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetInvoice> findByInvoiceNo8(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<FleetInvoice> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetInvoice> findByCargoClass5(String cargoClass) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetInvoice> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetInvoice> findByFleetRef5(String fleetRef) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetInvoice> findByPerilCode6(String perilCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetInvoice> findByCargoClass6(String cargoClass) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<FleetInvoice> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetInvoice> findByPerilCode7(String perilCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<FleetInvoice> findByInvoiceNo9(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<FleetInvoice> findByApprovedFlag11(boolean approvedFlag) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetInvoice> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<FleetInvoice> findByCountryCode9(String countryCode) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetInvoice> findByCargoClass7(String cargoClass) {
        String sql = "SELECT INVOICE_NO, FLEET_REF, RESERVE_AMOUNT, SUM_INSURED, GROSS_AMOUNT FROM ELW.FLEET_INVOICE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

}
