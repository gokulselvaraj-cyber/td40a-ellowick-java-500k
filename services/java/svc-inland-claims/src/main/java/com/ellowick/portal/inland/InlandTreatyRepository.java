/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandTreatyRepository - generated from the policy administration domain model; maintained by hand since 2006-03-10.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates inland treaty before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2009-06-11
 */
@Repository
public class InlandTreatyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandTreaty> MAPPER = (rs, row) -> {
        InlandTreaty entity = new InlandTreaty();
        entity.setTreatyNo(rs.getString("TREATY_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public InlandTreatyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandTreaty> findByInlandRef(String inlandRef) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandTreaty> findByContainerCount(int containerCount) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandTreaty> findByTreatyNo(String treatyNo) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<InlandTreaty> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandTreaty> findByTreatyNo2(String treatyNo) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<InlandTreaty> findByInlandRef2(String inlandRef) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandTreaty> findByTreatyNo3(String treatyNo) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<InlandTreaty> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandTreaty> findByContainerCount2(int containerCount) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandTreaty> findByInlandRef3(String inlandRef) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandTreaty> findByCountryCode(String countryCode) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandTreaty> findByBrokerRef(String brokerRef) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandTreaty> findByTreatyNo4(String treatyNo) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<InlandTreaty> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandTreaty> findByContainerCount3(int containerCount) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandTreaty> findByContainerCount4(int containerCount) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandTreaty> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<InlandTreaty> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandTreaty> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT TREATY_NO, INLAND_REF, COUNTRY_CODE, TAX_AMOUNT, CONTAINER_COUNT FROM ELW.INLAND_TREATY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

}
