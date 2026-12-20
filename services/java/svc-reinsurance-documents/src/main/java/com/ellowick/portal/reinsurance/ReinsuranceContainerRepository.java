/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceContainerRepository - generated from the policy administration domain model; maintained by hand since 1995-11-21.
 */
package com.ellowick.portal.reinsurance;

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
 * Component that screens reinsurance container for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2018-08-27
 */
@Repository
public class ReinsuranceContainerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceContainer> MAPPER = (rs, row) -> {
        ReinsuranceContainer entity = new ReinsuranceContainer();
        entity.setContainerNo(rs.getString("CONTAINER_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public ReinsuranceContainerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceContainer> findByCreatedBy(String createdBy) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceContainer> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceContainer> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceContainer> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceContainer> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceContainer> findByCreatedBy3(String createdBy) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceContainer> findByCreatedBy4(String createdBy) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceContainer> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ReinsuranceContainer> findByPerilCode(String perilCode) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceContainer> findByContainerNo(String containerNo) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<ReinsuranceContainer> findByContainerNo2(String containerNo) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<ReinsuranceContainer> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceContainer> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceContainer> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceContainer> findByPerilCode2(String perilCode) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceContainer> findByCreatedBy5(String createdBy) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceContainer> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceContainer> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ReinsuranceContainer> findByContainerNo3(String containerNo) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<ReinsuranceContainer> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceContainer> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceContainer> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceContainer> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceContainer> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceContainer> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceContainer> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceContainer> findByCargoClass(String cargoClass) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceContainer> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ReinsuranceContainer> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceContainer> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceContainer> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ReinsuranceContainer> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceContainer> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceContainer> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT CONTAINER_NO, REINSURANCE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, CREATED_TS FROM ELW.REINSURANCE_CONTAINER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

}
