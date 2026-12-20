/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineInstalmentRepository - generated from the policy administration domain model; maintained by hand since 2021-09-10.
 */
package com.ellowick.portal.marine;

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
 * Component that loads marine instalment for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2024-10-09
 */
@Repository
public class MarineInstalmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineInstalment> MAPPER = (rs, row) -> {
        MarineInstalment entity = new MarineInstalment();
        entity.setInstalmentNo(rs.getString("INSTALMENT_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        return entity;
    };

    public MarineInstalmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineInstalment> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineInstalment> findByPriority(int priority) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineInstalment> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineInstalment> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineInstalment> findByMarineRef(String marineRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInstalment> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInstalment> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineInstalment> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineInstalment> findByTreatyRef(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineInstalment> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInstalment> findByPriority2(int priority) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineInstalment> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInstalment> findByInstalmentNo(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<MarineInstalment> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineInstalment> findByPriority3(int priority) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineInstalment> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineInstalment> findByContactEmail(String contactEmail) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineInstalment> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineInstalment> findByBrokerRef(String brokerRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineInstalment> findByInstalmentNo2(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<MarineInstalment> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInstalment> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineInstalment> findByContactEmail2(String contactEmail) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineInstalment> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineInstalment> findByMarineRef2(String marineRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInstalment> findByPriority4(int priority) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineInstalment> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<MarineInstalment> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineInstalment> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInstalment> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineInstalment> findByInstalmentNo3(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<MarineInstalment> findByMarineRef3(String marineRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInstalment> findByInstalmentNo4(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<MarineInstalment> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineInstalment> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<MarineInstalment> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInstalment> findByContactEmail3(String contactEmail) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineInstalment> findByInstalmentNo5(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<MarineInstalment> findByPriority5(int priority) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineInstalment> findByPriority6(int priority) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineInstalment> findByMarineRef4(String marineRef) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInstalment> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineInstalment> findByInstalmentNo6(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, MARINE_REF, CANCELLED_FLAG, SURVEYOR_REF, EXPIRY_DATE FROM ELW.MARINE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

}
