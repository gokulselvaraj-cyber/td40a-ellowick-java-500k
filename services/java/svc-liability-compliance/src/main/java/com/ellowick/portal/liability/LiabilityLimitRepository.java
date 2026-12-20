/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityLimitRepository - generated from the policy administration domain model; maintained by hand since 2002-10-16.
 */
package com.ellowick.portal.liability;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts liability limit once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 1997-10-20
 */
@Repository
public class LiabilityLimitRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityLimit> MAPPER = (rs, row) -> {
        LiabilityLimit entity = new LiabilityLimit();
        entity.setLimitNo(rs.getString("LIMIT_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public LiabilityLimitRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityLimit> findByVoyageRef(String voyageRef) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityLimit> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityLimit> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<LiabilityLimit> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityLimit> findByCountryCode(String countryCode) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityLimit> findByCargoClass(String cargoClass) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityLimit> findByLimitNo(String limitNo) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<LiabilityLimit> findByCountryCode2(String countryCode) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityLimit> findByCountryCode3(String countryCode) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityLimit> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityLimit> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityLimit> findByLimitNo2(String limitNo) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<LiabilityLimit> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityLimit> findByContainerCount(int containerCount) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<LiabilityLimit> findByCargoClass2(String cargoClass) {
        String sql = "SELECT LIMIT_NO, LIABILITY_REF, CARGO_CLASS, COUNTRY_CODE, VOYAGE_REF FROM ELW.LIABILITY_LIMIT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

}
