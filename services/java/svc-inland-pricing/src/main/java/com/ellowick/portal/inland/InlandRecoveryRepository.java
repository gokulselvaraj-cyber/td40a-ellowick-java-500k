/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandRecoveryRepository - generated from the policy administration domain model; maintained by hand since 2011-07-27.
 */
package com.ellowick.portal.inland;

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
 * Component that allocates inland recovery for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2017-03-25
 */
@Repository
public class InlandRecoveryRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandRecovery> MAPPER = (rs, row) -> {
        InlandRecovery entity = new InlandRecovery();
        entity.setRecoveryNo(rs.getString("RECOVERY_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        return entity;
    };

    public InlandRecoveryRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandRecovery> findByInlandRef(String inlandRef) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRecovery> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandRecovery> findByCountryCode(String countryCode) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandRecovery> findByInlandRef2(String inlandRef) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRecovery> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandRecovery> findByContactEmail(String contactEmail) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandRecovery> findByBrokerRef(String brokerRef) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandRecovery> findByRecoveryNo(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<InlandRecovery> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<InlandRecovery> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandRecovery> findByRecoveryNo2(String recoveryNo) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE RECOVERY_NO = ?";
        return jdbc.query(sql, MAPPER, recoveryNo);
    }

    public List<InlandRecovery> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandRecovery> findByCountryCode2(String countryCode) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandRecovery> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandRecovery> findByCountryCode3(String countryCode) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandRecovery> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandRecovery> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandRecovery> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandRecovery> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandRecovery> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandRecovery> findByCountryCode4(String countryCode) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandRecovery> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandRecovery> findByInlandRef3(String inlandRef) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRecovery> findByContactEmail2(String contactEmail) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandRecovery> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT RECOVERY_NO, INLAND_REF, CURRENCY_CODE, COUNTRY_CODE, UPDATED_TS FROM ELW.INLAND_RECOVERY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
