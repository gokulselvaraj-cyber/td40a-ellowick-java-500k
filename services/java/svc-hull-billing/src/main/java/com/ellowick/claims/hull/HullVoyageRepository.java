/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullVoyageRepository - generated from the policy administration domain model; maintained by hand since 1999-10-28.
 */
package com.ellowick.claims.hull;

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
 * Component that re-rates hull voyage after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2009-05-21
 */
@Repository
public class HullVoyageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullVoyage> MAPPER = (rs, row) -> {
        HullVoyage entity = new HullVoyage();
        entity.setVoyageNo(rs.getString("VOYAGE_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public HullVoyageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullVoyage> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullVoyage> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullVoyage> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullVoyage> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullVoyage> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullVoyage> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullVoyage> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullVoyage> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullVoyage> findByContactEmail(String contactEmail) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullVoyage> findByVoyageNo(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<HullVoyage> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullVoyage> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullVoyage> findByContactEmail2(String contactEmail) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullVoyage> findByContactEmail3(String contactEmail) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullVoyage> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullVoyage> findByHullRef(String hullRef) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullVoyage> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullVoyage> findByVoyageNo2(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<HullVoyage> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullVoyage> findByVoyageNo3(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<HullVoyage> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullVoyage> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullVoyage> findByContactEmail4(String contactEmail) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullVoyage> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullVoyage> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullVoyage> findByVoyageNo4(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<HullVoyage> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullVoyage> findByUpdatedTs7(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullVoyage> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullVoyage> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullVoyage> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullVoyage> findByUpdatedTs8(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullVoyage> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullVoyage> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullVoyage> findByVoyageNo5(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<HullVoyage> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullVoyage> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullVoyage> findByInsuredName(String insuredName) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullVoyage> findByVoyageNo6(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<HullVoyage> findByContactEmail5(String contactEmail) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullVoyage> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullVoyage> findByVoyageNo7(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<HullVoyage> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullVoyage> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullVoyage> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullVoyage> findByUpdatedTs9(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullVoyage> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullVoyage> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullVoyage> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullVoyage> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullVoyage> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullVoyage> findByUpdatedTs10(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullVoyage> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullVoyage> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullVoyage> findByInsuredName2(String insuredName) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullVoyage> findByEffectiveDate8(LocalDate effectiveDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullVoyage> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<HullVoyage> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullVoyage> findByContactEmail6(String contactEmail) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullVoyage> findByVoyageNo8(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<HullVoyage> findByUpdatedTs11(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullVoyage> findByContactEmail7(String contactEmail) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullVoyage> findByUpdatedTs12(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<HullVoyage> findByUpdatedTs13(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, HULL_REF, SUM_INSURED, UPDATED_TS, EFFECTIVE_DATE FROM ELW.HULL_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
