/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandDepotRepository - generated from the policy administration domain model; maintained by hand since 2010-02-04.
 */
package com.ellowick.claims.inland;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads inland depot after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2023-02-24
 */
@Repository
public class InlandDepotRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandDepot> MAPPER = (rs, row) -> {
        InlandDepot entity = new InlandDepot();
        entity.setDepotNo(rs.getString("DEPOT_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public InlandDepotRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandDepot> findByQuantity(int quantity) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandDepot> findByInsuredName(String insuredName) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandDepot> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandDepot> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandDepot> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandDepot> findByContainerCount(int containerCount) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandDepot> findByInsuredName2(String insuredName) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandDepot> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandDepot> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandDepot> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandDepot> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandDepot> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandDepot> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandDepot> findByDepotNo(String depotNo) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<InlandDepot> findByDepotNo2(String depotNo) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<InlandDepot> findByInlandRef(String inlandRef) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandDepot> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandDepot> findByDepotNo3(String depotNo) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<InlandDepot> findByQuantity2(int quantity) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandDepot> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandDepot> findByCreatedBy(String createdBy) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandDepot> findByInlandRef2(String inlandRef) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandDepot> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandDepot> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandDepot> findByContainerCount2(int containerCount) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandDepot> findByDepotNo4(String depotNo) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<InlandDepot> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandDepot> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandDepot> findByInsuredName3(String insuredName) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandDepot> findByCreatedBy2(String createdBy) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandDepot> findByCountryCode(String countryCode) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandDepot> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandDepot> findByDepotNo5(String depotNo) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<InlandDepot> findByInsuredName4(String insuredName) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandDepot> findByCreatedBy3(String createdBy) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandDepot> findByCountryCode2(String countryCode) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandDepot> findByDepotNo6(String depotNo) {
        String sql = "SELECT DEPOT_NO, INLAND_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, COUNTRY_CODE FROM ELW.INLAND_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

}
