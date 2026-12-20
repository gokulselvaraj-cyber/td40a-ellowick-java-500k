/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityClauseRepository - generated from the policy administration domain model; maintained by hand since 2006-06-25.
 */
package com.ellowick.claims.liability;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts liability clause for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2024-05-18
 */
@Repository
public class LiabilityClauseRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityClause> MAPPER = (rs, row) -> {
        LiabilityClause entity = new LiabilityClause();
        entity.setClauseNo(rs.getString("CLAUSE_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public LiabilityClauseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityClause> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityClause> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityClause> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityClause> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityClause> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityClause> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findByInsuredName(String insuredName) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityClause> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClause> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityClause> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClause> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityClause> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityClause> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityClause> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityClause> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityClause> findByStatusCode(String statusCode) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityClause> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityClause> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityClause> findByRatePct8(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClause> findByInsuredName2(String insuredName) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityClause> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClause> findByStatusCode2(String statusCode) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityClause> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<LiabilityClause> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClause> findByRatePct9(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findByStatusCode3(String statusCode) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityClause> findByInsuredName3(String insuredName) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityClause> findByRatePct10(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityClause> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityClause> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<LiabilityClause> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityClause> findByClauseNo(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<LiabilityClause> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityClause> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityClause> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityClause> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityClause> findByLiabilityRef6(String liabilityRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClause> findByClauseNo2(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<LiabilityClause> findByRatePct11(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityClause> findByLiabilityRef7(String liabilityRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClause> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityClause> findByRatePct12(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findBySumInsured8(BigDecimal sumInsured) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityClause> findByTreatyRef8(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityClause> findByInsuredName4(String insuredName) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityClause> findByLiabilityRef8(String liabilityRef) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityClause> findByClauseNo3(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<LiabilityClause> findByRatePct13(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findBySumInsured9(BigDecimal sumInsured) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<LiabilityClause> findByRatePct14(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findByRatePct15(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityClause> findByStatusCode4(String statusCode) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityClause> findByRatePct16(BigDecimal ratePct) {
        String sql = "SELECT CLAUSE_NO, LIABILITY_REF, SUM_INSURED, TREATY_REF, RESERVE_AMOUNT FROM ELW.LIABILITY_CLAUSE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

}
