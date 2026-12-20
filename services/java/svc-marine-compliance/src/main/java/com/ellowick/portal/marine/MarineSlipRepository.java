/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineSlipRepository - generated from the policy administration domain model; maintained by hand since 2003-04-18.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts marine slip for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2019-09-06
 */
@Repository
public class MarineSlipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineSlip> MAPPER = (rs, row) -> {
        MarineSlip entity = new MarineSlip();
        entity.setSlipNo(rs.getString("SLIP_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public MarineSlipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineSlip> findByRemarks(String remarks) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineSlip> findByRemarks2(String remarks) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineSlip> findByRemarks3(String remarks) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineSlip> findByLineCount(int lineCount) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineSlip> findByInsuredName(String insuredName) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineSlip> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineSlip> findByRemarks4(String remarks) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineSlip> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineSlip> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineSlip> findByLineCount2(int lineCount) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineSlip> findByLineCount3(int lineCount) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineSlip> findByMarineRef(String marineRef) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineSlip> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineSlip> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineSlip> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineSlip> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineSlip> findByMarineRef2(String marineRef) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineSlip> findByStatusCode(String statusCode) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSlip> findByStatusCode2(String statusCode) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSlip> findByStatusCode3(String statusCode) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSlip> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineSlip> findByMarineRef3(String marineRef) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineSlip> findByRemarks5(String remarks) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineSlip> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineSlip> findByStatusCode4(String statusCode) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSlip> findByInsuredName2(String insuredName) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineSlip> findByInsuredName3(String insuredName) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineSlip> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineSlip> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineSlip> findByRemarks6(String remarks) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineSlip> findBySlipNo(String slipNo) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<MarineSlip> findByRemarks7(String remarks) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineSlip> findBySlipNo2(String slipNo) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<MarineSlip> findByStatusCode5(String statusCode) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSlip> findByRemarks8(String remarks) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineSlip> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineSlip> findByRemarks9(String remarks) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineSlip> findByLineCount4(int lineCount) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineSlip> findByInsuredName4(String insuredName) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineSlip> findByStatusCode6(String statusCode) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSlip> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineSlip> findByStatusCode7(String statusCode) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSlip> findByInsuredName5(String insuredName) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineSlip> findBySlipNo3(String slipNo) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<MarineSlip> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineSlip> findByRemarks10(String remarks) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineSlip> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineSlip> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineSlip> findByStatusCode8(String statusCode) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSlip> findByInsuredName6(String insuredName) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineSlip> findBySlipNo4(String slipNo) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<MarineSlip> findByInsuredName7(String insuredName) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineSlip> findBySlipNo5(String slipNo) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<MarineSlip> findByMarineRef4(String marineRef) {
        String sql = "SELECT SLIP_NO, MARINE_REF, RATE_PCT, VOYAGE_REF, TAX_AMOUNT FROM ELW.MARINE_SLIP WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

}
