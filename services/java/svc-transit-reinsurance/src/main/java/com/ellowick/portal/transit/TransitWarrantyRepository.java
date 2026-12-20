/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitWarrantyRepository - generated from the policy administration domain model; maintained by hand since 2012-06-26.
 */
package com.ellowick.portal.transit;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts transit warranty for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 1995-12-05
 */
@Repository
public class TransitWarrantyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitWarranty> MAPPER = (rs, row) -> {
        TransitWarranty entity = new TransitWarranty();
        entity.setWarrantyNo(rs.getString("WARRANTY_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public TransitWarrantyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitWarranty> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<TransitWarranty> findByStatusCode(String statusCode) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitWarranty> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<TransitWarranty> findByBrokerRef(String brokerRef) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitWarranty> findByStatusCode2(String statusCode) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<TransitWarranty> findByLineCount(int lineCount) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<TransitWarranty> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitWarranty> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<TransitWarranty> findByPerilCode(String perilCode) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<TransitWarranty> findByTransitRef(String transitRef) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitWarranty> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<TransitWarranty> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<TransitWarranty> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<TransitWarranty> findByPerilCode2(String perilCode) {
        String sql = "SELECT WARRANTY_NO, TRANSIT_REF, TAX_AMOUNT, QUANTITY, PORT_OF_DISCHARGE FROM ELW.TRANSIT_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

}
