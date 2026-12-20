/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineTreatyRepository - generated from the policy administration domain model; maintained by hand since 2012-03-11.
 */
package com.ellowick.portal.marine;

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
 * Component that reports on marine treaty so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2001-01-16
 */
@Repository
public class MarineTreatyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineTreaty> MAPPER = (rs, row) -> {
        MarineTreaty entity = new MarineTreaty();
        entity.setTreatyNo(rs.getString("TREATY_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public MarineTreatyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineTreaty> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineTreaty> findByTreatyNo(String treatyNo) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<MarineTreaty> findByMarineRef(String marineRef) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTreaty> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineTreaty> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTreaty> findByMarineRef2(String marineRef) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTreaty> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTreaty> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineTreaty> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineTreaty> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineTreaty> findByMarineRef3(String marineRef) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTreaty> findByVoyageRef(String voyageRef) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineTreaty> findByPriority(int priority) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineTreaty> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTreaty> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineTreaty> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTreaty> findByPriority2(int priority) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineTreaty> findByContactEmail(String contactEmail) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineTreaty> findByMarineRef4(String marineRef) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTreaty> findByPriority3(int priority) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineTreaty> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTreaty> findByRemarks(String remarks) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineTreaty> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineTreaty> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTreaty> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineTreaty> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineTreaty> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTreaty> findByTreatyNo2(String treatyNo) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<MarineTreaty> findByPriority4(int priority) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineTreaty> findByMarineRef5(String marineRef) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTreaty> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineTreaty> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineTreaty> findByMarineRef6(String marineRef) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTreaty> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineTreaty> findByPriority5(int priority) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineTreaty> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineTreaty> findByPriority6(int priority) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineTreaty> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<MarineTreaty> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineTreaty> findByRemarks2(String remarks) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineTreaty> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineTreaty> findByTreatyNo3(String treatyNo) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<MarineTreaty> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineTreaty> findByMarineRef7(String marineRef) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTreaty> findByTreatyNo4(String treatyNo) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE TREATY_NO = ?";
        return jdbc.query(sql, MAPPER, treatyNo);
    }

    public List<MarineTreaty> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<MarineTreaty> findByMarineRef8(String marineRef) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTreaty> findByNetAmount8(BigDecimal netAmount) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTreaty> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineTreaty> findByMarineRef9(String marineRef) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTreaty> findByNetAmount9(BigDecimal netAmount) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineTreaty> findByRemarks3(String remarks) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineTreaty> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<MarineTreaty> findByMarineRef10(String marineRef) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineTreaty> findByPriority7(int priority) {
        String sql = "SELECT TREATY_NO, MARINE_REF, REMARKS, PRIORITY, NET_AMOUNT FROM ELW.MARINE_TREATY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

}
