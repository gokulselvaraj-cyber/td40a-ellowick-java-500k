/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullCommissionRepository - generated from the policy administration domain model; maintained by hand since 1999-05-03.
 */
package com.ellowick.claims.hull;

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
 * Component that re-rates hull commission for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2019-08-09
 */
@Repository
public class HullCommissionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullCommission> MAPPER = (rs, row) -> {
        HullCommission entity = new HullCommission();
        entity.setCommissionNo(rs.getString("COMMISSION_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public HullCommissionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullCommission> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullCommission> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullCommission> findByCargoClass(String cargoClass) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullCommission> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullCommission> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullCommission> findByStatusCode(String statusCode) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullCommission> findByHullRef(String hullRef) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCommission> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullCommission> findByCommissionNo(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<HullCommission> findByStatusCode2(String statusCode) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullCommission> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullCommission> findByStatusCode3(String statusCode) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullCommission> findByCargoClass2(String cargoClass) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullCommission> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullCommission> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullCommission> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullCommission> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullCommission> findByHullRef2(String hullRef) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCommission> findByHullRef3(String hullRef) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCommission> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullCommission> findByStatusCode4(String statusCode) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullCommission> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullCommission> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullCommission> findByCommissionNo2(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<HullCommission> findByStatusCode5(String statusCode) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullCommission> findByCommissionNo3(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<HullCommission> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullCommission> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullCommission> findByHullRef4(String hullRef) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCommission> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullCommission> findByContainerCount(int containerCount) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullCommission> findByHullRef5(String hullRef) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCommission> findByContainerCount2(int containerCount) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullCommission> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullCommission> findByLineCount(int lineCount) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullCommission> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullCommission> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT COMMISSION_NO, HULL_REF, LIEN_FLAG, CONTAINER_COUNT, LINE_COUNT FROM ELW.HULL_COMMISSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
