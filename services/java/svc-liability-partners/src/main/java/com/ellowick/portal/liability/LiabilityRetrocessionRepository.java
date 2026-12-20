/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityRetrocessionRepository - generated from the policy administration domain model; maintained by hand since 2022-12-23.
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
 * Component that reverses liability retrocession once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2008-03-28
 */
@Repository
public class LiabilityRetrocessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityRetrocession> MAPPER = (rs, row) -> {
        LiabilityRetrocession entity = new LiabilityRetrocession();
        entity.setRetrocessionNo(rs.getString("RETROCESSION_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public LiabilityRetrocessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityRetrocession> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityRetrocession> findByQuantity(int quantity) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityRetrocession> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityRetrocession> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityRetrocession> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityRetrocession> findByInsuredName(String insuredName) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityRetrocession> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityRetrocession> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityRetrocession> findByCreatedBy(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityRetrocession> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityRetrocession> findByCargoClass(String cargoClass) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityRetrocession> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityRetrocession> findByQuantity2(int quantity) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityRetrocession> findByContainerCount(int containerCount) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityRetrocession> findByRetrocessionNo(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<LiabilityRetrocession> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityRetrocession> findByQuantity3(int quantity) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityRetrocession> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityRetrocession> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityRetrocession> findByQuantity4(int quantity) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityRetrocession> findByContainerCount2(int containerCount) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityRetrocession> findByQuantity5(int quantity) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityRetrocession> findByContainerCount3(int containerCount) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityRetrocession> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityRetrocession> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityRetrocession> findByCargoClass2(String cargoClass) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityRetrocession> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityRetrocession> findByCreatedBy2(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityRetrocession> findByContainerCount4(int containerCount) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityRetrocession> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityRetrocession> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityRetrocession> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityRetrocession> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityRetrocession> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityRetrocession> findByCargoClass3(String cargoClass) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityRetrocession> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityRetrocession> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityRetrocession> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityRetrocession> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityRetrocession> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<LiabilityRetrocession> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityRetrocession> findByLienFlag8(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityRetrocession> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<LiabilityRetrocession> findByRetrocessionNo2(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<LiabilityRetrocession> findByInsuredName2(String insuredName) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityRetrocession> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityRetrocession> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityRetrocession> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityRetrocession> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityRetrocession> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityRetrocession> findByLienFlag9(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityRetrocession> findByCreatedBy3(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, LIABILITY_REF, CONTAINER_COUNT, SUM_INSURED, INSURED_NAME FROM ELW.LIABILITY_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
