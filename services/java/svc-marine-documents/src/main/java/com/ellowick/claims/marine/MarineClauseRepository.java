/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineClauseRepository - generated from the policy administration domain model; maintained by hand since 2024-11-07.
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
 * Component that archives marine clause for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 1995-07-02
 */
@Repository
public class MarineClauseRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineClause> MAPPER = (rs, row) -> {
        MarineClause entity = new MarineClause();
        entity.setClauseNo(rs.getString("CLAUSE_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        return entity;
    };

    public MarineClauseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineClause> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineClause> findByCreatedBy(String createdBy) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineClause> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineClause> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineClause> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineClause> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineClause> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineClause> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineClause> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineClause> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineClause> findByMarineRef(String marineRef) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineClause> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineClause> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineClause> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineClause> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineClause> findByCargoClass(String cargoClass) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineClause> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineClause> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineClause> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineClause> findByMarineRef2(String marineRef) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineClause> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<MarineClause> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineClause> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineClause> findByMarineRef3(String marineRef) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineClause> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineClause> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineClause> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineClause> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineClause> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineClause> findByClauseNo(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<MarineClause> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineClause> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineClause> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineClause> findByMarineRef4(String marineRef) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineClause> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineClause> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<MarineClause> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineClause> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineClause> findByMarineRef5(String marineRef) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineClause> findByClauseNo2(String clauseNo) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CLAUSE_NO = ?";
        return jdbc.query(sql, MAPPER, clauseNo);
    }

    public List<MarineClause> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineClause> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<MarineClause> findByGrossWeightKg7(BigDecimal grossWeightKg) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<MarineClause> findByCreatedTs7(Instant createdTs) {
        String sql = "SELECT CLAUSE_NO, MARINE_REF, PORT_OF_LOADING, CREATED_TS, NET_AMOUNT FROM ELW.MARINE_CLAUSE WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

}
