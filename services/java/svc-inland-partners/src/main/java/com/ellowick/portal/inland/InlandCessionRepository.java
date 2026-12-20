/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandCessionRepository - generated from the policy administration domain model; maintained by hand since 2012-03-17.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates inland cession ahead of the audit cut-off.
 *
 * @author ELW Marine Systems
 * @since 2007-06-22
 */
@Repository
public class InlandCessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandCession> MAPPER = (rs, row) -> {
        InlandCession entity = new InlandCession();
        entity.setCessionNo(rs.getString("CESSION_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public InlandCessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandCession> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandCession> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandCession> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandCession> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCession> findByCessionNo(String cessionNo) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<InlandCession> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandCession> findByCreatedBy(String createdBy) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandCession> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandCession> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandCession> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandCession> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandCession> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCession> findByInsuredName(String insuredName) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandCession> findByInlandRef(String inlandRef) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCession> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandCession> findByInlandRef2(String inlandRef) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCession> findByInsuredName2(String insuredName) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandCession> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandCession> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandCession> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandCession> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandCession> findByInsuredName3(String insuredName) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandCession> findByStatusCode(String statusCode) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandCession> findByStatusCode2(String statusCode) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandCession> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandCession> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandCession> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandCession> findByCreatedBy2(String createdBy) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandCession> findByCessionNo2(String cessionNo) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE CESSION_NO = ?";
        return jdbc.query(sql, MAPPER, cessionNo);
    }

    public List<InlandCession> findByInlandRef3(String inlandRef) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandCession> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT CESSION_NO, INLAND_REF, PORT_OF_DISCHARGE, STATUS_CODE, EFFECTIVE_DATE FROM ELW.INLAND_CESSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
