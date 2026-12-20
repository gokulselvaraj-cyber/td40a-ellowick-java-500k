/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullDepotRepository - generated from the policy administration domain model; maintained by hand since 1998-03-18.
 */
package com.ellowick.claims.hull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles hull depot when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2024-02-10
 */
@Repository
public class HullDepotRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullDepot> MAPPER = (rs, row) -> {
        HullDepot entity = new HullDepot();
        entity.setDepotNo(rs.getString("DEPOT_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        return entity;
    };

    public HullDepotRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullDepot> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullDepot> findByRemarks(String remarks) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullDepot> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullDepot> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullDepot> findByHullRef(String hullRef) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDepot> findByDepotNo(String depotNo) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<HullDepot> findByRemarks2(String remarks) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullDepot> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullDepot> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullDepot> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDepot> findByContactEmail(String contactEmail) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullDepot> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDepot> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDepot> findByRemarks3(String remarks) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullDepot> findByHullRef2(String hullRef) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDepot> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullDepot> findByRemarks4(String remarks) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullDepot> findByRemarks5(String remarks) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullDepot> findByDepotNo2(String depotNo) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<HullDepot> findByHullRef3(String hullRef) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDepot> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDepot> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullDepot> findByHullRef4(String hullRef) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDepot> findByDepotNo3(String depotNo) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE DEPOT_NO = ?";
        return jdbc.query(sql, MAPPER, depotNo);
    }

    public List<HullDepot> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDepot> findByContactEmail2(String contactEmail) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullDepot> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullDepot> findByPerilCode(String perilCode) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullDepot> findByContactEmail3(String contactEmail) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullDepot> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDepot> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullDepot> findByHullRef5(String hullRef) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullDepot> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDepot> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<HullDepot> findByQuantity(int quantity) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullDepot> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<HullDepot> findByDeductibleAmount9(BigDecimal deductibleAmount) {
        String sql = "SELECT DEPOT_NO, HULL_REF, PORT_OF_DISCHARGE, REMARKS, QUANTITY FROM ELW.HULL_DEPOT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

}
