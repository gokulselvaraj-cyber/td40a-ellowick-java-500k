/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityRouteRepository - generated from the policy administration domain model; maintained by hand since 1999-11-03.
 */
package com.ellowick.claims.liability;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads liability route for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2018-01-28
 */
@Repository
public class LiabilityRouteRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityRoute> MAPPER = (rs, row) -> {
        LiabilityRoute entity = new LiabilityRoute();
        entity.setRouteNo(rs.getString("ROUTE_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public LiabilityRouteRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityRoute> findByContactEmail(String contactEmail) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityRoute> findByContactEmail2(String contactEmail) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityRoute> findByRemarks(String remarks) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityRoute> findByBrokerRef(String brokerRef) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<LiabilityRoute> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityRoute> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<LiabilityRoute> findByRemarks2(String remarks) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityRoute> findByContactEmail3(String contactEmail) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityRoute> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityRoute> findByRemarks3(String remarks) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityRoute> findByContactEmail4(String contactEmail) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityRoute> findByPerilCode(String perilCode) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityRoute> findByRemarks4(String remarks) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityRoute> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT ROUTE_NO, LIABILITY_REF, PERIL_CODE, BROKER_REF, DEDUCTIBLE_AMOUNT FROM ELW.LIABILITY_ROUTE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

}
