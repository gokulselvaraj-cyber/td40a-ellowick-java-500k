/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreVesselRepository - generated from the policy administration domain model; maintained by hand since 2007-09-13.
 */
package com.ellowick.portal.offshore;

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
 * Component that archives offshore vessel before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2009-05-06
 */
@Repository
public class OffshoreVesselRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreVessel> MAPPER = (rs, row) -> {
        OffshoreVessel entity = new OffshoreVessel();
        entity.setVesselNo(rs.getString("VESSEL_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        return entity;
    };

    public OffshoreVesselRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreVessel> findByCreatedBy(String createdBy) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreVessel> findByVesselNo(String vesselNo) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<OffshoreVessel> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreVessel> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreVessel> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreVessel> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreVessel> findByVesselNo2(String vesselNo) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<OffshoreVessel> findByVoyageRef(String voyageRef) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreVessel> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreVessel> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreVessel> findByVesselNo3(String vesselNo) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<OffshoreVessel> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreVessel> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreVessel> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreVessel> findByVesselNo4(String vesselNo) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<OffshoreVessel> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreVessel> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreVessel> findByVesselNo5(String vesselNo) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<OffshoreVessel> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreVessel> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreVessel> findByVesselNo6(String vesselNo) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<OffshoreVessel> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreVessel> findByPerilCode(String perilCode) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreVessel> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreVessel> findByVesselNo7(String vesselNo) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<OffshoreVessel> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreVessel> findByVesselNo8(String vesselNo) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<OffshoreVessel> findByVesselNo9(String vesselNo) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<OffshoreVessel> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreVessel> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreVessel> findByPerilCode2(String perilCode) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreVessel> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreVessel> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreVessel> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreVessel> findByCreatedBy2(String createdBy) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<OffshoreVessel> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<OffshoreVessel> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreVessel> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<OffshoreVessel> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreVessel> findByCreatedBy3(String createdBy) {
        String sql = "SELECT VESSEL_NO, OFFSHORE_REF, CREATED_BY, APPROVED_FLAG, SETTLEMENT_DATE FROM ELW.OFFSHORE_VESSEL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
