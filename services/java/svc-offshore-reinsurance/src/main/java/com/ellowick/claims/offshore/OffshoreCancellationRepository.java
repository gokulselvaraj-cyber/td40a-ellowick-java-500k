/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreCancellationRepository - generated from the policy administration domain model; maintained by hand since 2010-11-28.
 */
package com.ellowick.claims.offshore;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that archives offshore cancellation for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2023-10-17
 */
@Repository
public class OffshoreCancellationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreCancellation> MAPPER = (rs, row) -> {
        OffshoreCancellation entity = new OffshoreCancellation();
        entity.setCancellationNo(rs.getString("CANCELLATION_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        return entity;
    };

    public OffshoreCancellationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreCancellation> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreCancellation> findByStatusCode(String statusCode) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreCancellation> findByStatusCode2(String statusCode) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreCancellation> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreCancellation> findByInsuredName(String insuredName) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreCancellation> findByCancellationNo(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<OffshoreCancellation> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCancellation> findByStatusCode3(String statusCode) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreCancellation> findByPerilCode(String perilCode) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreCancellation> findByStatusCode4(String statusCode) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreCancellation> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreCancellation> findByPriority(int priority) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreCancellation> findByStatusCode5(String statusCode) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreCancellation> findByPerilCode2(String perilCode) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreCancellation> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreCancellation> findByPerilCode3(String perilCode) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreCancellation> findByPerilCode4(String perilCode) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreCancellation> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreCancellation> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCancellation> findByPriority2(int priority) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreCancellation> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCancellation> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<OffshoreCancellation> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreCancellation> findByCancellationNo2(String cancellationNo) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE CANCELLATION_NO = ?";
        return jdbc.query(sql, MAPPER, cancellationNo);
    }

    public List<OffshoreCancellation> findByPriority3(int priority) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreCancellation> findByPriority4(int priority) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<OffshoreCancellation> findByPerilCode5(String perilCode) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreCancellation> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT CANCELLATION_NO, OFFSHORE_REF, PORT_OF_DISCHARGE, PERIL_CODE, PRIORITY FROM ELW.OFFSHORE_CANCELLATION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

}
