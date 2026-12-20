/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandRenewalRepository - generated from the policy administration domain model; maintained by hand since 2024-11-16.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on inland renewal for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2025-10-05
 */
@Repository
public class InlandRenewalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandRenewal> MAPPER = (rs, row) -> {
        InlandRenewal entity = new InlandRenewal();
        entity.setRenewalNo(rs.getString("RENEWAL_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public InlandRenewalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandRenewal> findByInsuredName(String insuredName) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRenewal> findByBrokerRef(String brokerRef) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandRenewal> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandRenewal> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandRenewal> findByInsuredName2(String insuredName) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRenewal> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandRenewal> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandRenewal> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandRenewal> findByInsuredName3(String insuredName) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRenewal> findByInsuredName4(String insuredName) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRenewal> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandRenewal> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findByRenewalNo(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<InlandRenewal> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandRenewal> findByInlandRef(String inlandRef) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRenewal> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findByPerilCode(String perilCode) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandRenewal> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandRenewal> findByInlandRef2(String inlandRef) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRenewal> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandRenewal> findByPerilCode2(String perilCode) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandRenewal> findByInsuredName5(String insuredName) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRenewal> findByPerilCode3(String perilCode) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandRenewal> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandRenewal> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandRenewal> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandRenewal> findByCreatedBy(String createdBy) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandRenewal> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandRenewal> findByRenewalNo2(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<InlandRenewal> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandRenewal> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandRenewal> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandRenewal> findByInsuredName6(String insuredName) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRenewal> findByInsuredName7(String insuredName) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandRenewal> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandRenewal> findByRemarks(String remarks) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandRenewal> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandRenewal> findByRenewalNo3(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<InlandRenewal> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandRenewal> findByNetAmount8(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findByInlandRef3(String inlandRef) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRenewal> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandRenewal> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandRenewal> findByNetAmount9(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findByRenewalNo4(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<InlandRenewal> findByInlandRef4(String inlandRef) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRenewal> findByRemarks2(String remarks) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<InlandRenewal> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandRenewal> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandRenewal> findByRenewalNo5(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<InlandRenewal> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandRenewal> findByNetAmount10(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findByNetAmount11(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandRenewal> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandRenewal> findByInlandRef5(String inlandRef) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRenewal> findByCreatedBy2(String createdBy) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandRenewal> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandRenewal> findByPerilCode4(String perilCode) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandRenewal> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandRenewal> findByNetAmount12(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandRenewal> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandRenewal> findByNetAmount13(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandRenewal> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, REMARKS, PERIL_CODE FROM ELW.INLAND_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

}
