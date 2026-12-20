/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreDepotRepository - generated from the policy administration domain model; maintained by hand since 2001-03-24.
 */
package com.ellowick.claims.offshore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives offshore depot for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 2018-09-12
 */
@Repository
public class OffshoreDepotRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreDepot> MAPPER = (rs, row) -> {
        OffshoreDepot entity = new OffshoreDepot();
        entity.setDepotNo(rs.getString("DEPOT_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setRatePct(rs.getBigDecimal("RATE_PCT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        return entity;
    };

    public OffshoreDepotRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreDepot> findByLineCount(int lineCount) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreDepot> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreDepot> findByStatusCode(String statusCode) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreDepot> findByCargoClass(String cargoClass) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreDepot> findByStatusCode2(String statusCode) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreDepot> findByQuantity(int quantity) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreDepot> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreDepot> findByPerilCode(String perilCode) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreDepot> findByLineCount2(int lineCount) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreDepot> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreDepot> findByQuantity2(int quantity) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreDepot> findByStatusCode3(String statusCode) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreDepot> findByLineCount3(int lineCount) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreDepot> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreDepot> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreDepot> findByCargoClass2(String cargoClass) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreDepot> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<OffshoreDepot> findByLineCount4(int lineCount) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreDepot> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreDepot> findByCargoClass3(String cargoClass) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<OffshoreDepot> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreDepot> findByStatusCode4(String statusCode) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreDepot> findByPerilCode2(String perilCode) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreDepot> findByStatusCode5(String statusCode) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreDepot> findByQuantity3(int quantity) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreDepot> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreDepot> findByQuantity4(int quantity) {
        String sql = "SELECT DEPOT_NO, OFFSHORE_REF, SETTLEMENT_DATE, RATE_PCT, QUANTITY FROM ELW.OFFSHORE_DEPOT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

}
