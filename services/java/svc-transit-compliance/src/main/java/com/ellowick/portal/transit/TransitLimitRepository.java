/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitLimitRepository - generated from the policy administration domain model; maintained by hand since 2012-03-13.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on transit limit ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2023-06-09
 */
@Repository
public class TransitLimitRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitLimit> MAPPER = (rs, row) -> {
        TransitLimit entity = new TransitLimit();
        entity.setLimitNo(rs.getString("LIMIT_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public TransitLimitRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitLimit> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT LIMIT_NO, TRANSIT_REF, SETTLEMENT_DATE, SUM_INSURED, TREATY_REF FROM ELW.TRANSIT_LIMIT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitLimit> findByLimitNo(String limitNo) {
        String sql = "SELECT LIMIT_NO, TRANSIT_REF, SETTLEMENT_DATE, SUM_INSURED, TREATY_REF FROM ELW.TRANSIT_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<TransitLimit> findByStatusCode(String statusCode) {
        String sql = "SELECT LIMIT_NO, TRANSIT_REF, SETTLEMENT_DATE, SUM_INSURED, TREATY_REF FROM ELW.TRANSIT_LIMIT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitLimit> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT LIMIT_NO, TRANSIT_REF, SETTLEMENT_DATE, SUM_INSURED, TREATY_REF FROM ELW.TRANSIT_LIMIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitLimit> findByInsuredName(String insuredName) {
        String sql = "SELECT LIMIT_NO, TRANSIT_REF, SETTLEMENT_DATE, SUM_INSURED, TREATY_REF FROM ELW.TRANSIT_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitLimit> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT LIMIT_NO, TRANSIT_REF, SETTLEMENT_DATE, SUM_INSURED, TREATY_REF FROM ELW.TRANSIT_LIMIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitLimit> findByQuantity(int quantity) {
        String sql = "SELECT LIMIT_NO, TRANSIT_REF, SETTLEMENT_DATE, SUM_INSURED, TREATY_REF FROM ELW.TRANSIT_LIMIT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitLimit> findByStatusCode2(String statusCode) {
        String sql = "SELECT LIMIT_NO, TRANSIT_REF, SETTLEMENT_DATE, SUM_INSURED, TREATY_REF FROM ELW.TRANSIT_LIMIT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitLimit> findByVoyageRef(String voyageRef) {
        String sql = "SELECT LIMIT_NO, TRANSIT_REF, SETTLEMENT_DATE, SUM_INSURED, TREATY_REF FROM ELW.TRANSIT_LIMIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitLimit> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT LIMIT_NO, TRANSIT_REF, SETTLEMENT_DATE, SUM_INSURED, TREATY_REF FROM ELW.TRANSIT_LIMIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitLimit> findByContactEmail(String contactEmail) {
        String sql = "SELECT LIMIT_NO, TRANSIT_REF, SETTLEMENT_DATE, SUM_INSURED, TREATY_REF FROM ELW.TRANSIT_LIMIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitLimit> findByContactEmail2(String contactEmail) {
        String sql = "SELECT LIMIT_NO, TRANSIT_REF, SETTLEMENT_DATE, SUM_INSURED, TREATY_REF FROM ELW.TRANSIT_LIMIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
