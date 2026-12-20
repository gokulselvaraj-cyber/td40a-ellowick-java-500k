/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoDocumentRepository - generated from the policy administration domain model; maintained by hand since 2018-09-11.
 */
package com.ellowick.claims.cargo;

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
 * Component that enriches cargo document for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 1996-02-07
 */
@Repository
public class CargoDocumentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoDocument> MAPPER = (rs, row) -> {
        CargoDocument entity = new CargoDocument();
        entity.setDocumentNo(rs.getString("DOCUMENT_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        return entity;
    };

    public CargoDocumentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoDocument> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoDocument> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoDocument> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoDocument> findByContactEmail(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoDocument> findByInsuredName(String insuredName) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoDocument> findByContactEmail2(String contactEmail) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoDocument> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoDocument> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoDocument> findByInsuredName2(String insuredName) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoDocument> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoDocument> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoDocument> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoDocument> findByCargoRef(String cargoRef) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoDocument> findByCargoRef2(String cargoRef) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoDocument> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoDocument> findByVoyageRef(String voyageRef) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoDocument> findByDocumentNo(String documentNo) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE DOCUMENT_NO = ?";
        return jdbc.query(sql, MAPPER, documentNo);
    }

    public List<CargoDocument> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoDocument> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoDocument> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<CargoDocument> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<CargoDocument> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoDocument> findByInsuredName3(String insuredName) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoDocument> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<CargoDocument> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoDocument> findByLineCount(int lineCount) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoDocument> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<CargoDocument> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoDocument> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoDocument> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoDocument> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoDocument> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT DOCUMENT_NO, CARGO_REF, VOYAGE_REF, CREATED_BY, CURRENCY_CODE FROM ELW.CARGO_DOCUMENT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

}
