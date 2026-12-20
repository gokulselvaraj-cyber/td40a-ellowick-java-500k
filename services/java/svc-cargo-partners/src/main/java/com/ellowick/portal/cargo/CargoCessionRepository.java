/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoCessionRepository - generated from the policy administration domain model; maintained by hand since 2006-08-14.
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
 * Component that posts cargo cession for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2022-02-03
 */
@Repository
public class CargoCessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoCession> MAPPER = (rs, row) -> {
        CargoCession entity = new CargoCession();
        entity.setCessionNo(rs.getString("CESSION_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public CargoCessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoCession> findByRemarks(String remarks) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoCession> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoCession> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<CargoCession> findByCessionNo(String cessionNo) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<CargoCession> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoCession> findByRemarks2(String remarks) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoCession> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<CargoCession> findByCargoRef(String cargoRef) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCession> findByQuantity(int quantity) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoCession> findByCountryCode(String countryCode) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoCession> findByCountryCode2(String countryCode) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoCession> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCession> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCession> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoCession> findByCountryCode3(String countryCode) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoCession> findByQuantity2(int quantity) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoCession> findByPriority(int priority) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoCession> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoCession> findByQuantity3(int quantity) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoCession> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoCession> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCession> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoCession> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoCession> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoCession> findByCessionNo2(String cessionNo) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<CargoCession> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCession> findByPriority2(int priority) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoCession> findByRemarks3(String remarks) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoCession> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<CargoCession> findByCountryCode4(String countryCode) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoCession> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoCession> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<CargoCession> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoCession> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCession> findByQuantity4(int quantity) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoCession> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoCession> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoCession> findByCountryCode5(String countryCode) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoCession> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<CargoCession> findByCargoRef2(String cargoRef) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCession> findByCargoRef3(String cargoRef) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCession> findByRemarks4(String remarks) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoCession> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoCession> findByCargoRef4(String cargoRef) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoCession> findByQuantity5(int quantity) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoCession> findByQuantity6(int quantity) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoCession> findByQuantity7(int quantity) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<CargoCession> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoCession> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoCession> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoCession> findByCessionNo3(String cessionNo) {
        String sql = "SELECT CESSION_NO, CARGO_REF, PRIORITY, COUNTRY_CODE, TREATY_REF FROM ELW.CARGO_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

}
