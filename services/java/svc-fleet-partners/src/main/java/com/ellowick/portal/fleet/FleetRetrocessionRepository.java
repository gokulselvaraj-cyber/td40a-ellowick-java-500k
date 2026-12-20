/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetRetrocessionRepository - generated from the policy administration domain model; maintained by hand since 2023-11-25.
 */
package com.ellowick.portal.fleet;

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
 * Component that extracts fleet retrocession for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 1994-03-20
 */
@Repository
public class FleetRetrocessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetRetrocession> MAPPER = (rs, row) -> {
        FleetRetrocession entity = new FleetRetrocession();
        entity.setRetrocessionNo(rs.getString("RETROCESSION_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public FleetRetrocessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetRetrocession> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRetrocession> findByRemarks(String remarks) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetRetrocession> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetRetrocession> findByQuantity(int quantity) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRetrocession> findByRemarks2(String remarks) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetRetrocession> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetRetrocession> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetRetrocession> findByFleetRef(String fleetRef) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRetrocession> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRetrocession> findByFleetRef2(String fleetRef) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRetrocession> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRetrocession> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetRetrocession> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetRetrocession> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetRetrocession> findByFleetRef3(String fleetRef) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRetrocession> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRetrocession> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetRetrocession> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRetrocession> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRetrocession> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetRetrocession> findByQuantity2(int quantity) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRetrocession> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetRetrocession> findByRetrocessionNo(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<FleetRetrocession> findByCountryCode(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<FleetRetrocession> findByFleetRef4(String fleetRef) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRetrocession> findByInsuredName(String insuredName) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetRetrocession> findByRetrocessionNo2(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<FleetRetrocession> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetRetrocession> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRetrocession> findByRemarks3(String remarks) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetRetrocession> findByQuantity3(int quantity) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRetrocession> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetRetrocession> findByQuantity4(int quantity) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRetrocession> findByRetrocessionNo3(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<FleetRetrocession> findByFleetRef5(String fleetRef) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRetrocession> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetRetrocession> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetRetrocession> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<FleetRetrocession> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetRetrocession> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetRetrocession> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetRetrocession> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<FleetRetrocession> findByFleetRef6(String fleetRef) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRetrocession> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetRetrocession> findByRemarks4(String remarks) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<FleetRetrocession> findByInsuredName2(String insuredName) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetRetrocession> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetRetrocession> findByInsuredName3(String insuredName) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetRetrocession> findByFleetRef7(String fleetRef) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRetrocession> findByCountryCode2(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, FLEET_REF, COUNTRY_CODE, EFFECTIVE_DATE, DEDUCTIBLE_AMOUNT FROM ELW.FLEET_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
