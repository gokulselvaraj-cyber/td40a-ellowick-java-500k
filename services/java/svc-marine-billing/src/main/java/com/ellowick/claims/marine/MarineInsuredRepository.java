/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineInsuredRepository - generated from the policy administration domain model; maintained by hand since 2021-05-07.
 */
package com.ellowick.claims.marine;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on marine insured so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2007-03-24
 */
@Repository
public class MarineInsuredRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineInsured> MAPPER = (rs, row) -> {
        MarineInsured entity = new MarineInsured();
        entity.setInsuredNo(rs.getString("INSURED_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        return entity;
    };

    public MarineInsuredRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineInsured> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInsured> findByContactEmail(String contactEmail) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineInsured> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineInsured> findByRemarks(String remarks) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineInsured> findByMarineRef(String marineRef) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineInsured> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineInsured> findByInsuredNo(String insuredNo) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<MarineInsured> findByRemarks2(String remarks) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineInsured> findByTreatyRef(String treatyRef) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineInsured> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineInsured> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<MarineInsured> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineInsured> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineInsured> findByRemarks3(String remarks) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineInsured> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineInsured> findByInsuredNo2(String insuredNo) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<MarineInsured> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineInsured> findByInsuredNo3(String insuredNo) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<MarineInsured> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineInsured> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineInsured> findByContainerCount(int containerCount) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineInsured> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineInsured> findByContactEmail2(String contactEmail) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineInsured> findByMarineRef2(String marineRef) {
        String sql = "SELECT INSURED_NO, MARINE_REF, REMARKS, CONTACT_EMAIL, RATE_PCT FROM ELW.MARINE_INSURED WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

}
