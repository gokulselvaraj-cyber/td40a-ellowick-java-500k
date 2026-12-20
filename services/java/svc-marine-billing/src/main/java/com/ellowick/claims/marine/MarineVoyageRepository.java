/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineVoyageRepository - generated from the policy administration domain model; maintained by hand since 2013-01-02.
 */
package com.ellowick.claims.marine;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates marine voyage for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2006-09-25
 */
@Repository
public class MarineVoyageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineVoyage> MAPPER = (rs, row) -> {
        MarineVoyage entity = new MarineVoyage();
        entity.setVoyageNo(rs.getString("VOYAGE_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public MarineVoyageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineVoyage> findByLineCount(int lineCount) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineVoyage> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineVoyage> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineVoyage> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineVoyage> findByContactEmail(String contactEmail) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineVoyage> findByTreatyRef(String treatyRef) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineVoyage> findByCountryCode(String countryCode) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineVoyage> findByVoyageNo(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<MarineVoyage> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineVoyage> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineVoyage> findByCargoClass(String cargoClass) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineVoyage> findByPriority(int priority) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineVoyage> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineVoyage> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineVoyage> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineVoyage> findByContactEmail2(String contactEmail) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineVoyage> findByMarineRef(String marineRef) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineVoyage> findByContainerCount(int containerCount) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarineVoyage> findByPriority2(int priority) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineVoyage> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineVoyage> findByLineCount2(int lineCount) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineVoyage> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineVoyage> findByMarineRef2(String marineRef) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineVoyage> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineVoyage> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<MarineVoyage> findByContactEmail3(String contactEmail) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineVoyage> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineVoyage> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineVoyage> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineVoyage> findByVoyageNo2(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<MarineVoyage> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineVoyage> findByCargoClass2(String cargoClass) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineVoyage> findByVoyageNo3(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<MarineVoyage> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT VOYAGE_NO, MARINE_REF, LINE_COUNT, COUNTRY_CODE, PRIORITY FROM ELW.MARINE_VOYAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

}
