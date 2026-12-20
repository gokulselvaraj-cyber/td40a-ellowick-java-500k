/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityReserveRepository - generated from the policy administration domain model; maintained by hand since 2002-01-19.
 */
package com.ellowick.portal.liability;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts liability reserve before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2024-08-06
 */
@Repository
public class LiabilityReserveRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityReserve> MAPPER = (rs, row) -> {
        LiabilityReserve entity = new LiabilityReserve();
        entity.setReserveNo(rs.getString("RESERVE_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public LiabilityReserveRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityReserve> findByCargoClass(String cargoClass) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityReserve> findByPerilCode(String perilCode) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReserve> findByPerilCode2(String perilCode) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReserve> findByPerilCode3(String perilCode) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReserve> findByCargoClass2(String cargoClass) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityReserve> findByPerilCode4(String perilCode) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReserve> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityReserve> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReserve> findByPerilCode5(String perilCode) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReserve> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityReserve> findByRemarks(String remarks) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityReserve> findByRemarks2(String remarks) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityReserve> findByPerilCode6(String perilCode) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReserve> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityReserve> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReserve> findByRemarks3(String remarks) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityReserve> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityReserve> findByReserveNo(String reserveNo) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<LiabilityReserve> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReserve> findByRemarks4(String remarks) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityReserve> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReserve> findByRemarks5(String remarks) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityReserve> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityReserve> findByRemarks6(String remarks) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityReserve> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReserve> findByPerilCode7(String perilCode) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReserve> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityReserve> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityReserve> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityReserve> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityReserve> findByReserveNo2(String reserveNo) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<LiabilityReserve> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityReserve> findByPerilCode8(String perilCode) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReserve> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityReserve> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityReserve> findByLiabilityRef6(String liabilityRef) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityReserve> findByPerilCode9(String perilCode) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReserve> findByReserveNo3(String reserveNo) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<LiabilityReserve> findByReserveNo4(String reserveNo) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<LiabilityReserve> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityReserve> findByPerilCode10(String perilCode) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReserve> findByReserveNo5(String reserveNo) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

    public List<LiabilityReserve> findByCargoClass3(String cargoClass) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityReserve> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityReserve> findByPerilCode11(String perilCode) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityReserve> findByRemarks7(String remarks) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityReserve> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityReserve> findByRemarks8(String remarks) {
        String sql = "SELECT RESERVE_NO, LIABILITY_REF, NET_AMOUNT, REMARKS, GROSS_AMOUNT FROM ELW.LIABILITY_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
