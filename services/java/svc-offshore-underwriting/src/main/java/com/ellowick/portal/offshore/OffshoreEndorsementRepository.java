/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreEndorsementRepository - generated from the policy administration domain model; maintained by hand since 2016-09-20.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on offshore endorsement for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2023-02-26
 */
@Repository
public class OffshoreEndorsementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreEndorsement> MAPPER = (rs, row) -> {
        OffshoreEndorsement entity = new OffshoreEndorsement();
        entity.setEndorsementNo(rs.getString("ENDORSEMENT_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public OffshoreEndorsementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreEndorsement> findByCargoClass(String cargoClass) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreEndorsement> findByInsuredName(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreEndorsement> findByContainerCount(int containerCount) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreEndorsement> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreEndorsement> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreEndorsement> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreEndorsement> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreEndorsement> findByCargoClass2(String cargoClass) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreEndorsement> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreEndorsement> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreEndorsement> findByCargoClass3(String cargoClass) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreEndorsement> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreEndorsement> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreEndorsement> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreEndorsement> findByBrokerRef(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreEndorsement> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreEndorsement> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreEndorsement> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreEndorsement> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreEndorsement> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreEndorsement> findByEndorsementNo(String endorsementNo) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE ENDORSEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, endorsementNo);
    }

    public List<OffshoreEndorsement> findByCargoClass4(String cargoClass) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreEndorsement> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreEndorsement> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreEndorsement> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreEndorsement> findByInsuredName2(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreEndorsement> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreEndorsement> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreEndorsement> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreEndorsement> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreEndorsement> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreEndorsement> findByEndorsementNo2(String endorsementNo) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE ENDORSEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, endorsementNo);
    }

    public List<OffshoreEndorsement> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreEndorsement> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreEndorsement> findByCargoClass5(String cargoClass) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreEndorsement> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreEndorsement> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreEndorsement> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreEndorsement> findByInsuredName3(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreEndorsement> findByInsuredName4(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreEndorsement> findByContainerCount2(int containerCount) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<OffshoreEndorsement> findByTaxAmount7(BigDecimal taxAmount) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreEndorsement> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreEndorsement> findByEndorsementNo3(String endorsementNo) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE ENDORSEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, endorsementNo);
    }

    public List<OffshoreEndorsement> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, OFFSHORE_REF, CONTAINER_COUNT, CARGO_CLASS, INSURED_NAME FROM ELW.OFFSHORE_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

}
