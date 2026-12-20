/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandVesselRepository - generated from the policy administration domain model; maintained by hand since 2014-11-25.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that re-rates inland vessel for sanction screening.
 *
 * @author ELW Marine Systems
 * @since 2023-10-15
 */
@Repository
public class InlandVesselRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandVessel> MAPPER = (rs, row) -> {
        InlandVessel entity = new InlandVessel();
        entity.setVesselNo(rs.getString("VESSEL_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public InlandVesselRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandVessel> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandVessel> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandVessel> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandVessel> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandVessel> findByPriority(int priority) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandVessel> findByPriority2(int priority) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandVessel> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandVessel> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandVessel> findByPriority3(int priority) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandVessel> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandVessel> findByPriority4(int priority) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandVessel> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandVessel> findByInlandRef(String inlandRef) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandVessel> findByVesselNo(String vesselNo) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<InlandVessel> findByPriority5(int priority) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandVessel> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandVessel> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandVessel> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandVessel> findByPriority6(int priority) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandVessel> findByVesselNo2(String vesselNo) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<InlandVessel> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandVessel> findByPriority7(int priority) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandVessel> findByVesselNo3(String vesselNo) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<InlandVessel> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandVessel> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandVessel> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandVessel> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandVessel> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandVessel> findByInlandRef2(String inlandRef) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandVessel> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandVessel> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandVessel> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandVessel> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandVessel> findByPriority8(int priority) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<InlandVessel> findByInlandRef3(String inlandRef) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandVessel> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandVessel> findByVesselNo4(String vesselNo) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<InlandVessel> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandVessel> findByInlandRef4(String inlandRef) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandVessel> findByInlandRef5(String inlandRef) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandVessel> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandVessel> findByVesselNo5(String vesselNo) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<InlandVessel> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandVessel> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandVessel> findByVesselNo6(String vesselNo) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE VESSEL_NO = ?";
        return jdbc.query(sql, MAPPER, vesselNo);
    }

    public List<InlandVessel> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT VESSEL_NO, INLAND_REF, RESERVE_AMOUNT, PORT_OF_LOADING, SUM_INSURED FROM ELW.INLAND_VESSEL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

}
