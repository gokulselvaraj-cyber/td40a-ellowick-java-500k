/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceManifestRepository - generated from the policy administration domain model; maintained by hand since 2017-04-10.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads reinsurance manifest when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2001-05-01
 */
@Repository
public class ReinsuranceManifestRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceManifest> MAPPER = (rs, row) -> {
        ReinsuranceManifest entity = new ReinsuranceManifest();
        entity.setManifestNo(rs.getString("MANIFEST_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public ReinsuranceManifestRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceManifest> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceManifest> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceManifest> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceManifest> findByManifestNo(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<ReinsuranceManifest> findByVesselName(String vesselName) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceManifest> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceManifest> findByManifestNo2(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<ReinsuranceManifest> findByContactEmail(String contactEmail) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceManifest> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceManifest> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceManifest> findByContactEmail2(String contactEmail) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceManifest> findByManifestNo3(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<ReinsuranceManifest> findByPriority(int priority) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ReinsuranceManifest> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceManifest> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceManifest> findByContactEmail3(String contactEmail) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceManifest> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT MANIFEST_NO, REINSURANCE_REF, CONTACT_EMAIL, PRIORITY, SUM_INSURED FROM ELW.REINSURANCE_MANIFEST WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

}
