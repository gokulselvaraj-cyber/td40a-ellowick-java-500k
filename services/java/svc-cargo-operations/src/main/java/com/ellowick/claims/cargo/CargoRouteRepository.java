/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoRouteRepository - generated from the policy administration domain model; maintained by hand since 2004-01-23.
 */
package com.ellowick.claims.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches cargo route for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 1996-09-27
 */
@Repository
public class CargoRouteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoRoute> MAPPER = (rs, row) -> {
        CargoRoute entity = new CargoRoute();
        entity.setRouteNo(rs.getString("ROUTE_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public CargoRouteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoRoute> findByCargoClass(String cargoClass) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoRoute> findByTreatyRef(String treatyRef) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoRoute> findByVoyageRef(String voyageRef) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoRoute> findByRouteNo(String routeNo) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE ROUTE_NO = ?";
        return jdbc.query(sql, MAPPER, routeNo);
    }

    public List<CargoRoute> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoRoute> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<CargoRoute> findByStatusCode(String statusCode) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoRoute> findByStatusCode2(String statusCode) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoRoute> findByLineCount(int lineCount) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoRoute> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoRoute> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoRoute> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoRoute> findByPriority(int priority) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoRoute> findByCargoRef(String cargoRef) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoRoute> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoRoute> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<CargoRoute> findByCargoRef2(String cargoRef) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoRoute> findByCargoClass2(String cargoClass) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<CargoRoute> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoRoute> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<CargoRoute> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<CargoRoute> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT ROUTE_NO, CARGO_REF, SURVEYOR_REF, GROSS_WEIGHT_KG, LIEN_FLAG FROM ELW.CARGO_ROUTE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

}
