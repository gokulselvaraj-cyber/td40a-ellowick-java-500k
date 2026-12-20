/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceDepotRepository - generated from the policy administration domain model; maintained by hand since 2012-02-23.
 */
package com.ellowick.claims.reinsurance;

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
 * Component that validates reinsurance depot when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2003-05-15
 */
@Repository
public class ReinsuranceDepotRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceDepot> MAPPER = (rs, row) -> {
        ReinsuranceDepot entity = new ReinsuranceDepot();
        entity.setDepotNo(rs.getString("DEPOT_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public ReinsuranceDepotRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceDepot> findByDepotNo(String depotNo) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ReinsuranceDepot> findByDepotNo2(String depotNo) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ReinsuranceDepot> findByDepotNo3(String depotNo) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ReinsuranceDepot> findByPerilCode(String perilCode) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceDepot> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceDepot> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceDepot> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceDepot> findByRemarks(String remarks) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceDepot> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceDepot> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceDepot> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceDepot> findByVesselName(String vesselName) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDepot> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceDepot> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceDepot> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceDepot> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceDepot> findByPerilCode2(String perilCode) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<ReinsuranceDepot> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceDepot> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceDepot> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceDepot> findByRemarks2(String remarks) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceDepot> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceDepot> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceDepot> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceDepot> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceDepot> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceDepot> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceDepot> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceDepot> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<ReinsuranceDepot> findByDepotNo4(String depotNo) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ReinsuranceDepot> findByRemarks3(String remarks) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceDepot> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceDepot> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceDepot> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceDepot> findByVesselName2(String vesselName) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDepot> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceDepot> findByVesselName3(String vesselName) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDepot> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceDepot> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceDepot> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceDepot> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceDepot> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceDepot> findByVesselName4(String vesselName) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceDepot> findByDepotNo5(String depotNo) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ReinsuranceDepot> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceDepot> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceDepot> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceDepot> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceDepot> findByRemarks4(String remarks) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ReinsuranceDepot> findByQuantity(int quantity) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceDepot> findByQuantity2(int quantity) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceDepot> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceDepot> findByDepotNo6(String depotNo) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<ReinsuranceDepot> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceDepot> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceDepot> findByQuantity3(int quantity) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceDepot> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ReinsuranceDepot> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceDepot> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceDepot> findByNetAmount8(BigDecimal netAmount) {
        String sql = "SELECT DEPOT_NO, REINSURANCE_REF, LIEN_FLAG, RESERVE_AMOUNT, SURVEYOR_REF FROM ELW.REINSURANCE_DEPOT WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
