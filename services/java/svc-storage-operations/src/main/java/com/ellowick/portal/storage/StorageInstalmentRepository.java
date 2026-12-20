/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageInstalmentRepository - generated from the policy administration domain model; maintained by hand since 2019-12-09.
 */
package com.ellowick.portal.storage;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts storage instalment before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2024-03-22
 */
@Repository
public class StorageInstalmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageInstalment> MAPPER = (rs, row) -> {
        StorageInstalment entity = new StorageInstalment();
        entity.setInstalmentNo(rs.getString("INSTALMENT_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public StorageInstalmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageInstalment> findByInsuredName(String insuredName) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageInstalment> findByInstalmentNo(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<StorageInstalment> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageInstalment> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageInstalment> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageInstalment> findByCountryCode(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageInstalment> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageInstalment> findByRemarks(String remarks) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageInstalment> findByCargoClass(String cargoClass) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageInstalment> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageInstalment> findByCargoClass2(String cargoClass) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageInstalment> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageInstalment> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageInstalment> findByRemarks2(String remarks) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageInstalment> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageInstalment> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageInstalment> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageInstalment> findByCountryCode2(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageInstalment> findByInsuredName2(String insuredName) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageInstalment> findByTreatyRef(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageInstalment> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageInstalment> findByCountryCode3(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageInstalment> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageInstalment> findByStorageRef(String storageRef) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageInstalment> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<StorageInstalment> findByCountryCode4(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageInstalment> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageInstalment> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<StorageInstalment> findByCargoClass3(String cargoClass) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<StorageInstalment> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageInstalment> findByCountryCode5(String countryCode) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<StorageInstalment> findByInstalmentNo2(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<StorageInstalment> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageInstalment> findByRemarks3(String remarks) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<StorageInstalment> findByStorageRef2(String storageRef) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageInstalment> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageInstalment> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<StorageInstalment> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<StorageInstalment> findByInstalmentNo3(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<StorageInstalment> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<StorageInstalment> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, STORAGE_REF, COUNTRY_CODE, PORT_OF_DISCHARGE, INSURED_NAME FROM ELW.STORAGE_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
