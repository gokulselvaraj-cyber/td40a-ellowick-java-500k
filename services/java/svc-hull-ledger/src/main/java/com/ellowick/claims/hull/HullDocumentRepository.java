/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullDocumentRepository - generated from the policy administration domain model; maintained by hand since 2000-06-15.
 */
package com.ellowick.claims.hull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives hull document for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2010-11-16
 */
@Repository
public class HullDocumentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullDocument> MAPPER = (rs, row) -> {
        HullDocument entity = new HullDocument();
        entity.setDocumentNo(rs.getString("DOCUMENT_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public HullDocumentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullDocument> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDocument> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullDocument> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullDocument> findByBrokerRef(String brokerRef) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullDocument> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullDocument> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullDocument> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDocument> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDocument> findByHullRef(String hullRef) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDocument> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullDocument> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullDocument> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullDocument> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullDocument> findByPriority(int priority) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullDocument> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullDocument> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDocument> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullDocument> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullDocument> findByDocumentNo(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<HullDocument> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullDocument> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullDocument> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullDocument> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullDocument> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullDocument> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDocument> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullDocument> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullDocument> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullDocument> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDocument> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDocument> findByDocumentNo2(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<HullDocument> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullDocument> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullDocument> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDocument> findByDocumentNo3(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<HullDocument> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullDocument> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDocument> findByHullRef2(String hullRef) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDocument> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullDocument> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullDocument> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullDocument> findByVesselName(String vesselName) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullDocument> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDocument> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullDocument> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullDocument> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDocument> findByDocumentNo4(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<HullDocument> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullDocument> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDocument> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullDocument> findByHullRef3(String hullRef) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDocument> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullDocument> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullDocument> findByPriority2(int priority) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullDocument> findByHullRef4(String hullRef) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDocument> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDocument> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDocument> findByHullRef5(String hullRef) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDocument> findByDeductibleAmount9(BigDecimal deductibleAmount) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDocument> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDocument> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullDocument> findBySumInsured8(BigDecimal sumInsured) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullDocument> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullDocument> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullDocument> findByRatePct8(BigDecimal ratePct) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullDocument> findByExpiryDate8(LocalDate expiryDate) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullDocument> findByDocumentNo5(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<HullDocument> findByDocumentNo6(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<HullDocument> findByLienFlag8(boolean lienFlag) {
        String sql = "SELECT DOCUMENT_NO, HULL_REF, RATE_PCT, SUM_INSURED, PRIORITY FROM ELW.HULL_DOCUMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

}
