/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityCessionRepository - generated from the policy administration domain model; maintained by hand since 2015-07-20.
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
 * Component that approves liability cession so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2007-07-09
 */
@Repository
public class LiabilityCessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityCession> MAPPER = (rs, row) -> {
        LiabilityCession entity = new LiabilityCession();
        entity.setCessionNo(rs.getString("CESSION_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public LiabilityCessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityCession> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityCession> findByContactEmail(String contactEmail) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCession> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCession> findByPriority(int priority) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCession> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCession> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityCession> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityCession> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityCession> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityCession> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCession> findByBrokerRef(String brokerRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCession> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCession> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCession> findByCessionNo(String cessionNo) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<LiabilityCession> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCession> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCession> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityCession> findByPriority2(int priority) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityCession> findByCessionNo2(String cessionNo) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<LiabilityCession> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCession> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCession> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityCession> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityCession> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCession> findByContactEmail5(String contactEmail) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCession> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCession> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCession> findByLiabilityRef6(String liabilityRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCession> findByCessionNo3(String cessionNo) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<LiabilityCession> findByLiabilityRef7(String liabilityRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityCession> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityCession> findByCessionNo4(String cessionNo) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<LiabilityCession> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityCession> findByContactEmail6(String contactEmail) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityCession> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityCession> findByCessionNo5(String cessionNo) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<LiabilityCession> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityCession> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityCession> findByCessionNo6(String cessionNo) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<LiabilityCession> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityCession> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityCession> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT CESSION_NO, LIABILITY_REF, PRIORITY, BROKER_REF, CONTACT_EMAIL FROM ELW.LIABILITY_CESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

}
