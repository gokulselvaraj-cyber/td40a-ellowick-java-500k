/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreClauseRepository - generated from the policy administration domain model; maintained by hand since 2024-02-06.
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
 * Component that screens offshore clause so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2020-05-08
 */
@Repository
public class OffshoreClauseRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreClause> MAPPER = (rs, row) -> {
        OffshoreClause entity = new OffshoreClause();
        entity.setClauseNo(rs.getString("CLAUSE_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public OffshoreClauseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreClause> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreClause> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreClause> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreClause> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreClause> findByClauseNo(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<OffshoreClause> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClause> findByClauseNo2(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<OffshoreClause> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClause> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreClause> findByClauseNo3(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<OffshoreClause> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClause> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreClause> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClause> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClause> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreClause> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreClause> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreClause> findByQuantity(int quantity) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClause> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreClause> findByQuantity2(int quantity) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClause> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreClause> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreClause> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClause> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreClause> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClause> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreClause> findByClauseNo4(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<OffshoreClause> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreClause> findByQuantity3(int quantity) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClause> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreClause> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreClause> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreClause> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClause> findByQuantity4(int quantity) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClause> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreClause> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreClause> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreClause> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreClause> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreClause> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreClause> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreClause> findByQuantity5(int quantity) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClause> findByGrossAmount9(BigDecimal grossAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClause> findByQuantity6(int quantity) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClause> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshoreClause> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreClause> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreClause> findByGrossAmount10(BigDecimal grossAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClause> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreClause> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreClause> findByReserveAmount9(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreClause> findByQuantity7(int quantity) {
        String sql = "SELECT CLAUSE_NO, OFFSHORE_REF, GROSS_WEIGHT_KG, GROSS_AMOUNT, TAX_AMOUNT FROM ELW.OFFSHORE_CLAUSE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
