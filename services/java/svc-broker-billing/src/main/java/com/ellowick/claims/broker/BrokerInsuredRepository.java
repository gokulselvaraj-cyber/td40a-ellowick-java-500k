/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * BrokerInsuredRepository - generated from the policy administration domain model; maintained by hand since 2025-04-11.
 */
package com.ellowick.claims.broker;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts broker insured before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2010-05-22
 */
@Repository
public class BrokerInsuredRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<BrokerInsured> MAPPER = (rs, row) -> {
        BrokerInsured entity = new BrokerInsured();
        entity.setInsuredNo(rs.getString("INSURED_NO"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        return entity;
    };

    public BrokerInsuredRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<BrokerInsured> findByRemarks(String remarks) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerInsured> findByContactEmail(String contactEmail) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerInsured> findByBrokerRef(String brokerRef) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerInsured> findByRemarks2(String remarks) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerInsured> findByInsuredNo(String insuredNo) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<BrokerInsured> findByInsuredNo2(String insuredNo) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE INSURED_NO = ?";
        return jdbc.query(sql, MAPPER, insuredNo);
    }

    public List<BrokerInsured> findByVoyageRef(String voyageRef) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerInsured> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<BrokerInsured> findByCreatedBy(String createdBy) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerInsured> findByCountryCode(String countryCode) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<BrokerInsured> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<BrokerInsured> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<BrokerInsured> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerInsured> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerInsured> findByCreatedBy2(String createdBy) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<BrokerInsured> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<BrokerInsured> findByRemarks3(String remarks) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerInsured> findByInsuredName(String insuredName) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<BrokerInsured> findByContactEmail2(String contactEmail) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<BrokerInsured> findByRemarks4(String remarks) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<BrokerInsured> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<BrokerInsured> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT INSURED_NO, BROKER_REF, APPROVED_FLAG, VOYAGE_REF, REMARKS FROM ELW.BROKER_INSURED WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

}
