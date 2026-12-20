/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitTreatyRepository - generated from the policy administration domain model; maintained by hand since 2000-12-18.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts transit treaty for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2018-11-26
 */
@Repository
public class TransitTreatyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitTreaty> MAPPER = (rs, row) -> {
        TransitTreaty entity = new TransitTreaty();
        entity.setTreatyNo(rs.getString("TREATY_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public TransitTreatyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitTreaty> findByTransitRef(String transitRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitTreaty> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitTreaty> findByCountryCode(String countryCode) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTreaty> findByTreatyNo(String treatyNo) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<TransitTreaty> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitTreaty> findByCreatedBy(String createdBy) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitTreaty> findByCountryCode2(String countryCode) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTreaty> findByTreatyNo2(String treatyNo) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<TransitTreaty> findByContainerCount(int containerCount) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitTreaty> findByContainerCount2(int containerCount) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitTreaty> findByVoyageRef(String voyageRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitTreaty> findByTransitRef2(String transitRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitTreaty> findByTreatyRef(String treatyRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitTreaty> findByTreatyNo3(String treatyNo) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<TransitTreaty> findByCreatedBy2(String createdBy) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitTreaty> findByCountryCode3(String countryCode) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTreaty> findByCountryCode4(String countryCode) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTreaty> findByTransitRef3(String transitRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitTreaty> findByTreatyNo4(String treatyNo) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<TransitTreaty> findByTreatyNo5(String treatyNo) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<TransitTreaty> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitTreaty> findByCreatedBy3(String createdBy) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitTreaty> findByCreatedBy4(String createdBy) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitTreaty> findByTransitRef4(String transitRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitTreaty> findByTreatyNo6(String treatyNo) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<TransitTreaty> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitTreaty> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitTreaty> findByCreatedBy5(String createdBy) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitTreaty> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitTreaty> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitTreaty> findByContainerCount3(int containerCount) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitTreaty> findByTreatyNo7(String treatyNo) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<TransitTreaty> findByCreatedBy6(String createdBy) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitTreaty> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitTreaty> findByTransitRef5(String transitRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitTreaty> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitTreaty> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitTreaty> findByTransitRef6(String transitRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitTreaty> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<TransitTreaty> findByCountryCode5(String countryCode) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTreaty> findByPriority(int priority) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitTreaty> findByTransitRef7(String transitRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitTreaty> findByTreatyNo8(String treatyNo) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<TransitTreaty> findByCountryCode6(String countryCode) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTreaty> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitTreaty> findByTreatyNo9(String treatyNo) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<TransitTreaty> findByCountryCode7(String countryCode) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTreaty> findByCountryCode8(String countryCode) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<TransitTreaty> findByContainerCount4(int containerCount) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitTreaty> findByContainerCount5(int containerCount) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitTreaty> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<TransitTreaty> findByTransitRef8(String transitRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitTreaty> findByPriority2(int priority) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitTreaty> findByTreatyNo10(String treatyNo) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<TransitTreaty> findByPortOfDischarge7(String portOfDischarge) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitTreaty> findByCreatedBy7(String createdBy) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitTreaty> findByPriority3(int priority) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitTreaty> findByContainerCount6(int containerCount) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitTreaty> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitTreaty> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitTreaty> findByContainerCount7(int containerCount) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<TransitTreaty> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitTreaty> findByCountryCode9(String countryCode) {
        String sql = "SELECT TREATY_NO, TRANSIT_REF, VOYAGE_REF, PORT_OF_DISCHARGE, COUNTRY_CODE FROM ELW.TRANSIT_TREATY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
