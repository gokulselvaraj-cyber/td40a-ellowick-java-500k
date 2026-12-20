/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandLedgerRepository - generated from the policy administration domain model; maintained by hand since 1995-02-14.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates inland ledger for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2016-03-21
 */
@Repository
public class InlandLedgerRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandLedger> MAPPER = (rs, row) -> {
        InlandLedger entity = new InlandLedger();
        entity.setLedgerNo(rs.getString("LEDGER_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public InlandLedgerRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandLedger> findByLedgerNo(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<InlandLedger> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandLedger> findByVesselName(String vesselName) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<InlandLedger> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandLedger> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandLedger> findByCargoClass(String cargoClass) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandLedger> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandLedger> findByVoyageRef(String voyageRef) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandLedger> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandLedger> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandLedger> findByInsuredName(String insuredName) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandLedger> findByQuantity(int quantity) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<InlandLedger> findByCargoClass2(String cargoClass) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandLedger> findByInlandRef(String inlandRef) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandLedger> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandLedger> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandLedger> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<InlandLedger> findByPerilCode(String perilCode) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandLedger> findByLedgerNo2(String ledgerNo) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE LEDGER_NO = ?";
        return jdbc.query(sql, MAPPER, ledgerNo);
    }

    public List<InlandLedger> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandLedger> findByCargoClass3(String cargoClass) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandLedger> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT LEDGER_NO, INLAND_REF, COUNTRY_CODE, VESSEL_NAME, CANCELLED_FLAG FROM ELW.INLAND_LEDGER WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
