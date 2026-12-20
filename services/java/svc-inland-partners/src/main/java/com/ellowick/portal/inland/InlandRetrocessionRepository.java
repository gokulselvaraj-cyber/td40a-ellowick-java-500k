/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandRetrocessionRepository - generated from the policy administration domain model; maintained by hand since 1995-02-06.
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
 * Component that archives inland retrocession for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2023-04-03
 */
@Repository
public class InlandRetrocessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandRetrocession> MAPPER = (rs, row) -> {
        InlandRetrocession entity = new InlandRetrocession();
        entity.setRetrocessionNo(rs.getString("RETROCESSION_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        return entity;
    };

    public InlandRetrocessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandRetrocession> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandRetrocession> findByVesselName(String vesselName) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandRetrocession> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandRetrocession> findByTreatyRef(String treatyRef) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandRetrocession> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandRetrocession> findByVesselName2(String vesselName) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandRetrocession> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandRetrocession> findByInlandRef(String inlandRef) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRetrocession> findByContactEmail(String contactEmail) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandRetrocession> findByRetrocessionNo(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<InlandRetrocession> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandRetrocession> findByRetrocessionNo2(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<InlandRetrocession> findByContactEmail2(String contactEmail) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandRetrocession> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandRetrocession> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandRetrocession> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandRetrocession> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandRetrocession> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandRetrocession> findByInlandRef2(String inlandRef) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRetrocession> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<InlandRetrocession> findByRetrocessionNo3(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<InlandRetrocession> findByVesselName3(String vesselName) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandRetrocession> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandRetrocession> findByRetrocessionNo4(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<InlandRetrocession> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandRetrocession> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandRetrocession> findByRetrocessionNo5(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<InlandRetrocession> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandRetrocession> findByContactEmail3(String contactEmail) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandRetrocession> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandRetrocession> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<InlandRetrocession> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandRetrocession> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandRetrocession> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandRetrocession> findByRetrocessionNo6(String retrocessionNo) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RETROCESSION_NO = ?";
        return jdbc.query(sql, MAPPER, retrocessionNo);
    }

    public List<InlandRetrocession> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandRetrocession> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandRetrocession> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandRetrocession> findByInlandRef3(String inlandRef) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandRetrocession> findByInlandRef4(String inlandRef) {
        String sql = "SELECT RETROCESSION_NO, INLAND_REF, SETTLEMENT_DATE, PORT_OF_DISCHARGE, CONTACT_EMAIL FROM ELW.INLAND_RETROCESSION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

}
