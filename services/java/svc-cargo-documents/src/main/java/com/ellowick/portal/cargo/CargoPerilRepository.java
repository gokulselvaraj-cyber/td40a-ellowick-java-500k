/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoPerilRepository - generated from the policy administration domain model; maintained by hand since 2001-02-06.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates cargo peril before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 1997-09-12
 */
@Repository
public class CargoPerilRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoPeril> MAPPER = (rs, row) -> {
        CargoPeril entity = new CargoPeril();
        entity.setPerilNo(rs.getString("PERIL_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        return entity;
    };

    public CargoPerilRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoPeril> findByCargoRef(String cargoRef) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoPeril> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoPeril> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoPeril> findByPerilNo(String perilNo) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<CargoPeril> findByVoyageRef(String voyageRef) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoPeril> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoPeril> findByCargoRef2(String cargoRef) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoPeril> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoPeril> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoPeril> findByPerilNo2(String perilNo) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<CargoPeril> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoPeril> findByLineCount(int lineCount) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoPeril> findByCargoRef3(String cargoRef) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoPeril> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoPeril> findByCargoRef4(String cargoRef) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoPeril> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoPeril> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoPeril> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoPeril> findByLineCount2(int lineCount) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoPeril> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoPeril> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoPeril> findByPerilNo3(String perilNo) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<CargoPeril> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoPeril> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<CargoPeril> findByCargoRef5(String cargoRef) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoPeril> findByStatusCode(String statusCode) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoPeril> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoPeril> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoPeril> findByLineCount3(int lineCount) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoPeril> findByCargoRef6(String cargoRef) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoPeril> findByCargoRef7(String cargoRef) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoPeril> findByPerilNo4(String perilNo) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<CargoPeril> findByPerilNo5(String perilNo) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<CargoPeril> findByStatusCode2(String statusCode) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoPeril> findByInsuredName(String insuredName) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoPeril> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoPeril> findByPerilNo6(String perilNo) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<CargoPeril> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoPeril> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoPeril> findByGrossWeightKg7(BigDecimal grossWeightKg) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoPeril> findByInsuredName2(String insuredName) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoPeril> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoPeril> findByLineCount4(int lineCount) {
        String sql = "SELECT PERIL_NO, CARGO_REF, INSURED_NAME, PORT_OF_LOADING, STATUS_CODE FROM ELW.CARGO_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

}
