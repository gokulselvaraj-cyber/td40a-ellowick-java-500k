/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerRetrocessionRepository - generated from the policy administration domain model; maintained by hand since 2002-06-23.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads broker retrocession when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2001-05-03
 */
@Repository
public class BrokerRetrocessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerRetrocession> MAPPER = (rs, row) -> {
        BrokerRetrocession entity = new BrokerRetrocession();
        entity.setRetrocessionNo(rs.getString("RETROCESSION_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public BrokerRetrocessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerRetrocession> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerRetrocession> findByPerilCode(String perilCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerRetrocession> findByLineCount(int lineCount) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerRetrocession> findByPerilCode2(String perilCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerRetrocession> findByLineCount2(int lineCount) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerRetrocession> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerRetrocession> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerRetrocession> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerRetrocession> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerRetrocession> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerRetrocession> findByBrokerRef(String brokerRef) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerRetrocession> findByStatusCode(String statusCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerRetrocession> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerRetrocession> findByPerilCode3(String perilCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerRetrocession> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerRetrocession> findByTreatyRef(String treatyRef) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerRetrocession> findByRetrocessionNo(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<BrokerRetrocession> findByRetrocessionNo2(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<BrokerRetrocession> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerRetrocession> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerRetrocession> findByCountryCode(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerRetrocession> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerRetrocession> findByLineCount3(int lineCount) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerRetrocession> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerRetrocession> findByStatusCode2(String statusCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerRetrocession> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerRetrocession> findByPerilCode4(String perilCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerRetrocession> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<BrokerRetrocession> findByLineCount4(int lineCount) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<BrokerRetrocession> findByPerilCode5(String perilCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerRetrocession> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerRetrocession> findByStatusCode3(String statusCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerRetrocession> findByPerilCode6(String perilCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerRetrocession> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerRetrocession> findByContactEmail(String contactEmail) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerRetrocession> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerRetrocession> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerRetrocession> findByCountryCode2(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerRetrocession> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerRetrocession> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerRetrocession> findByCountryCode3(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerRetrocession> findByCountryCode4(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerRetrocession> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerRetrocession> findByContactEmail2(String contactEmail) {
        String sql = "SELECT RETROCESSION_NO, BROKER_REF, SURVEYOR_REF, SUM_INSURED, CONTACT_EMAIL FROM ELW.BROKER_RETROCESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
