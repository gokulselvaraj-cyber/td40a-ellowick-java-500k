/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineCancellationRepository - generated from the policy administration domain model; maintained by hand since 2000-10-12.
 */
package com.ellowick.claims.marine;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts marine cancellation for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2003-07-04
 */
@Repository
public class MarineCancellationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineCancellation> MAPPER = (rs, row) -> {
        MarineCancellation entity = new MarineCancellation();
        entity.setCancellationNo(rs.getString("CANCELLATION_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        return entity;
    };

    public MarineCancellationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineCancellation> findByCancellationNo(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<MarineCancellation> findByCargoClass(String cargoClass) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineCancellation> findByPriority(int priority) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineCancellation> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineCancellation> findByCancellationNo2(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<MarineCancellation> findByCancellationNo3(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<MarineCancellation> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineCancellation> findByPriority2(int priority) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineCancellation> findByCreatedBy(String createdBy) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineCancellation> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineCancellation> findByPriority3(int priority) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineCancellation> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineCancellation> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineCancellation> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineCancellation> findByPriority4(int priority) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineCancellation> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineCancellation> findByMarineRef(String marineRef) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCancellation> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<MarineCancellation> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineCancellation> findByInsuredName(String insuredName) {
        String sql = "SELECT CANCELLATION_NO, MARINE_REF, INSURED_NAME, APPROVED_FLAG, VOYAGE_REF FROM ELW.MARINE_CANCELLATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

}
