/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreSalvageRepository - generated from the policy administration domain model; maintained by hand since 1994-03-18.
 */
package com.ellowick.claims.offshore;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses offshore salvage for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 1996-12-08
 */
@Repository
public class OffshoreSalvageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreSalvage> MAPPER = (rs, row) -> {
        OffshoreSalvage entity = new OffshoreSalvage();
        entity.setSalvageNo(rs.getString("SALVAGE_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public OffshoreSalvageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreSalvage> findBySalvageNo(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<OffshoreSalvage> findByPerilCode(String perilCode) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreSalvage> findByRemarks(String remarks) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreSalvage> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreSalvage> findByCountryCode(String countryCode) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreSalvage> findByQuantity(int quantity) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreSalvage> findByRemarks2(String remarks) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreSalvage> findByCountryCode2(String countryCode) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreSalvage> findBySalvageNo2(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<OffshoreSalvage> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreSalvage> findByPerilCode2(String perilCode) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreSalvage> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreSalvage> findByCountryCode3(String countryCode) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreSalvage> findBySalvageNo3(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<OffshoreSalvage> findBySalvageNo4(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<OffshoreSalvage> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreSalvage> findByCountryCode4(String countryCode) {
        String sql = "SELECT SALVAGE_NO, OFFSHORE_REF, QUANTITY, GROSS_WEIGHT_KG, PERIL_CODE FROM ELW.OFFSHORE_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
