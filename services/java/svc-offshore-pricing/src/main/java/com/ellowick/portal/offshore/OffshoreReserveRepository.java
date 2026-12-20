/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreReserveRepository - generated from the policy administration domain model; maintained by hand since 2001-04-22.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates offshore reserve for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2001-10-03
 */
@Repository
public class OffshoreReserveRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreReserve> MAPPER = (rs, row) -> {
        OffshoreReserve entity = new OffshoreReserve();
        entity.setReserveNo(rs.getString("RESERVE_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public OffshoreReserveRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreReserve> findByQuantity(int quantity) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreReserve> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreReserve> findByRemarks(String remarks) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreReserve> findByQuantity2(int quantity) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreReserve> findByCargoClass(String cargoClass) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreReserve> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreReserve> findByQuantity3(int quantity) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreReserve> findByQuantity4(int quantity) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreReserve> findByQuantity5(int quantity) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreReserve> findByQuantity6(int quantity) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreReserve> findByQuantity7(int quantity) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreReserve> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreReserve> findByQuantity8(int quantity) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreReserve> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreReserve> findByReserveNo(String reserveNo) {
        String sql = "SELECT RESERVE_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, RATE_PCT, CONTACT_EMAIL FROM ELW.OFFSHORE_RESERVE WHERE RESERVE_NO = ?";
        return jdbc.query(sql, MAPPER, reserveNo);
    }

}
