/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineBordereauRepository - generated from the policy administration domain model; maintained by hand since 2013-08-22.
 */
package com.ellowick.claims.marine;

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
 * Component that re-rates marine bordereau when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2011-08-25
 */
@Repository
public class MarineBordereauRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineBordereau> MAPPER = (rs, row) -> {
        MarineBordereau entity = new MarineBordereau();
        entity.setBordereauNo(rs.getString("BORDEREAU_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public MarineBordereauRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineBordereau> findByVoyageRef(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineBordereau> findByLineCount(int lineCount) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineBordereau> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineBordereau> findByCreatedBy(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineBordereau> findByMarineRef(String marineRef) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineBordereau> findByStatusCode(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineBordereau> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineBordereau> findByCargoClass(String cargoClass) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineBordereau> findByCreatedBy2(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineBordereau> findByStatusCode2(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineBordereau> findByCreatedBy3(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineBordereau> findByBordereauNo(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<MarineBordereau> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineBordereau> findByCargoClass2(String cargoClass) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineBordereau> findByCreatedBy4(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineBordereau> findByBordereauNo2(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<MarineBordereau> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineBordereau> findByLineCount2(int lineCount) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineBordereau> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineBordereau> findByStatusCode3(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineBordereau> findByStatusCode4(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineBordereau> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineBordereau> findByMarineRef2(String marineRef) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineBordereau> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<MarineBordereau> findByPriority(int priority) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineBordereau> findByStatusCode5(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineBordereau> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineBordereau> findByPriority2(int priority) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineBordereau> findByCreatedBy5(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, MARINE_REF, PRIORITY, PORT_OF_DISCHARGE, VOYAGE_REF FROM ELW.MARINE_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
