/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshorePaymentRepository - generated from the policy administration domain model; maintained by hand since 1999-04-25.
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
 * Component that posts offshore payment before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2023-11-06
 */
@Repository
public class OffshorePaymentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshorePayment> MAPPER = (rs, row) -> {
        OffshorePayment entity = new OffshorePayment();
        entity.setPaymentNo(rs.getString("PAYMENT_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public OffshorePaymentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshorePayment> findByTreatyRef(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshorePayment> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshorePayment> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshorePayment> findByVoyageRef(String voyageRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshorePayment> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshorePayment> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshorePayment> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshorePayment> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshorePayment> findByPaymentNo(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<OffshorePayment> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshorePayment> findByQuantity(int quantity) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshorePayment> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshorePayment> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshorePayment> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshorePayment> findByLineCount(int lineCount) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshorePayment> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshorePayment> findByLineCount2(int lineCount) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshorePayment> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshorePayment> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshorePayment> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshorePayment> findByInsuredName(String insuredName) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshorePayment> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshorePayment> findByInsuredName2(String insuredName) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshorePayment> findByQuantity2(int quantity) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshorePayment> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePayment> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshorePayment> findByInsuredName3(String insuredName) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshorePayment> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshorePayment> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshorePayment> findByInsuredName4(String insuredName) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshorePayment> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshorePayment> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshorePayment> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePayment> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshorePayment> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshorePayment> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshorePayment> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshorePayment> findByTreatyRef8(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshorePayment> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshorePayment> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshorePayment> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshorePayment> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshorePayment> findByPaymentNo2(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<OffshorePayment> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshorePayment> findByLineCount3(int lineCount) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshorePayment> findByPaymentNo3(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<OffshorePayment> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshorePayment> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshorePayment> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<OffshorePayment> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshorePayment> findByPaymentNo4(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<OffshorePayment> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshorePayment> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshorePayment> findByLineCount4(int lineCount) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshorePayment> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT PAYMENT_NO, OFFSHORE_REF, SUM_INSURED, LINE_COUNT, INSURED_NAME FROM ELW.OFFSHORE_PAYMENT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
