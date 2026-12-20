/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerBordereauRepository - generated from the policy administration domain model; maintained by hand since 1994-08-14.
 */
package com.ellowick.claims.broker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on broker bordereau when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2019-03-11
 */
@Repository
public class BrokerBordereauRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerBordereau> MAPPER = (rs, row) -> {
        BrokerBordereau entity = new BrokerBordereau();
        entity.setBordereauNo(rs.getString("BORDEREAU_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        return entity;
    };

    public BrokerBordereauRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerBordereau> findByTreatyRef(String treatyRef) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerBordereau> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerBordereau> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBordereau> findByBrokerRef(String brokerRef) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBordereau> findByPriority(int priority) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerBordereau> findByPriority2(int priority) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerBordereau> findByPriority3(int priority) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerBordereau> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerBordereau> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBordereau> findByBordereauNo(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<BrokerBordereau> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerBordereau> findByInsuredName(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerBordereau> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBordereau> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerBordereau> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerBordereau> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerBordereau> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerBordereau> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerBordereau> findByBordereauNo2(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<BrokerBordereau> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerBordereau> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBordereau> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<BrokerBordereau> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<BrokerBordereau> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<BrokerBordereau> findByBordereauNo3(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<BrokerBordereau> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerBordereau> findByPriority4(int priority) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerBordereau> findByBordereauNo4(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, BROKER_REF, RESERVE_AMOUNT, SURVEYOR_REF, DEDUCTIBLE_AMOUNT FROM ELW.BROKER_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

}
