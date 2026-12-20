/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityAuditRepository - generated from the policy administration domain model; maintained by hand since 2008-06-01.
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
 * Component that flags liability audit ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2004-09-14
 */
@Repository
public class LiabilityAuditRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityAudit> MAPPER = (rs, row) -> {
        LiabilityAudit entity = new LiabilityAudit();
        entity.setAuditNo(rs.getString("AUDIT_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        return entity;
    };

    public LiabilityAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityAudit> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAudit> findByCountryCode(String countryCode) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityAudit> findByCargoClass(String cargoClass) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityAudit> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityAudit> findByContactEmail(String contactEmail) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityAudit> findByTreatyRef(String treatyRef) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityAudit> findByCountryCode2(String countryCode) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityAudit> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAudit> findByCountryCode3(String countryCode) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityAudit> findByCountryCode4(String countryCode) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityAudit> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAudit> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityAudit> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityAudit> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAudit> findByCountryCode5(String countryCode) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityAudit> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityAudit> findByContactEmail2(String contactEmail) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityAudit> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<LiabilityAudit> findByAuditNo(String auditNo) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<LiabilityAudit> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityAudit> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityAudit> findByCargoClass2(String cargoClass) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityAudit> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityAudit> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAudit> findByAuditNo2(String auditNo) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<LiabilityAudit> findByCountryCode6(String countryCode) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityAudit> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityAudit> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<LiabilityAudit> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT AUDIT_NO, LIABILITY_REF, CARGO_CLASS, TREATY_REF, EXPIRY_DATE FROM ELW.LIABILITY_AUDIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

}
