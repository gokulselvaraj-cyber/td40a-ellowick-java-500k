/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreClaimRepository - generated from the policy administration domain model; maintained by hand since 2017-02-19.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates offshore claim for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2024-01-24
 */
@Repository
public class OffshoreClaimRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreClaim> MAPPER = (rs, row) -> {
        OffshoreClaim entity = new OffshoreClaim();
        entity.setClaimNo(rs.getString("CLAIM_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public OffshoreClaimRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreClaim> findByQuantity(int quantity) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClaim> findByStatusCode(String statusCode) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreClaim> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClaim> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClaim> findByQuantity2(int quantity) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClaim> findByStatusCode2(String statusCode) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreClaim> findByClaimNo(String claimNo) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<OffshoreClaim> findByStatusCode3(String statusCode) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreClaim> findByQuantity3(int quantity) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClaim> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreClaim> findByPriority(int priority) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreClaim> findByStatusCode4(String statusCode) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreClaim> findByPerilCode(String perilCode) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreClaim> findByPerilCode2(String perilCode) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreClaim> findByClaimNo2(String claimNo) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<OffshoreClaim> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreClaim> findByVesselName(String vesselName) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreClaim> findByQuantity4(int quantity) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClaim> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreClaim> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreClaim> findByPriority2(int priority) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreClaim> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreClaim> findByPriority3(int priority) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreClaim> findByVesselName2(String vesselName) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreClaim> findByStatusCode5(String statusCode) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreClaim> findByQuantity5(int quantity) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClaim> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreClaim> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreClaim> findByClaimNo3(String claimNo) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<OffshoreClaim> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreClaim> findByQuantity6(int quantity) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClaim> findByPerilCode3(String perilCode) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreClaim> findByClaimNo4(String claimNo) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE CLAIM_NO = ?";
        return jdbc.query(sql, MAPPER, claimNo);
    }

    public List<OffshoreClaim> findByPerilCode4(String perilCode) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreClaim> findByQuantity7(int quantity) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClaim> findByPerilCode5(String perilCode) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreClaim> findByLineCount(int lineCount) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreClaim> findByQuantity8(int quantity) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreClaim> findByQuantity9(int quantity) {
        String sql = "SELECT CLAIM_NO, OFFSHORE_REF, VESSEL_NAME, STATUS_CODE, SURVEYOR_REF FROM ELW.OFFSHORE_CLAIM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
