/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandAccumulationRepository - generated from the policy administration domain model; maintained by hand since 2008-01-11.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts inland accumulation once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2018-03-23
 */
@Repository
public class InlandAccumulationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandAccumulation> MAPPER = (rs, row) -> {
        InlandAccumulation entity = new InlandAccumulation();
        entity.setAccumulationNo(rs.getString("ACCUMULATION_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        return entity;
    };

    public InlandAccumulationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandAccumulation> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandAccumulation> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandAccumulation> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandAccumulation> findByInlandRef(String inlandRef) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandAccumulation> findByCargoClass(String cargoClass) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandAccumulation> findByInlandRef2(String inlandRef) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandAccumulation> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandAccumulation> findByInlandRef3(String inlandRef) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandAccumulation> findByCargoClass2(String cargoClass) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandAccumulation> findByAccumulationNo(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<InlandAccumulation> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandAccumulation> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandAccumulation> findByInlandRef4(String inlandRef) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandAccumulation> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT ACCUMULATION_NO, INLAND_REF, VOYAGE_REF, GROSS_AMOUNT, EXPIRY_DATE FROM ELW.INLAND_ACCUMULATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

}
