/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceAuditRepository - generated from the policy administration domain model; maintained by hand since 2012-07-17.
 */
package com.ellowick.portal.reinsurance;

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
 * Component that re-rates reinsurance audit before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2009-10-27
 */
@Repository
public class ReinsuranceAuditRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceAudit> MAPPER = (rs, row) -> {
        ReinsuranceAudit entity = new ReinsuranceAudit();
        entity.setAuditNo(rs.getString("AUDIT_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public ReinsuranceAuditRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceAudit> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceAudit> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceAudit> findByContactEmail(String contactEmail) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceAudit> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceAudit> findByTreatyRef(String treatyRef) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceAudit> findByAuditNo(String auditNo) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<ReinsuranceAudit> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceAudit> findByVesselName(String vesselName) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceAudit> findByAuditNo2(String auditNo) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<ReinsuranceAudit> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceAudit> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceAudit> findByContactEmail2(String contactEmail) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceAudit> findByVesselName2(String vesselName) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceAudit> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceAudit> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceAudit> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceAudit> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceAudit> findByAuditNo3(String auditNo) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<ReinsuranceAudit> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceAudit> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceAudit> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceAudit> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceAudit> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceAudit> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceAudit> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ReinsuranceAudit> findByContactEmail3(String contactEmail) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceAudit> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceAudit> findByVesselName3(String vesselName) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceAudit> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceAudit> findByVesselName4(String vesselName) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceAudit> findByAuditNo4(String auditNo) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE AUDIT_NO = ?";
        return jdbc.query(sql, MAPPER, auditNo);
    }

    public List<ReinsuranceAudit> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceAudit> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<ReinsuranceAudit> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceAudit> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceAudit> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceAudit> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceAudit> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceAudit> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceAudit> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT AUDIT_NO, REINSURANCE_REF, CANCELLED_FLAG, GROSS_WEIGHT_KG, BROKER_REF FROM ELW.REINSURANCE_AUDIT WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

}
