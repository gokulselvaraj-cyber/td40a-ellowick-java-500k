/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineTariffRepository - generated from the policy administration domain model; maintained by hand since 2009-09-02.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens marine tariff for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2025-11-14
 */
@Repository
public class MarineTariffRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineTariff> MAPPER = (rs, row) -> {
        MarineTariff entity = new MarineTariff();
        entity.setTariffNo(rs.getString("TARIFF_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        return entity;
    };

    public MarineTariffRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineTariff> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineTariff> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTariff> findByQuantity(int quantity) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineTariff> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineTariff> findByRemarks(String remarks) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineTariff> findByCreatedBy(String createdBy) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineTariff> findByCreatedBy2(String createdBy) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineTariff> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineTariff> findByQuantity2(int quantity) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineTariff> findByRemarks2(String remarks) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineTariff> findByTariffNo(String tariffNo) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<MarineTariff> findByMarineRef(String marineRef) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTariff> findByQuantity3(int quantity) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineTariff> findByCreatedBy3(String createdBy) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineTariff> findByQuantity4(int quantity) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineTariff> findByRemarks3(String remarks) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineTariff> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineTariff> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTariff> findByRemarks4(String remarks) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineTariff> findByMarineRef2(String marineRef) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTariff> findByMarineRef3(String marineRef) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTariff> findByTariffNo2(String tariffNo) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<MarineTariff> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineTariff> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineTariff> findByRemarks5(String remarks) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineTariff> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineTariff> findByQuantity5(int quantity) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineTariff> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineTariff> findByTariffNo3(String tariffNo) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<MarineTariff> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineTariff> findByQuantity6(int quantity) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineTariff> findByRemarks6(String remarks) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineTariff> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineTariff> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTariff> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineTariff> findByQuantity7(int quantity) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineTariff> findByTariffNo4(String tariffNo) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<MarineTariff> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTariff> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineTariff> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineTariff> findByTariffNo5(String tariffNo) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<MarineTariff> findByTariffNo6(String tariffNo) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<MarineTariff> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineTariff> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineTariff> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineTariff> findByCreatedBy4(String createdBy) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineTariff> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTariff> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTariff> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineTariff> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTariff> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineTariff> findByQuantity8(int quantity) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineTariff> findByRemarks7(String remarks) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineTariff> findByRatePct8(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineTariff> findByQuantity9(int quantity) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<MarineTariff> findByTariffNo7(String tariffNo) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<MarineTariff> findByRatePct9(BigDecimal ratePct) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineTariff> findByMarineRef4(String marineRef) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTariff> findByTariffNo8(String tariffNo) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE TARIFF_NO = ?";
        return jdbc.query(sql, MAPPER, tariffNo);
    }

    public List<MarineTariff> findByQuantity10(int quantity) {
        String sql = "SELECT TARIFF_NO, MARINE_REF, GROSS_AMOUNT, DEDUCTIBLE_AMOUNT, NET_AMOUNT FROM ELW.MARINE_TARIFF WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
