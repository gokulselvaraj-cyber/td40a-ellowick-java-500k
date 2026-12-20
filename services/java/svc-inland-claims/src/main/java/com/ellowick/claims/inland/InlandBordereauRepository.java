/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandBordereauRepository - generated from the policy administration domain model; maintained by hand since 2024-01-16.
 */
package com.ellowick.claims.inland;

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
 * Component that enriches inland bordereau for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2005-08-19
 */
@Repository
public class InlandBordereauRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandBordereau> MAPPER = (rs, row) -> {
        InlandBordereau entity = new InlandBordereau();
        entity.setBordereauNo(rs.getString("BORDEREAU_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public InlandBordereauRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandBordereau> findByVesselName(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBordereau> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandBordereau> findByInlandRef(String inlandRef) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandBordereau> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandBordereau> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandBordereau> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandBordereau> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandBordereau> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandBordereau> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandBordereau> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandBordereau> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandBordereau> findByBordereauNo(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<InlandBordereau> findByCreatedBy(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandBordereau> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandBordereau> findByVesselName2(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBordereau> findByBordereauNo2(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<InlandBordereau> findByCreatedBy2(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandBordereau> findByBordereauNo3(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<InlandBordereau> findByCountryCode(String countryCode) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandBordereau> findByVoyageRef(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandBordereau> findByInlandRef2(String inlandRef) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandBordereau> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandBordereau> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandBordereau> findByInlandRef3(String inlandRef) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandBordereau> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandBordereau> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandBordereau> findByVesselName3(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBordereau> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandBordereau> findByCountryCode2(String countryCode) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandBordereau> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandBordereau> findByCountryCode3(String countryCode) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandBordereau> findByCreatedBy3(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandBordereau> findByCountryCode4(String countryCode) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandBordereau> findByInlandRef4(String inlandRef) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandBordereau> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandBordereau> findByBordereauNo4(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<InlandBordereau> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandBordereau> findByVesselName4(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBordereau> findByCountryCode5(String countryCode) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandBordereau> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandBordereau> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandBordereau> findByCreatedBy4(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandBordereau> findByCreatedBy5(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandBordereau> findByCreatedBy6(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandBordereau> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandBordereau> findByCountryCode6(String countryCode) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandBordereau> findByVesselName5(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandBordereau> findByCreatedBy7(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandBordereau> findByCreatedBy8(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandBordereau> findByCreatedBy9(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandBordereau> findByBordereauNo5(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<InlandBordereau> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandBordereau> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandBordereau> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandBordereau> findByBordereauNo6(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<InlandBordereau> findByCreatedBy10(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandBordereau> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandBordereau> findByCreatedBy11(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandBordereau> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandBordereau> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandBordereau> findByCreatedBy12(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandBordereau> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandBordereau> findByCreatedBy13(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, INLAND_REF, GROSS_AMOUNT, CREATED_TS, SUM_INSURED FROM ELW.INLAND_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
