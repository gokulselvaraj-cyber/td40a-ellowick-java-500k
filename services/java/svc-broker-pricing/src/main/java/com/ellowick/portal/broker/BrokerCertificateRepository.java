/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerCertificateRepository - generated from the policy administration domain model; maintained by hand since 2013-09-11.
 */
package com.ellowick.portal.broker;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses broker certificate when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2006-02-21
 */
@Repository
public class BrokerCertificateRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerCertificate> MAPPER = (rs, row) -> {
        BrokerCertificate entity = new BrokerCertificate();
        entity.setCertificateNo(rs.getString("CERTIFICATE_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public BrokerCertificateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerCertificate> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerCertificate> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCertificate> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerCertificate> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerCertificate> findByCertificateNo(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<BrokerCertificate> findByContactEmail(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerCertificate> findByPriority(int priority) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCertificate> findByCreatedBy(String createdBy) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerCertificate> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerCertificate> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerCertificate> findByPriority2(int priority) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCertificate> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerCertificate> findByRemarks(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCertificate> findByContainerCount(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerCertificate> findByRemarks2(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCertificate> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerCertificate> findByPriority3(int priority) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCertificate> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerCertificate> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerCertificate> findByRemarks3(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCertificate> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCertificate> findByPriority4(int priority) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCertificate> findByStatusCode(String statusCode) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerCertificate> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerCertificate> findByPriority5(int priority) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCertificate> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerCertificate> findByRemarks4(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCertificate> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerCertificate> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCertificate> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerCertificate> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerCertificate> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerCertificate> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerCertificate> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerCertificate> findByRemarks5(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCertificate> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerCertificate> findByContainerCount2(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<BrokerCertificate> findByRemarks6(String remarks) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerCertificate> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerCertificate> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<BrokerCertificate> findByCreatedBy3(String createdBy) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerCertificate> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<BrokerCertificate> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerCertificate> findByContactEmail5(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerCertificate> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<BrokerCertificate> findByContactEmail6(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerCertificate> findByContactEmail7(String contactEmail) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerCertificate> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerCertificate> findByStatusCode2(String statusCode) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<BrokerCertificate> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerCertificate> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<BrokerCertificate> findByPriority6(int priority) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<BrokerCertificate> findByCertificateNo2(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, BROKER_REF, CONTACT_EMAIL, REMARKS, EXPIRY_DATE FROM ELW.BROKER_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

}
