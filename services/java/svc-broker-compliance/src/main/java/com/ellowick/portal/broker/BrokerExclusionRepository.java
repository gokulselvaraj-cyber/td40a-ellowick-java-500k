/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerExclusionRepository - generated from the policy administration domain model; maintained by hand since 2014-09-08.
 */
package com.ellowick.portal.broker;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads broker exclusion when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2020-10-25
 */
@Repository
public class BrokerExclusionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerExclusion> MAPPER = (rs, row) -> {
        BrokerExclusion entity = new BrokerExclusion();
        entity.setExclusionNo(rs.getString("EXCLUSION_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public BrokerExclusionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerExclusion> findByPerilCode(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerExclusion> findByBrokerRef(String brokerRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExclusion> findByPerilCode2(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerExclusion> findByContactEmail(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerExclusion> findByPerilCode3(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerExclusion> findByExclusionNo(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<BrokerExclusion> findByExclusionNo2(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<BrokerExclusion> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerExclusion> findByContactEmail2(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerExclusion> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExclusion> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExclusion> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<BrokerExclusion> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerExclusion> findByContactEmail3(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerExclusion> findByContactEmail4(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerExclusion> findByExclusionNo3(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<BrokerExclusion> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExclusion> findByTreatyRef(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerExclusion> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerExclusion> findByRemarks(String remarks) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerExclusion> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExclusion> findByExclusionNo4(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<BrokerExclusion> findByRemarks2(String remarks) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerExclusion> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerExclusion> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerExclusion> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExclusion> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerExclusion> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<BrokerExclusion> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExclusion> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerExclusion> findByRemarks3(String remarks) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerExclusion> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<BrokerExclusion> findByPerilCode4(String perilCode) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<BrokerExclusion> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerExclusion> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<BrokerExclusion> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<BrokerExclusion> findByContactEmail5(String contactEmail) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerExclusion> findByExclusionNo5(String exclusionNo) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE EXCLUSION_NO = ?";
        return jdbc.query(sql, MAPPER, exclusionNo);
    }

    public List<BrokerExclusion> findByBrokerRef8(String brokerRef) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerExclusion> findByRemarks4(String remarks) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerExclusion> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT EXCLUSION_NO, BROKER_REF, CONTACT_EMAIL, CURRENCY_CODE, UPDATED_TS FROM ELW.BROKER_EXCLUSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

}
