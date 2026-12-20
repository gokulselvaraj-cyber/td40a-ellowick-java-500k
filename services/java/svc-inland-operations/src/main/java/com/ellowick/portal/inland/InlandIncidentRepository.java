/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandIncidentRepository - generated from the policy administration domain model; maintained by hand since 2022-09-16.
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
 * Component that validates inland incident for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2022-03-12
 */
@Repository
public class InlandIncidentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandIncident> MAPPER = (rs, row) -> {
        InlandIncident entity = new InlandIncident();
        entity.setIncidentNo(rs.getString("INCIDENT_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        return entity;
    };

    public InlandIncidentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandIncident> findByCountryCode(String countryCode) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandIncident> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandIncident> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandIncident> findByIncidentNo(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<InlandIncident> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandIncident> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandIncident> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandIncident> findByLineCount(int lineCount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandIncident> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandIncident> findByLineCount2(int lineCount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandIncident> findByInlandRef(String inlandRef) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandIncident> findByPerilCode(String perilCode) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandIncident> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandIncident> findByLineCount3(int lineCount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandIncident> findByCreatedBy(String createdBy) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandIncident> findByLineCount4(int lineCount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandIncident> findByLineCount5(int lineCount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandIncident> findByCountryCode2(String countryCode) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandIncident> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandIncident> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandIncident> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandIncident> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandIncident> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandIncident> findByLineCount6(int lineCount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandIncident> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandIncident> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandIncident> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandIncident> findByIncidentNo2(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<InlandIncident> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandIncident> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandIncident> findByCreatedBy2(String createdBy) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandIncident> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandIncident> findByCreatedBy3(String createdBy) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandIncident> findByLineCount7(int lineCount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandIncident> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandIncident> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandIncident> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandIncident> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandIncident> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandIncident> findByLineCount8(int lineCount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandIncident> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandIncident> findByCountryCode3(String countryCode) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandIncident> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandIncident> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandIncident> findByIncidentNo3(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<InlandIncident> findByPerilCode2(String perilCode) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandIncident> findByInlandRef2(String inlandRef) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandIncident> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandIncident> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandIncident> findByLineCount9(int lineCount) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandIncident> findByStatusCode(String statusCode) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandIncident> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandIncident> findByCountryCode4(String countryCode) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandIncident> findByCreatedBy4(String createdBy) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandIncident> findByCreatedBy5(String createdBy) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandIncident> findByCreatedBy6(String createdBy) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandIncident> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandIncident> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandIncident> findByStatusCode2(String statusCode) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandIncident> findByStatusCode3(String statusCode) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandIncident> findByIncidentNo4(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

    public List<InlandIncident> findByExpiryDate8(LocalDate expiryDate) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandIncident> findByExpiryDate9(LocalDate expiryDate) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<InlandIncident> findByInlandRef3(String inlandRef) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandIncident> findByCreatedBy7(String createdBy) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<InlandIncident> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandIncident> findByInlandRef4(String inlandRef) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandIncident> findByIncidentNo5(String incidentNo) {
        String sql = "SELECT INCIDENT_NO, INLAND_REF, UPDATED_TS, COUNTRY_CODE, PORT_OF_LOADING FROM ELW.INLAND_INCIDENT WHERE INCIDENT_NO = ?";
        return jdbc.query(sql, MAPPER, incidentNo);
    }

}
