/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineDeductibleRepository - generated from the policy administration domain model; maintained by hand since 1997-03-07.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves marine deductible once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2007-06-12
 */
@Repository
public class MarineDeductibleRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineDeductible> MAPPER = (rs, row) -> {
        MarineDeductible entity = new MarineDeductible();
        entity.setDeductibleNo(rs.getString("DEDUCTIBLE_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public MarineDeductibleRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineDeductible> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineDeductible> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineDeductible> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineDeductible> findByMarineRef(String marineRef) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDeductible> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineDeductible> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDeductible> findByPriority(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineDeductible> findByInsuredName(String insuredName) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineDeductible> findByPriority2(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineDeductible> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineDeductible> findByStatusCode(String statusCode) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineDeductible> findByDeductibleNo(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<MarineDeductible> findByInsuredName2(String insuredName) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineDeductible> findByMarineRef2(String marineRef) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDeductible> findByDeductibleNo2(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<MarineDeductible> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineDeductible> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarineDeductible> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineDeductible> findByPriority3(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineDeductible> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineDeductible> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineDeductible> findByLineCount(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineDeductible> findByMarineRef3(String marineRef) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDeductible> findByPriority4(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineDeductible> findByLineCount2(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineDeductible> findByMarineRef4(String marineRef) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDeductible> findByDeductibleNo3(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<MarineDeductible> findByInsuredName3(String insuredName) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineDeductible> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDeductible> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDeductible> findByMarineRef5(String marineRef) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDeductible> findByStatusCode2(String statusCode) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineDeductible> findByPriority5(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineDeductible> findByMarineRef6(String marineRef) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDeductible> findByLineCount3(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineDeductible> findByStatusCode3(String statusCode) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineDeductible> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineDeductible> findByDeductibleNo4(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<MarineDeductible> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineDeductible> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineDeductible> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineDeductible> findByStatusCode4(String statusCode) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineDeductible> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDeductible> findByCreatedBy(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineDeductible> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDeductible> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineDeductible> findByMarineRef7(String marineRef) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDeductible> findByInsuredName4(String insuredName) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineDeductible> findByPriority6(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineDeductible> findByStatusCode5(String statusCode) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineDeductible> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineDeductible> findByMarineRef8(String marineRef) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineDeductible> findByPriority7(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineDeductible> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDeductible> findByInsuredName5(String insuredName) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarineDeductible> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineDeductible> findByStatusCode6(String statusCode) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineDeductible> findByLineCount4(int lineCount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineDeductible> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineDeductible> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarineDeductible> findByPriority8(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineDeductible> findByPriority9(int priority) {
        String sql = "SELECT DEDUCTIBLE_NO, MARINE_REF, CREATED_BY, CREATED_TS, LINE_COUNT FROM ELW.MARINE_DEDUCTIBLE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
