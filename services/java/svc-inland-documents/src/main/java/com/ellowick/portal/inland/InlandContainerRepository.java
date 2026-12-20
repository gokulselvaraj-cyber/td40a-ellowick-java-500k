/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandContainerRepository - generated from the policy administration domain model; maintained by hand since 2018-06-16.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates inland container before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 1998-08-14
 */
@Repository
public class InlandContainerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandContainer> MAPPER = (rs, row) -> {
        InlandContainer entity = new InlandContainer();
        entity.setContainerNo(rs.getString("CONTAINER_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public InlandContainerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandContainer> findByPriority(int priority) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandContainer> findByPriority2(int priority) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandContainer> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandContainer> findByCargoClass(String cargoClass) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandContainer> findByContainerNo(String containerNo) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE CONTAINER_NO = ?";
        return jdbc.query(sql, MAPPER, containerNo);
    }

    public List<InlandContainer> findByPriority3(int priority) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandContainer> findByInlandRef(String inlandRef) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandContainer> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandContainer> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandContainer> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandContainer> findByPriority4(int priority) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandContainer> findByInlandRef2(String inlandRef) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandContainer> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandContainer> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandContainer> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandContainer> findByInlandRef3(String inlandRef) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandContainer> findByCargoClass3(String cargoClass) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandContainer> findByInlandRef4(String inlandRef) {
        String sql = "SELECT CONTAINER_NO, INLAND_REF, VOYAGE_REF, DEDUCTIBLE_AMOUNT, CARGO_CLASS FROM ELW.INLAND_CONTAINER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

}
