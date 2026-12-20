/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceCarrierRepository - generated from the policy administration domain model; maintained by hand since 2014-09-26.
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
 * Component that posts reinsurance carrier for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2015-12-14
 */
@Repository
public class ReinsuranceCarrierRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceCarrier> MAPPER = (rs, row) -> {
        ReinsuranceCarrier entity = new ReinsuranceCarrier();
        entity.setCarrierNo(rs.getString("CARRIER_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public ReinsuranceCarrierRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceCarrier> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceCarrier> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceCarrier> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceCarrier> findByCarrierNo(String carrierNo) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<ReinsuranceCarrier> findByTreatyRef(String treatyRef) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceCarrier> findByCarrierNo2(String carrierNo) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<ReinsuranceCarrier> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceCarrier> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceCarrier> findByCreatedBy(String createdBy) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceCarrier> findByCargoClass(String cargoClass) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceCarrier> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceCarrier> findByCargoClass2(String cargoClass) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceCarrier> findByCarrierNo3(String carrierNo) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<ReinsuranceCarrier> findByVoyageRef(String voyageRef) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ReinsuranceCarrier> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceCarrier> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceCarrier> findByCargoClass3(String cargoClass) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<ReinsuranceCarrier> findByRemarks(String remarks) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceCarrier> findByCarrierNo4(String carrierNo) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<ReinsuranceCarrier> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceCarrier> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceCarrier> findByCarrierNo5(String carrierNo) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE CARRIER_NO = ?";
        return jdbc.query(sql, MAPPER, carrierNo);
    }

    public List<ReinsuranceCarrier> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT CARRIER_NO, REINSURANCE_REF, TREATY_REF, REMARKS, CARGO_CLASS FROM ELW.REINSURANCE_CARRIER WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

}
