/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceWarrantyRepository - generated from the policy administration domain model; maintained by hand since 1998-07-22.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches reinsurance warranty when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 1995-08-02
 */
@Repository
public class ReinsuranceWarrantyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceWarranty> MAPPER = (rs, row) -> {
        ReinsuranceWarranty entity = new ReinsuranceWarranty();
        entity.setWarrantyNo(rs.getString("WARRANTY_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public ReinsuranceWarrantyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceWarranty> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceWarranty> findByPriority(int priority) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceWarranty> findByPriority2(int priority) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceWarranty> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceWarranty> findByWarrantyNo(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<ReinsuranceWarranty> findByPriority3(int priority) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceWarranty> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceWarranty> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceWarranty> findByPriority4(int priority) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceWarranty> findByTreatyRef(String treatyRef) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceWarranty> findByWarrantyNo2(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<ReinsuranceWarranty> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceWarranty> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceWarranty> findByPriority5(int priority) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceWarranty> findByCargoClass(String cargoClass) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceWarranty> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceWarranty> findByPerilCode(String perilCode) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceWarranty> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceWarranty> findByCountryCode(String countryCode) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceWarranty> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceWarranty> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceWarranty> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceWarranty> findByPerilCode2(String perilCode) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceWarranty> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceWarranty> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceWarranty> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceWarranty> findByWarrantyNo3(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<ReinsuranceWarranty> findByCountryCode2(String countryCode) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceWarranty> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceWarranty> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceWarranty> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceWarranty> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceWarranty> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceWarranty> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceWarranty> findByCargoClass2(String cargoClass) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceWarranty> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceWarranty> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceWarranty> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceWarranty> findByPerilCode3(String perilCode) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceWarranty> findByPerilCode4(String perilCode) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceWarranty> findByCargoClass3(String cargoClass) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceWarranty> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceWarranty> findByCountryCode3(String countryCode) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceWarranty> findByWarrantyNo4(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<ReinsuranceWarranty> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceWarranty> findByPerilCode5(String perilCode) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceWarranty> findByWarrantyNo5(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<ReinsuranceWarranty> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceWarranty> findByWarrantyNo6(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<ReinsuranceWarranty> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceWarranty> findByCargoClass4(String cargoClass) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceWarranty> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceWarranty> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceWarranty> findByCountryCode4(String countryCode) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceWarranty> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceWarranty> findByPerilCode6(String perilCode) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceWarranty> findByCountryCode5(String countryCode) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ReinsuranceWarranty> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceWarranty> findByReinsuranceRef5(String reinsuranceRef) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceWarranty> findByWarrantyNo7(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<ReinsuranceWarranty> findBySumInsured8(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceWarranty> findBySumInsured9(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceWarranty> findByCargoClass5(String cargoClass) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceWarranty> findByCargoClass6(String cargoClass) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceWarranty> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceWarranty> findBySumInsured10(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceWarranty> findByPriority6(int priority) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceWarranty> findByPriority7(int priority) {
        String sql = "SELECT WARRANTY_NO, REINSURANCE_REF, COUNTRY_CODE, APPROVED_FLAG, TAX_AMOUNT FROM ELW.REINSURANCE_WARRANTY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
