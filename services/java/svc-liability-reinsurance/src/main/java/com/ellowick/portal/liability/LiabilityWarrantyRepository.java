/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityWarrantyRepository - generated from the policy administration domain model; maintained by hand since 2009-08-23.
 */
package com.ellowick.portal.liability;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads liability warranty when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2001-12-17
 */
@Repository
public class LiabilityWarrantyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityWarranty> MAPPER = (rs, row) -> {
        LiabilityWarranty entity = new LiabilityWarranty();
        entity.setWarrantyNo(rs.getString("WARRANTY_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public LiabilityWarrantyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityWarranty> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT WARRANTY_NO, LIABILITY_REF, CREATED_BY, DEDUCTIBLE_AMOUNT, PORT_OF_LOADING FROM ELW.LIABILITY_WARRANTY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityWarranty> findByWarrantyNo(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, LIABILITY_REF, CREATED_BY, DEDUCTIBLE_AMOUNT, PORT_OF_LOADING FROM ELW.LIABILITY_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<LiabilityWarranty> findByCreatedBy(String createdBy) {
        String sql = "SELECT WARRANTY_NO, LIABILITY_REF, CREATED_BY, DEDUCTIBLE_AMOUNT, PORT_OF_LOADING FROM ELW.LIABILITY_WARRANTY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityWarranty> findByStatusCode(String statusCode) {
        String sql = "SELECT WARRANTY_NO, LIABILITY_REF, CREATED_BY, DEDUCTIBLE_AMOUNT, PORT_OF_LOADING FROM ELW.LIABILITY_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityWarranty> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT WARRANTY_NO, LIABILITY_REF, CREATED_BY, DEDUCTIBLE_AMOUNT, PORT_OF_LOADING FROM ELW.LIABILITY_WARRANTY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityWarranty> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT WARRANTY_NO, LIABILITY_REF, CREATED_BY, DEDUCTIBLE_AMOUNT, PORT_OF_LOADING FROM ELW.LIABILITY_WARRANTY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityWarranty> findByStatusCode2(String statusCode) {
        String sql = "SELECT WARRANTY_NO, LIABILITY_REF, CREATED_BY, DEDUCTIBLE_AMOUNT, PORT_OF_LOADING FROM ELW.LIABILITY_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityWarranty> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT WARRANTY_NO, LIABILITY_REF, CREATED_BY, DEDUCTIBLE_AMOUNT, PORT_OF_LOADING FROM ELW.LIABILITY_WARRANTY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityWarranty> findByStatusCode3(String statusCode) {
        String sql = "SELECT WARRANTY_NO, LIABILITY_REF, CREATED_BY, DEDUCTIBLE_AMOUNT, PORT_OF_LOADING FROM ELW.LIABILITY_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityWarranty> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT WARRANTY_NO, LIABILITY_REF, CREATED_BY, DEDUCTIBLE_AMOUNT, PORT_OF_LOADING FROM ELW.LIABILITY_WARRANTY WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityWarranty> findByCreatedBy2(String createdBy) {
        String sql = "SELECT WARRANTY_NO, LIABILITY_REF, CREATED_BY, DEDUCTIBLE_AMOUNT, PORT_OF_LOADING FROM ELW.LIABILITY_WARRANTY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityWarranty> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT WARRANTY_NO, LIABILITY_REF, CREATED_BY, DEDUCTIBLE_AMOUNT, PORT_OF_LOADING FROM ELW.LIABILITY_WARRANTY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
