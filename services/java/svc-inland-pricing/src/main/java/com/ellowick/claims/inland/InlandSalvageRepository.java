/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandSalvageRepository - generated from the policy administration domain model; maintained by hand since 1994-09-16.
 */
package com.ellowick.claims.inland;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles inland salvage so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 1996-05-21
 */
@Repository
public class InlandSalvageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandSalvage> MAPPER = (rs, row) -> {
        InlandSalvage entity = new InlandSalvage();
        entity.setSalvageNo(rs.getString("SALVAGE_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public InlandSalvageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandSalvage> findByLineCount(int lineCount) {
        String sql = "SELECT SALVAGE_NO, INLAND_REF, STATUS_CODE, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.INLAND_SALVAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandSalvage> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT SALVAGE_NO, INLAND_REF, STATUS_CODE, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.INLAND_SALVAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandSalvage> findByTreatyRef(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, INLAND_REF, STATUS_CODE, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.INLAND_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandSalvage> findByCargoClass(String cargoClass) {
        String sql = "SELECT SALVAGE_NO, INLAND_REF, STATUS_CODE, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.INLAND_SALVAGE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandSalvage> findByInlandRef(String inlandRef) {
        String sql = "SELECT SALVAGE_NO, INLAND_REF, STATUS_CODE, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.INLAND_SALVAGE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSalvage> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT SALVAGE_NO, INLAND_REF, STATUS_CODE, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.INLAND_SALVAGE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandSalvage> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT SALVAGE_NO, INLAND_REF, STATUS_CODE, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.INLAND_SALVAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandSalvage> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT SALVAGE_NO, INLAND_REF, STATUS_CODE, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.INLAND_SALVAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandSalvage> findByInlandRef2(String inlandRef) {
        String sql = "SELECT SALVAGE_NO, INLAND_REF, STATUS_CODE, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.INLAND_SALVAGE WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSalvage> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT SALVAGE_NO, INLAND_REF, STATUS_CODE, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.INLAND_SALVAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandSalvage> findByCargoClass2(String cargoClass) {
        String sql = "SELECT SALVAGE_NO, INLAND_REF, STATUS_CODE, GROSS_WEIGHT_KG, INSURED_NAME FROM ELW.INLAND_SALVAGE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

}
