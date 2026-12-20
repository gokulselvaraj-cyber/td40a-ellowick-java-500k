/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullEndorsementRepository - generated from the policy administration domain model; maintained by hand since 2012-05-23.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens hull endorsement ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2012-11-21
 */
@Repository
public class HullEndorsementRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullEndorsement> MAPPER = (rs, row) -> {
        HullEndorsement entity = new HullEndorsement();
        entity.setEndorsementNo(rs.getString("ENDORSEMENT_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public HullEndorsementRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullEndorsement> findByBrokerRef(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullEndorsement> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullEndorsement> findByInsuredName(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullEndorsement> findByHullRef(String hullRef) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullEndorsement> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullEndorsement> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullEndorsement> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullEndorsement> findByStatusCode(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullEndorsement> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullEndorsement> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullEndorsement> findByStatusCode2(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullEndorsement> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullEndorsement> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullEndorsement> findByInsuredName2(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullEndorsement> findByInsuredName3(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullEndorsement> findByQuantity(int quantity) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullEndorsement> findByStatusCode3(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullEndorsement> findByInsuredName4(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullEndorsement> findByStatusCode4(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullEndorsement> findByQuantity2(int quantity) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullEndorsement> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullEndorsement> findByStatusCode5(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullEndorsement> findByInsuredName5(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullEndorsement> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullEndorsement> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullEndorsement> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullEndorsement> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullEndorsement> findByStatusCode6(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullEndorsement> findByStatusCode7(String statusCode) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullEndorsement> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullEndorsement> findByQuantity3(int quantity) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullEndorsement> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullEndorsement> findByHullRef2(String hullRef) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullEndorsement> findByEndorsementNo(String endorsementNo) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE ENDORSEMENT_NO = ?";
        return jdbc.query(sql, MAPPER, endorsementNo);
    }

    public List<HullEndorsement> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullEndorsement> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<HullEndorsement> findByHullRef3(String hullRef) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullEndorsement> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullEndorsement> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullEndorsement> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullEndorsement> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullEndorsement> findByInsuredName6(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullEndorsement> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullEndorsement> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullEndorsement> findByQuantity4(int quantity) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullEndorsement> findByInsuredName7(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullEndorsement> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullEndorsement> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullEndorsement> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullEndorsement> findByDeductibleAmount9(BigDecimal deductibleAmount) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullEndorsement> findByInsuredName8(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullEndorsement> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullEndorsement> findByInsuredName9(String insuredName) {
        String sql = "SELECT ENDORSEMENT_NO, HULL_REF, INSURED_NAME, DEDUCTIBLE_AMOUNT, QUANTITY FROM ELW.HULL_ENDORSEMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

}
