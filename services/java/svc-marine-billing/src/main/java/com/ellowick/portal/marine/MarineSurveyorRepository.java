/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineSurveyorRepository - generated from the policy administration domain model; maintained by hand since 2014-10-25.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves marine surveyor for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2024-06-24
 */
@Repository
public class MarineSurveyorRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineSurveyor> MAPPER = (rs, row) -> {
        MarineSurveyor entity = new MarineSurveyor();
        entity.setSurveyorNo(rs.getString("SURVEYOR_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public MarineSurveyorRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineSurveyor> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineSurveyor> findByStatusCode(String statusCode) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSurveyor> findByCargoClass(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineSurveyor> findByCountryCode(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSurveyor> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSurveyor> findByCountryCode2(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSurveyor> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineSurveyor> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineSurveyor> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSurveyor> findByCargoClass2(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineSurveyor> findBySurveyorNo(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<MarineSurveyor> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineSurveyor> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineSurveyor> findByCountryCode3(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSurveyor> findBySurveyorNo2(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<MarineSurveyor> findByMarineRef(String marineRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineSurveyor> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineSurveyor> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineSurveyor> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineSurveyor> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineSurveyor> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineSurveyor> findByCargoClass3(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineSurveyor> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineSurveyor> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineSurveyor> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineSurveyor> findByStatusCode2(String statusCode) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSurveyor> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineSurveyor> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSurveyor> findByCountryCode4(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSurveyor> findByMarineRef2(String marineRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineSurveyor> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSurveyor> findByCargoClass4(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineSurveyor> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineSurveyor> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSurveyor> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineSurveyor> findByCountryCode5(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSurveyor> findByCargoClass5(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineSurveyor> findByMarineRef3(String marineRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineSurveyor> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSurveyor> findByMarineRef4(String marineRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineSurveyor> findByEffectiveDate8(LocalDate effectiveDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineSurveyor> findByMarineRef5(String marineRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineSurveyor> findByEffectiveDate9(LocalDate effectiveDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineSurveyor> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSurveyor> findByStatusCode3(String statusCode) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSurveyor> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineSurveyor> findBySurveyorNo3(String surveyorNo) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SURVEYOR_NO = ?";
        return jdbc.query(sql, MAPPER, surveyorNo);
    }

    public List<MarineSurveyor> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineSurveyor> findByCargoClass6(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineSurveyor> findByCountryCode6(String countryCode) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSurveyor> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineSurveyor> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineSurveyor> findByEffectiveDate10(LocalDate effectiveDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineSurveyor> findBySumInsured8(BigDecimal sumInsured) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSurveyor> findByCargoClass7(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineSurveyor> findBySumInsured9(BigDecimal sumInsured) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSurveyor> findBySumInsured10(BigDecimal sumInsured) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineSurveyor> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineSurveyor> findByEffectiveDate11(LocalDate effectiveDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineSurveyor> findByCargoClass8(String cargoClass) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineSurveyor> findByStatusCode4(String statusCode) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSurveyor> findByEffectiveDate12(LocalDate effectiveDate) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarineSurveyor> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT SURVEYOR_NO, MARINE_REF, COUNTRY_CODE, EFFECTIVE_DATE, STATUS_CODE FROM ELW.MARINE_SURVEYOR WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
