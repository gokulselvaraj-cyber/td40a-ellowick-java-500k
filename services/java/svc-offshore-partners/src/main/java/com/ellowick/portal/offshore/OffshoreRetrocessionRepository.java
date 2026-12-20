/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreRetrocessionRepository - generated from the policy administration domain model; maintained by hand since 2025-02-17.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates offshore retrocession for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 1997-03-04
 */
@Repository
public class OffshoreRetrocessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreRetrocession> MAPPER = (rs, row) -> {
        OffshoreRetrocession entity = new OffshoreRetrocession();
        entity.setRetrocessionNo(rs.getString("RETROCESSION_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public OffshoreRetrocessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreRetrocession> findByStatusCode(String statusCode) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreRetrocession> findByPriority(int priority) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRetrocession> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreRetrocession> findByCountryCode(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreRetrocession> findByPriority2(int priority) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRetrocession> findByCountryCode2(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreRetrocession> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreRetrocession> findByStatusCode2(String statusCode) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreRetrocession> findByPriority3(int priority) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRetrocession> findByQuantity(int quantity) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreRetrocession> findByPriority4(int priority) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRetrocession> findByPriority5(int priority) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRetrocession> findByPriority6(int priority) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRetrocession> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreRetrocession> findByBrokerRef(String brokerRef) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreRetrocession> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreRetrocession> findByCountryCode3(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreRetrocession> findByPriority7(int priority) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRetrocession> findByCountryCode4(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreRetrocession> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreRetrocession> findByPriority8(int priority) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRetrocession> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreRetrocession> findByPriority9(int priority) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRetrocession> findByPriority10(int priority) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreRetrocession> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreRetrocession> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreRetrocession> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreRetrocession> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreRetrocession> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreRetrocession> findByRetrocessionNo(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<OffshoreRetrocession> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreRetrocession> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreRetrocession> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreRetrocession> findByStatusCode3(String statusCode) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreRetrocession> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreRetrocession> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreRetrocession> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreRetrocession> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreRetrocession> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreRetrocession> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, OFFSHORE_REF, LIEN_FLAG, APPROVED_FLAG, QUANTITY FROM ELW.OFFSHORE_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

}
