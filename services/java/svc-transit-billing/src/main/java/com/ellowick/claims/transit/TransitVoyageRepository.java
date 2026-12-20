/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * TransitVoyageRepository - generated from the policy administration domain model; maintained by hand since 2018-10-14.
 */
package com.ellowick.claims.transit;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags transit voyage so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2014-02-15
 */
@Repository
public class TransitVoyageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<TransitVoyage> MAPPER = (rs, row) -> {
        TransitVoyage entity = new TransitVoyage();
        entity.setVoyageNo(rs.getString("VOYAGE_NO"));
        entity.setTransitRef(rs.getString("TRANSIT_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        return entity;
    };

    public TransitVoyageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TransitVoyage> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitVoyage> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitVoyage> findByContactEmail(String contactEmail) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<TransitVoyage> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitVoyage> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<TransitVoyage> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<TransitVoyage> findByVoyageNo(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<TransitVoyage> findByInsuredName(String insuredName) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitVoyage> findByInsuredName2(String insuredName) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<TransitVoyage> findByLineCount(int lineCount) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<TransitVoyage> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<TransitVoyage> findByTransitRef(String transitRef) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE TRANSIT_REF = ?";
        return jdbc.query(sql, MAPPER, transitRef);
    }

    public List<TransitVoyage> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT VOYAGE_NO, TRANSIT_REF, APPROVED_FLAG, CONTACT_EMAIL, PORT_OF_LOADING FROM ELW.TRANSIT_VOYAGE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

}
