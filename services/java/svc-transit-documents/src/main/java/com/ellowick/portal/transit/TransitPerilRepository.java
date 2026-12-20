/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitPerilRepository - generated from the policy administration domain model; maintained by hand since 2013-09-12.
 */
package com.ellowick.portal.transit;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates transit peril for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 1999-04-15
 */
@Repository
public class TransitPerilRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitPeril> MAPPER = (rs, row) -> {
        TransitPeril entity = new TransitPeril();
        entity.setPerilNo(rs.getString("PERIL_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public TransitPerilRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitPeril> findByTransitRef(String transitRef) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPeril> findByVoyageRef(String voyageRef) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitPeril> findByPerilNo(String perilNo) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<TransitPeril> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<TransitPeril> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitPeril> findByCreatedBy(String createdBy) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitPeril> findByTransitRef2(String transitRef) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitPeril> findByInsuredName(String insuredName) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitPeril> findByInsuredName2(String insuredName) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitPeril> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitPeril> findByCreatedBy2(String createdBy) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitPeril> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitPeril> findByPerilNo2(String perilNo) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<TransitPeril> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitPeril> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitPeril> findByPerilNo3(String perilNo) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<TransitPeril> findByCreatedBy3(String createdBy) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitPeril> findByCargoClass(String cargoClass) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<TransitPeril> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<TransitPeril> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<TransitPeril> findByPriority(int priority) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<TransitPeril> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<TransitPeril> findByCreatedBy4(String createdBy) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<TransitPeril> findByInsuredName3(String insuredName) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitPeril> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT PERIL_NO, TRANSIT_REF, CREATED_BY, PORT_OF_LOADING, PERIL_CODE FROM ELW.TRANSIT_PERIL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

}
