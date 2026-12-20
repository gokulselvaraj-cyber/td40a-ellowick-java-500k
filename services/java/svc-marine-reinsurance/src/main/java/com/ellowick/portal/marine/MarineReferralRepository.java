/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineReferralRepository - generated from the policy administration domain model; maintained by hand since 2005-08-17.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates marine referral so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2020-04-22
 */
@Repository
public class MarineReferralRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineReferral> MAPPER = (rs, row) -> {
        MarineReferral entity = new MarineReferral();
        entity.setReferralNo(rs.getString("REFERRAL_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public MarineReferralRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineReferral> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT REFERRAL_NO, MARINE_REF, TREATY_REF, RATE_PCT, LIEN_FLAG FROM ELW.MARINE_REFERRAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineReferral> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT REFERRAL_NO, MARINE_REF, TREATY_REF, RATE_PCT, LIEN_FLAG FROM ELW.MARINE_REFERRAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineReferral> findByReferralNo(String referralNo) {
        String sql = "SELECT REFERRAL_NO, MARINE_REF, TREATY_REF, RATE_PCT, LIEN_FLAG FROM ELW.MARINE_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<MarineReferral> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT REFERRAL_NO, MARINE_REF, TREATY_REF, RATE_PCT, LIEN_FLAG FROM ELW.MARINE_REFERRAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineReferral> findByReferralNo2(String referralNo) {
        String sql = "SELECT REFERRAL_NO, MARINE_REF, TREATY_REF, RATE_PCT, LIEN_FLAG FROM ELW.MARINE_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<MarineReferral> findByMarineRef(String marineRef) {
        String sql = "SELECT REFERRAL_NO, MARINE_REF, TREATY_REF, RATE_PCT, LIEN_FLAG FROM ELW.MARINE_REFERRAL WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineReferral> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT REFERRAL_NO, MARINE_REF, TREATY_REF, RATE_PCT, LIEN_FLAG FROM ELW.MARINE_REFERRAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineReferral> findByReferralNo3(String referralNo) {
        String sql = "SELECT REFERRAL_NO, MARINE_REF, TREATY_REF, RATE_PCT, LIEN_FLAG FROM ELW.MARINE_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<MarineReferral> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT REFERRAL_NO, MARINE_REF, TREATY_REF, RATE_PCT, LIEN_FLAG FROM ELW.MARINE_REFERRAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineReferral> findByReferralNo4(String referralNo) {
        String sql = "SELECT REFERRAL_NO, MARINE_REF, TREATY_REF, RATE_PCT, LIEN_FLAG FROM ELW.MARINE_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<MarineReferral> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT REFERRAL_NO, MARINE_REF, TREATY_REF, RATE_PCT, LIEN_FLAG FROM ELW.MARINE_REFERRAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineReferral> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT REFERRAL_NO, MARINE_REF, TREATY_REF, RATE_PCT, LIEN_FLAG FROM ELW.MARINE_REFERRAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

}
