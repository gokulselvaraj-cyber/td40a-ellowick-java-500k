/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitRenewalRepository - generated from the policy administration domain model; maintained by hand since 2007-03-20.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens transit renewal when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2016-05-10
 */
@Repository
public class TransitRenewalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitRenewal> MAPPER = (rs, row) -> {
        TransitRenewal entity = new TransitRenewal();
        entity.setRenewalNo(rs.getString("RENEWAL_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public TransitRenewalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitRenewal> findByContactEmail(String contactEmail) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitRenewal> findByLineCount(int lineCount) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<TransitRenewal> findByStatusCode(String statusCode) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitRenewal> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitRenewal> findByLineCount2(int lineCount) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<TransitRenewal> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitRenewal> findByStatusCode2(String statusCode) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitRenewal> findByRenewalNo(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<TransitRenewal> findByTransitRef(String transitRef) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitRenewal> findByStatusCode3(String statusCode) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitRenewal> findByContactEmail2(String contactEmail) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitRenewal> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitRenewal> findByTransitRef2(String transitRef) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitRenewal> findByTransitRef3(String transitRef) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitRenewal> findByRenewalNo2(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<TransitRenewal> findByStatusCode4(String statusCode) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitRenewal> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitRenewal> findByTransitRef4(String transitRef) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitRenewal> findByStatusCode5(String statusCode) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitRenewal> findByLineCount3(int lineCount) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<TransitRenewal> findByContactEmail3(String contactEmail) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitRenewal> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitRenewal> findByStatusCode6(String statusCode) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitRenewal> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitRenewal> findByContactEmail4(String contactEmail) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitRenewal> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitRenewal> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitRenewal> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitRenewal> findByStatusCode7(String statusCode) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitRenewal> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitRenewal> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitRenewal> findByStatusCode8(String statusCode) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitRenewal> findByStatusCode9(String statusCode) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitRenewal> findByRenewalNo3(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<TransitRenewal> findByContactEmail5(String contactEmail) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitRenewal> findByLineCount4(int lineCount) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<TransitRenewal> findByStatusCode10(String statusCode) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitRenewal> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitRenewal> findByContactEmail6(String contactEmail) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitRenewal> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitRenewal> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitRenewal> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitRenewal> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitRenewal> findByRenewalNo4(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, TRANSIT_REF, SURVEYOR_REF, APPROVED_FLAG, STATUS_CODE FROM ELW.TRANSIT_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

}
