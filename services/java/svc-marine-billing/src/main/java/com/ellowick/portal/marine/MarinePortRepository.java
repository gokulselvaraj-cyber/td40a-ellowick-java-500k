/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarinePortRepository - generated from the policy administration domain model; maintained by hand since 2020-10-10.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves marine port after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 2001-03-16
 */
@Repository
public class MarinePortRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarinePort> MAPPER = (rs, row) -> {
        MarinePort entity = new MarinePort();
        entity.setPortNo(rs.getString("PORT_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public MarinePortRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarinePort> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarinePort> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarinePort> findByTreatyRef(String treatyRef) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarinePort> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<MarinePort> findByMarineRef(String marineRef) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarinePort> findByContainerCount(int containerCount) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarinePort> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarinePort> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarinePort> findByContainerCount2(int containerCount) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarinePort> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarinePort> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarinePort> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarinePort> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarinePort> findByMarineRef2(String marineRef) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarinePort> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarinePort> findByContainerCount3(int containerCount) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarinePort> findByContainerCount4(int containerCount) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarinePort> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<MarinePort> findByContainerCount5(int containerCount) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<MarinePort> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarinePort> findByInsuredName(String insuredName) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<MarinePort> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<MarinePort> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT PORT_NO, MARINE_REF, TREATY_REF, PRIORITY, CONTAINER_COUNT FROM ELW.MARINE_PORT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
