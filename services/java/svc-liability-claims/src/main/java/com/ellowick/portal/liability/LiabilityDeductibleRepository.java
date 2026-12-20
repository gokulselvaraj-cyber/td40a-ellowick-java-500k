/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityDeductibleRepository - generated from the policy administration domain model; maintained by hand since 2008-07-28.
 */
package com.ellowick.portal.liability;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates liability deductible ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2014-11-26
 */
@Repository
public class LiabilityDeductibleRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityDeductible> MAPPER = (rs, row) -> {
        LiabilityDeductible entity = new LiabilityDeductible();
        entity.setDeductibleNo(rs.getString("DEDUCTIBLE_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public LiabilityDeductibleRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityDeductible> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityDeductible> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityDeductible> findByCountryCode(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityDeductible> findByContainerCount(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityDeductible> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityDeductible> findByCountryCode2(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityDeductible> findByDeductibleNo(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<LiabilityDeductible> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityDeductible> findByContainerCount2(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityDeductible> findByCountryCode3(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityDeductible> findByPerilCode(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityDeductible> findByCountryCode4(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityDeductible> findByDeductibleNo2(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<LiabilityDeductible> findByCreatedBy(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityDeductible> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityDeductible> findByContainerCount3(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityDeductible> findByPerilCode2(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityDeductible> findByContainerCount4(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityDeductible> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityDeductible> findByStatusCode(String statusCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityDeductible> findByContainerCount5(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityDeductible> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityDeductible> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityDeductible> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityDeductible> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityDeductible> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityDeductible> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityDeductible> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityDeductible> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityDeductible> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityDeductible> findByStatusCode2(String statusCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityDeductible> findByRemarks(String remarks) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityDeductible> findByPerilCode3(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityDeductible> findByRemarks2(String remarks) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityDeductible> findByContainerCount6(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityDeductible> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityDeductible> findByDeductibleNo3(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<LiabilityDeductible> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityDeductible> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityDeductible> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityDeductible> findByRemarks3(String remarks) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityDeductible> findByPerilCode4(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityDeductible> findByContainerCount7(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityDeductible> findByDeductibleNo4(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<LiabilityDeductible> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityDeductible> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityDeductible> findByContainerCount8(int containerCount) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityDeductible> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<LiabilityDeductible> findByPerilCode5(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityDeductible> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityDeductible> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityDeductible> findByDeductibleNo5(String deductibleNo) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE DEDUCTIBLE_NO = ?";
        return jdbc.query(sql, MAPPER, deductibleNo);
    }

    public List<LiabilityDeductible> findByPerilCode6(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityDeductible> findByCreatedBy2(String createdBy) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityDeductible> findByCountryCode5(String countryCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityDeductible> findByPerilCode7(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityDeductible> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityDeductible> findByPerilCode8(String perilCode) {
        String sql = "SELECT DEDUCTIBLE_NO, LIABILITY_REF, SUM_INSURED, SETTLEMENT_DATE, CONTAINER_COUNT FROM ELW.LIABILITY_DEDUCTIBLE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
