/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreAuditRepository - generated from the policy administration domain model; maintained by hand since 2010-11-15.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates offshore audit so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2009-08-28
 */
@Repository
public class OffshoreAuditRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreAudit> MAPPER = (rs, row) -> {
        OffshoreAudit entity = new OffshoreAudit();
        entity.setAuditNo(rs.getString("AUDIT_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public OffshoreAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreAudit> findByVoyageRef(String voyageRef) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreAudit> findByQuantity(int quantity) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreAudit> findByQuantity2(int quantity) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreAudit> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreAudit> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreAudit> findByPriority(int priority) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreAudit> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreAudit> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreAudit> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreAudit> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreAudit> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreAudit> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreAudit> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreAudit> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreAudit> findByQuantity3(int quantity) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreAudit> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT AUDIT_NO, OFFSHORE_REF, PORT_OF_LOADING, VOYAGE_REF, PRIORITY FROM ELW.OFFSHORE_AUDIT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

}
