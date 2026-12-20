/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityCurrencyRepository - generated from the policy administration domain model; maintained by hand since 2011-07-09.
 */
package com.ellowick.claims.liability;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles liability currency ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2006-12-15
 */
@Repository
public class LiabilityCurrencyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityCurrency> MAPPER = (rs, row) -> {
        LiabilityCurrency entity = new LiabilityCurrency();
        entity.setCurrencyNo(rs.getString("CURRENCY_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public LiabilityCurrencyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityCurrency> findByCargoClass(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityCurrency> findByContactEmail(String contactEmail) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCurrency> findByCreatedBy(String createdBy) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCurrency> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCurrency> findByCurrencyNo(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<LiabilityCurrency> findByCurrencyNo2(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<LiabilityCurrency> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityCurrency> findByCurrencyNo3(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<LiabilityCurrency> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityCurrency> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCurrency> findByInsuredName(String insuredName) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCurrency> findByInsuredName2(String insuredName) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCurrency> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCurrency> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCurrency> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityCurrency> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityCurrency> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCurrency> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCurrency> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCurrency> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCurrency> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCurrency> findByCreatedBy3(String createdBy) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCurrency> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityCurrency> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityCurrency> findByCreatedBy4(String createdBy) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCurrency> findByStatusCode(String statusCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityCurrency> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCurrency> findByCargoClass3(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityCurrency> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityCurrency> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCurrency> findByContactEmail5(String contactEmail) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCurrency> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityCurrency> findByCurrencyNo4(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<LiabilityCurrency> findByCurrencyNo5(String currencyNo) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CURRENCY_NO = ?";
        return jdbc.query(sql, MAPPER, currencyNo);
    }

    public List<LiabilityCurrency> findByCargoClass4(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityCurrency> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityCurrency> findByInsuredName3(String insuredName) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCurrency> findByInsuredName4(String insuredName) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCurrency> findByStatusCode2(String statusCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityCurrency> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCurrency> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityCurrency> findByCreatedBy5(String createdBy) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCurrency> findByLiabilityRef6(String liabilityRef) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCurrency> findByInsuredName5(String insuredName) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCurrency> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityCurrency> findByStatusCode3(String statusCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityCurrency> findByLiabilityRef7(String liabilityRef) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCurrency> findByCargoClass5(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityCurrency> findByCargoClass6(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityCurrency> findByCurrencyCode7(String currencyCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityCurrency> findByCreatedBy6(String createdBy) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCurrency> findByLiabilityRef8(String liabilityRef) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCurrency> findByStatusCode4(String statusCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityCurrency> findByStatusCode5(String statusCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityCurrency> findByCreatedBy7(String createdBy) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityCurrency> findByStatusCode6(String statusCode) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityCurrency> findByLiabilityRef9(String liabilityRef) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCurrency> findByCargoClass7(String cargoClass) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityCurrency> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityCurrency> findByInsuredName6(String insuredName) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityCurrency> findByContactEmail6(String contactEmail) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCurrency> findByInsuredName7(String insuredName) {
        String sql = "SELECT CURRENCY_NO, LIABILITY_REF, GROSS_AMOUNT, CREATED_BY, STATUS_CODE FROM ELW.LIABILITY_CURRENCY WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

}
