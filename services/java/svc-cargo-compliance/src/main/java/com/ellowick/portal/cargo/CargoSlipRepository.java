/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoSlipRepository - generated from the policy administration domain model; maintained by hand since 2012-04-01.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches cargo slip once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2024-08-05
 */
@Repository
public class CargoSlipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoSlip> MAPPER = (rs, row) -> {
        CargoSlip entity = new CargoSlip();
        entity.setSlipNo(rs.getString("SLIP_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        return entity;
    };

    public CargoSlipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoSlip> findByContactEmail(String contactEmail) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoSlip> findBySlipNo(String slipNo) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<CargoSlip> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoSlip> findByCountryCode(String countryCode) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoSlip> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoSlip> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoSlip> findByCargoRef(String cargoRef) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoSlip> findByInsuredName(String insuredName) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoSlip> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoSlip> findByCountryCode2(String countryCode) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoSlip> findBySlipNo2(String slipNo) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<CargoSlip> findByPerilCode(String perilCode) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoSlip> findByInsuredName2(String insuredName) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoSlip> findByCargoRef2(String cargoRef) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoSlip> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoSlip> findByInsuredName3(String insuredName) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoSlip> findByCountryCode3(String countryCode) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoSlip> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoSlip> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoSlip> findByInsuredName4(String insuredName) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoSlip> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoSlip> findByPerilCode2(String perilCode) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoSlip> findByCountryCode4(String countryCode) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoSlip> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoSlip> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoSlip> findByInsuredName5(String insuredName) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoSlip> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoSlip> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoSlip> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoSlip> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoSlip> findByInsuredName6(String insuredName) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoSlip> findBySlipNo3(String slipNo) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<CargoSlip> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoSlip> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoSlip> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoSlip> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoSlip> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoSlip> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoSlip> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoSlip> findByContactEmail2(String contactEmail) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoSlip> findByInsuredName7(String insuredName) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoSlip> findByCountryCode5(String countryCode) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoSlip> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<CargoSlip> findBySlipNo4(String slipNo) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<CargoSlip> findBySlipNo5(String slipNo) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<CargoSlip> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoSlip> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoSlip> findByCountryCode6(String countryCode) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoSlip> findByCountryCode7(String countryCode) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoSlip> findBySlipNo6(String slipNo) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<CargoSlip> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoSlip> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoSlip> findBySumInsured8(BigDecimal sumInsured) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoSlip> findByCargoRef3(String cargoRef) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoSlip> findByPerilCode3(String perilCode) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<CargoSlip> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoSlip> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoSlip> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoSlip> findByCargoRef4(String cargoRef) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoSlip> findByTaxAmount7(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, CARGO_REF, COUNTRY_CODE, CANCELLED_FLAG, INSURED_NAME FROM ELW.CARGO_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

}
