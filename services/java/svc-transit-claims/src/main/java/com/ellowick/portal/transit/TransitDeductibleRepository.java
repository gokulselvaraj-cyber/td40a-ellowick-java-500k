/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitDeductibleRepository - generated from the policy administration domain model; maintained by hand since 2024-11-15.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves transit deductible for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2005-05-15
 */
@Repository
public class TransitDeductibleRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitDeductible> MAPPER = (rs, row) -> {
        TransitDeductible entity = new TransitDeductible();
        entity.setDeductibleNo(rs.getString("DEDUCTIBLE_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public TransitDeductibleRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitDeductible> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitDeductible> findByCargoClass(String cargoClass) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitDeductible> findByContactEmail(String contactEmail) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitDeductible> findByDeductibleNo(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<TransitDeductible> findByDeductibleNo2(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<TransitDeductible> findByTransitRef(String transitRef) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitDeductible> findByCargoClass2(String cargoClass) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitDeductible> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitDeductible> findByCountryCode(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitDeductible> findByContactEmail2(String contactEmail) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitDeductible> findByCargoClass3(String cargoClass) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitDeductible> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitDeductible> findByCargoClass4(String cargoClass) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitDeductible> findByTransitRef2(String transitRef) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitDeductible> findByCountryCode2(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitDeductible> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitDeductible> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitDeductible> findByQuantity(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitDeductible> findByCreatedBy(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitDeductible> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitDeductible> findByTransitRef3(String transitRef) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitDeductible> findByCreatedBy2(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitDeductible> findByCreatedBy3(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitDeductible> findByVoyageRef(String voyageRef) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitDeductible> findByDeductibleNo3(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<TransitDeductible> findByCountryCode3(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitDeductible> findByTransitRef4(String transitRef) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitDeductible> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitDeductible> findByDeductibleNo4(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<TransitDeductible> findByQuantity2(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitDeductible> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitDeductible> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitDeductible> findByCountryCode4(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitDeductible> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitDeductible> findByTransitRef5(String transitRef) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitDeductible> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<TransitDeductible> findByCargoClass5(String cargoClass) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitDeductible> findByQuantity3(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitDeductible> findByCountryCode5(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitDeductible> findByTransitRef6(String transitRef) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitDeductible> findByCargoClass6(String cargoClass) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitDeductible> findByContactEmail3(String contactEmail) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitDeductible> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitDeductible> findByTransitRef7(String transitRef) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitDeductible> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitDeductible> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<TransitDeductible> findByContactEmail4(String contactEmail) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitDeductible> findByCountryCode6(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitDeductible> findByCreatedBy4(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitDeductible> findByCountryCode7(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitDeductible> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitDeductible> findByCountryCode8(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitDeductible> findByCountryCode9(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitDeductible> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitDeductible> findByQuantity4(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitDeductible> findByQuantity5(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitDeductible> findByCountryCode10(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitDeductible> findByContactEmail5(String contactEmail) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitDeductible> findByQuantity6(int quantity) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitDeductible> findByCreatedBy5(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitDeductible> findByDeductibleNo5(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<TransitDeductible> findByDeductibleNo6(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<TransitDeductible> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, TRANSIT_REF, CARGO_CLASS, EFFECTIVE_DATE, SUM_INSURED FROM ELW.TRANSIT_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

}
