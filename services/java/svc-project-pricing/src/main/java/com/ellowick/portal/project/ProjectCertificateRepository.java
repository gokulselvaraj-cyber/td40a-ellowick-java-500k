/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectCertificateRepository - generated from the policy administration domain model; maintained by hand since 1994-01-18.
 */
package com.ellowick.portal.project;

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
 * Component that re-rates project certificate when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2017-04-19
 */
@Repository
public class ProjectCertificateRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectCertificate> MAPPER = (rs, row) -> {
        ProjectCertificate entity = new ProjectCertificate();
        entity.setCertificateNo(rs.getString("CERTIFICATE_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public ProjectCertificateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectCertificate> findByContainerCount(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectCertificate> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCertificate> findByPriority(int priority) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCertificate> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCertificate> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectCertificate> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectCertificate> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCertificate> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectCertificate> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectCertificate> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectCertificate> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectCertificate> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectCertificate> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectCertificate> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectCertificate> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectCertificate> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectCertificate> findByCountryCode(String countryCode) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCertificate> findByProjectRef(String projectRef) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCertificate> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectCertificate> findByCargoClass(String cargoClass) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCertificate> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCertificate> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectCertificate> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectCertificate> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectCertificate> findByCountryCode2(String countryCode) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCertificate> findByCargoClass3(String cargoClass) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCertificate> findByContainerCount2(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectCertificate> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectCertificate> findByCountryCode3(String countryCode) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCertificate> findByPriority2(int priority) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCertificate> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectCertificate> findByCertificateNo(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<ProjectCertificate> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<ProjectCertificate> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ProjectCertificate> findByContainerCount3(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectCertificate> findByProjectRef2(String projectRef) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectCertificate> findByCargoClass4(String cargoClass) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ProjectCertificate> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectCertificate> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ProjectCertificate> findByCertificateNo2(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<ProjectCertificate> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectCertificate> findByContainerCount4(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectCertificate> findByPriority3(int priority) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCertificate> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectCertificate> findByCountryCode4(String countryCode) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCertificate> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectCertificate> findByCountryCode5(String countryCode) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCertificate> findByCertificateNo3(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<ProjectCertificate> findBySettlementDate8(LocalDate settlementDate) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectCertificate> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectCertificate> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ProjectCertificate> findByPriority4(int priority) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectCertificate> findByCountryCode6(String countryCode) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectCertificate> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT CERTIFICATE_NO, PROJECT_REF, UPDATED_TS, PORT_OF_LOADING, PRIORITY FROM ELW.PROJECT_CERTIFICATE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

}
