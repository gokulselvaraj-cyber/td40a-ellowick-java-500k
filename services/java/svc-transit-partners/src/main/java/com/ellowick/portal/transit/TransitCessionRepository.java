/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitCessionRepository - generated from the policy administration domain model; maintained by hand since 2007-09-17.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves transit cession for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2004-08-14
 */
@Repository
public class TransitCessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitCession> MAPPER = (rs, row) -> {
        TransitCession entity = new TransitCession();
        entity.setCessionNo(rs.getString("CESSION_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        return entity;
    };

    public TransitCessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitCession> findByCessionNo(String cessionNo) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<TransitCession> findByQuantity(int quantity) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitCession> findByCargoClass(String cargoClass) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitCession> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitCession> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitCession> findByTransitRef(String transitRef) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitCession> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitCession> findByCessionNo2(String cessionNo) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<TransitCession> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitCession> findByCessionNo3(String cessionNo) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<TransitCession> findByContactEmail(String contactEmail) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitCession> findByQuantity2(int quantity) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitCession> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitCession> findByContactEmail2(String contactEmail) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitCession> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitCession> findByQuantity3(int quantity) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitCession> findByContactEmail3(String contactEmail) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitCession> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitCession> findByQuantity4(int quantity) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitCession> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitCession> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitCession> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitCession> findByCessionNo4(String cessionNo) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<TransitCession> findByContactEmail4(String contactEmail) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitCession> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<TransitCession> findByQuantity5(int quantity) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<TransitCession> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitCession> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitCession> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<TransitCession> findByTransitRef2(String transitRef) {
        String sql = "SELECT CESSION_NO, TRANSIT_REF, CARGO_CLASS, LIEN_FLAG, CREATED_TS FROM ELW.TRANSIT_CESSION WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

}
