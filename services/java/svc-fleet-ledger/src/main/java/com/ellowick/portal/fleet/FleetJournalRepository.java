/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetJournalRepository - generated from the policy administration domain model; maintained by hand since 2015-09-17.
 */
package com.ellowick.portal.fleet;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags fleet journal for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2015-08-16
 */
@Repository
public class FleetJournalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetJournal> MAPPER = (rs, row) -> {
        FleetJournal entity = new FleetJournal();
        entity.setJournalNo(rs.getString("JOURNAL_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public FleetJournalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetJournal> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetJournal> findByJournalNo(String journalNo) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<FleetJournal> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetJournal> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetJournal> findByFleetRef(String fleetRef) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetJournal> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<FleetJournal> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetJournal> findByVesselName(String vesselName) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetJournal> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetJournal> findByInsuredName(String insuredName) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetJournal> findByTreatyRef(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetJournal> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetJournal> findByVesselName2(String vesselName) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetJournal> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetJournal> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetJournal> findByCreatedBy(String createdBy) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetJournal> findByVesselName3(String vesselName) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<FleetJournal> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetJournal> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetJournal> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetJournal> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetJournal> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<FleetJournal> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetJournal> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetJournal> findByCreatedBy2(String createdBy) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<FleetJournal> findByInsuredName2(String insuredName) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetJournal> findByJournalNo2(String journalNo) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE JOURNAL_NO = ?";
        return jdbc.query(sql, MAPPER, journalNo);
    }

    public List<FleetJournal> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<FleetJournal> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetJournal> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetJournal> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<FleetJournal> findByVesselName4(String vesselName) {
        String sql = "SELECT JOURNAL_NO, FLEET_REF, CREATED_BY, APPROVED_FLAG, EFFECTIVE_DATE FROM ELW.FLEET_JOURNAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

}
