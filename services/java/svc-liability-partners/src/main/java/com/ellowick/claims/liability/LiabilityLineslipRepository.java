/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityLineslipRepository - generated from the policy administration domain model; maintained by hand since 1998-03-17.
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
 * Component that approves liability lineslip for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2018-09-07
 */
@Repository
public class LiabilityLineslipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityLineslip> MAPPER = (rs, row) -> {
        LiabilityLineslip entity = new LiabilityLineslip();
        entity.setLineslipNo(rs.getString("LINESLIP_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public LiabilityLineslipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityLineslip> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityLineslip> findByCargoClass(String cargoClass) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityLineslip> findByLineslipNo(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<LiabilityLineslip> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityLineslip> findByLineslipNo2(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<LiabilityLineslip> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityLineslip> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityLineslip> findByLineslipNo3(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<LiabilityLineslip> findByStatusCode(String statusCode) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityLineslip> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityLineslip> findByLineslipNo4(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<LiabilityLineslip> findByInsuredName(String insuredName) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityLineslip> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityLineslip> findByCountryCode(String countryCode) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityLineslip> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityLineslip> findByLineslipNo5(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<LiabilityLineslip> findByInsuredName2(String insuredName) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityLineslip> findByLineslipNo6(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<LiabilityLineslip> findByLineslipNo7(String lineslipNo) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE LINESLIP_NO = ?";
        return jdbc.query(sql, MAPPER, lineslipNo);
    }

    public List<LiabilityLineslip> findByCountryCode2(String countryCode) {
        String sql = "SELECT LINESLIP_NO, LIABILITY_REF, INSURED_NAME, STATUS_CODE, COUNTRY_CODE FROM ELW.LIABILITY_LINESLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
