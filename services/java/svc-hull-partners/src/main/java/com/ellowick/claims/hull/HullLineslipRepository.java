/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullLineslipRepository - generated from the policy administration domain model; maintained by hand since 2018-02-18.
 */
package com.ellowick.claims.hull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts hull lineslip so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2009-05-21
 */
@Repository
public class HullLineslipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullLineslip> MAPPER = (rs, row) -> {
        HullLineslip entity = new HullLineslip();
        entity.setLineslipNo(rs.getString("LINESLIP_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public HullLineslipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullLineslip> findByHullRef(String hullRef) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullLineslip> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullLineslip> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullLineslip> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullLineslip> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullLineslip> findByHullRef2(String hullRef) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullLineslip> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullLineslip> findByHullRef3(String hullRef) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullLineslip> findByHullRef4(String hullRef) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullLineslip> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullLineslip> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullLineslip> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullLineslip> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullLineslip> findByHullRef5(String hullRef) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullLineslip> findByCargoClass(String cargoClass) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullLineslip> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullLineslip> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullLineslip> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullLineslip> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullLineslip> findByCargoClass2(String cargoClass) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullLineslip> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullLineslip> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullLineslip> findByHullRef6(String hullRef) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullLineslip> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullLineslip> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT LINESLIP_NO, HULL_REF, TAX_AMOUNT, PORT_OF_DISCHARGE, APPROVED_FLAG FROM ELW.HULL_LINESLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

}
