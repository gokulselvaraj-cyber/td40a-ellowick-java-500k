/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshorePremiumRepository - generated from the policy administration domain model; maintained by hand since 2007-12-20.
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
 * Component that validates offshore premium so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2020-02-15
 */
@Repository
public class OffshorePremiumRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshorePremium> MAPPER = (rs, row) -> {
        OffshorePremium entity = new OffshorePremium();
        entity.setPremiumNo(rs.getString("PREMIUM_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public OffshorePremiumRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshorePremium> findByTreatyRef(String treatyRef) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshorePremium> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshorePremium> findByContactEmail(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshorePremium> findByStatusCode(String statusCode) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshorePremium> findByQuantity(int quantity) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshorePremium> findByStatusCode2(String statusCode) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshorePremium> findByStatusCode3(String statusCode) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshorePremium> findByCreatedBy(String createdBy) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshorePremium> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshorePremium> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshorePremium> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshorePremium> findByQuantity2(int quantity) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshorePremium> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePremium> findByCreatedBy2(String createdBy) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshorePremium> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshorePremium> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshorePremium> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshorePremium> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePremium> findByContactEmail2(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshorePremium> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshorePremium> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshorePremium> findByPremiumNo(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<OffshorePremium> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshorePremium> findByCreatedBy3(String createdBy) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshorePremium> findByPremiumNo2(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<OffshorePremium> findByBrokerRef(String brokerRef) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshorePremium> findByCreatedBy4(String createdBy) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshorePremium> findByCreatedBy5(String createdBy) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshorePremium> findByQuantity3(int quantity) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshorePremium> findByContactEmail3(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshorePremium> findByPremiumNo3(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<OffshorePremium> findByCreatedBy6(String createdBy) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshorePremium> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePremium> findByCreatedBy7(String createdBy) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshorePremium> findByContactEmail4(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshorePremium> findByCreatedBy8(String createdBy) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshorePremium> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshorePremium> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshorePremium> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshorePremium> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshorePremium> findByCreatedBy9(String createdBy) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshorePremium> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePremium> findByCreatedBy10(String createdBy) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshorePremium> findByContactEmail5(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshorePremium> findByContactEmail6(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshorePremium> findByQuantity4(int quantity) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshorePremium> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePremium> findByStatusCode4(String statusCode) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshorePremium> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshorePremium> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshorePremium> findByPremiumNo4(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<OffshorePremium> findByOffshoreRef6(String offshoreRef) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshorePremium> findByStatusCode5(String statusCode) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshorePremium> findByContactEmail7(String contactEmail) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshorePremium> findByPremiumNo5(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

    public List<OffshorePremium> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshorePremium> findByPremiumNo6(String premiumNo) {
        String sql = "SELECT PREMIUM_NO, OFFSHORE_REF, STATUS_CODE, CONTACT_EMAIL, BROKER_REF FROM ELW.OFFSHORE_PREMIUM WHERE PREMIUM_NO = ?";
        return jdbc.query(sql, MAPPER, premiumNo);
    }

}
