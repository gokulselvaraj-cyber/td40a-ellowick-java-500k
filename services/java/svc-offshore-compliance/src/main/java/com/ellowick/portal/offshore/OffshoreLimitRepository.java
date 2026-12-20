/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreLimitRepository - generated from the policy administration domain model; maintained by hand since 2021-01-23.
 */
package com.ellowick.portal.offshore;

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
 * Component that approves offshore limit ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2010-03-12
 */
@Repository
public class OffshoreLimitRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreLimit> MAPPER = (rs, row) -> {
        OffshoreLimit entity = new OffshoreLimit();
        entity.setLimitNo(rs.getString("LIMIT_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public OffshoreLimitRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreLimit> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreLimit> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLimit> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLimit> findByCountryCode(String countryCode) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreLimit> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLimit> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLimit> findByLimitNo(String limitNo) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<OffshoreLimit> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLimit> findByPerilCode(String perilCode) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreLimit> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreLimit> findByContactEmail(String contactEmail) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreLimit> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreLimit> findByPerilCode2(String perilCode) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreLimit> findByPerilCode3(String perilCode) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreLimit> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLimit> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreLimit> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreLimit> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLimit> findByCountryCode2(String countryCode) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreLimit> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreLimit> findByCountryCode3(String countryCode) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreLimit> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLimit> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLimit> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLimit> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreLimit> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLimit> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLimit> findByLimitNo2(String limitNo) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<OffshoreLimit> findByContactEmail2(String contactEmail) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreLimit> findByOffshoreRef6(String offshoreRef) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLimit> findByOffshoreRef7(String offshoreRef) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLimit> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreLimit> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreLimit> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreLimit> findByOffshoreRef8(String offshoreRef) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreLimit> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreLimit> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreLimit> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreLimit> findByCountryCode4(String countryCode) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreLimit> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreLimit> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreLimit> findByPerilCode4(String perilCode) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreLimit> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT LIMIT_NO, OFFSHORE_REF, EFFECTIVE_DATE, COUNTRY_CODE, APPROVED_FLAG FROM ELW.OFFSHORE_LIMIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
