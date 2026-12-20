/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityPaymentRepository - generated from the policy administration domain model; maintained by hand since 2009-04-03.
 */
package com.ellowick.portal.liability;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates liability payment for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 1997-07-10
 */
@Repository
public class LiabilityPaymentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityPayment> MAPPER = (rs, row) -> {
        LiabilityPayment entity = new LiabilityPayment();
        entity.setPaymentNo(rs.getString("PAYMENT_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public LiabilityPaymentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityPayment> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityPayment> findByContainerCount(int containerCount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityPayment> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPayment> findByTreatyRef(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPayment> findByPerilCode(String perilCode) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityPayment> findByPaymentNo(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<LiabilityPayment> findByContainerCount2(int containerCount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityPayment> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPayment> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityPayment> findByContainerCount3(int containerCount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityPayment> findByPerilCode2(String perilCode) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityPayment> findByContainerCount4(int containerCount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityPayment> findByVoyageRef(String voyageRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityPayment> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPayment> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityPayment> findByPaymentNo2(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<LiabilityPayment> findByContainerCount5(int containerCount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityPayment> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPayment> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPayment> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityPayment> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPayment> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityPayment> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityPayment> findByPerilCode3(String perilCode) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityPayment> findByContainerCount6(int containerCount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityPayment> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityPayment> findByPaymentNo3(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<LiabilityPayment> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityPayment> findByContainerCount7(int containerCount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityPayment> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPayment> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityPayment> findByContainerCount8(int containerCount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityPayment> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityPayment> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPayment> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityPayment> findByPaymentNo4(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

    public List<LiabilityPayment> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPayment> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityPayment> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPayment> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPayment> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityPayment> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityPayment> findByPerilCode4(String perilCode) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityPayment> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityPayment> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityPayment> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPayment> findByContainerCount9(int containerCount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityPayment> findByContainerCount10(int containerCount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityPayment> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityPayment> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityPayment> findByTreatyRef8(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPayment> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityPayment> findByPerilCode5(String perilCode) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityPayment> findByTreatyRef9(String treatyRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPayment> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPayment> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityPayment> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPayment> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityPayment> findByPaymentNo5(String paymentNo) {
        String sql = "SELECT PAYMENT_NO, LIABILITY_REF, TREATY_REF, CONTAINER_COUNT, VOYAGE_REF FROM ELW.LIABILITY_PAYMENT WHERE PAYMENT_NO = ?";
        return jdbc.query(sql, MAPPER, paymentNo);
    }

}
