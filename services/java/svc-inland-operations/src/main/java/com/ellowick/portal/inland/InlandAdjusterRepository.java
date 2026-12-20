/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandAdjusterRepository - generated from the policy administration domain model; maintained by hand since 2011-03-17.
 */
package com.ellowick.portal.inland;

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
 * Component that enriches inland adjuster for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2023-02-03
 */
@Repository
public class InlandAdjusterRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandAdjuster> MAPPER = (rs, row) -> {
        InlandAdjuster entity = new InlandAdjuster();
        entity.setAdjusterNo(rs.getString("ADJUSTER_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public InlandAdjusterRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandAdjuster> findByInsuredName(String insuredName) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandAdjuster> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandAdjuster> findByInlandRef(String inlandRef) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandAdjuster> findByCargoClass(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandAdjuster> findByQuantity(int quantity) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandAdjuster> findByQuantity2(int quantity) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandAdjuster> findByTreatyRef(String treatyRef) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandAdjuster> findByAdjusterNo(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<InlandAdjuster> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandAdjuster> findByCargoClass2(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandAdjuster> findByLineCount(int lineCount) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandAdjuster> findByRemarks(String remarks) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandAdjuster> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandAdjuster> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandAdjuster> findByLineCount2(int lineCount) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandAdjuster> findByInsuredName2(String insuredName) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandAdjuster> findByQuantity3(int quantity) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandAdjuster> findByPriority(int priority) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandAdjuster> findByRemarks2(String remarks) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandAdjuster> findByPriority2(int priority) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandAdjuster> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandAdjuster> findByCargoClass3(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandAdjuster> findByRemarks3(String remarks) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandAdjuster> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandAdjuster> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandAdjuster> findByQuantity4(int quantity) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandAdjuster> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandAdjuster> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandAdjuster> findByRemarks4(String remarks) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandAdjuster> findByQuantity5(int quantity) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandAdjuster> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandAdjuster> findByQuantity6(int quantity) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandAdjuster> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandAdjuster> findByCargoClass4(String cargoClass) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandAdjuster> findByAdjusterNo2(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<InlandAdjuster> findByAdjusterNo3(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<InlandAdjuster> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandAdjuster> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT ADJUSTER_NO, INLAND_REF, TAX_AMOUNT, TREATY_REF, INSURED_NAME FROM ELW.INLAND_ADJUSTER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

}
