/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceTariffRepository - generated from the policy administration domain model; maintained by hand since 1999-11-22.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches reinsurance tariff after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 1997-02-16
 */
@Repository
public class ReinsuranceTariffRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceTariff> MAPPER = (rs, row) -> {
        ReinsuranceTariff entity = new ReinsuranceTariff();
        entity.setTariffNo(rs.getString("TARIFF_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        return entity;
    };

    public ReinsuranceTariffRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceTariff> findByCreatedBy(String createdBy) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceTariff> findByTariffNo(String tariffNo) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<ReinsuranceTariff> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceTariff> findByContactEmail(String contactEmail) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceTariff> findByContactEmail2(String contactEmail) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceTariff> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceTariff> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceTariff> findByTariffNo2(String tariffNo) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<ReinsuranceTariff> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceTariff> findByContainerCount(int containerCount) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceTariff> findByContainerCount2(int containerCount) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceTariff> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceTariff> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceTariff> findByCreatedBy2(String createdBy) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceTariff> findByTariffNo3(String tariffNo) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<ReinsuranceTariff> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceTariff> findByCreatedBy3(String createdBy) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceTariff> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceTariff> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceTariff> findByCreatedBy4(String createdBy) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceTariff> findByCreatedBy5(String createdBy) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceTariff> findByCreatedBy6(String createdBy) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceTariff> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceTariff> findByCreatedBy7(String createdBy) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceTariff> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceTariff> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceTariff> findByCreatedBy8(String createdBy) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceTariff> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceTariff> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceTariff> findByContainerCount3(int containerCount) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceTariff> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ReinsuranceTariff> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceTariff> findByContactEmail3(String contactEmail) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceTariff> findByReinsuranceRef5(String reinsuranceRef) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceTariff> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceTariff> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT TARIFF_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, CONTACT_EMAIL FROM ELW.REINSURANCE_TARIFF WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
