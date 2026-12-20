/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullAccumulationRepository - generated from the policy administration domain model; maintained by hand since 2014-03-02.
 */
package com.ellowick.portal.hull;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates hull accumulation for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 1996-01-26
 */
@Repository
public class HullAccumulationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullAccumulation> MAPPER = (rs, row) -> {
        HullAccumulation entity = new HullAccumulation();
        entity.setAccumulationNo(rs.getString("ACCUMULATION_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public HullAccumulationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullAccumulation> findByHullRef(String hullRef) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullAccumulation> findByRemarks(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByAccumulationNo(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<HullAccumulation> findByContactEmail(String contactEmail) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullAccumulation> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullAccumulation> findByRemarks2(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullAccumulation> findByVoyageRef(String voyageRef) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullAccumulation> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullAccumulation> findByAccumulationNo2(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<HullAccumulation> findByRemarks3(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByVesselName(String vesselName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullAccumulation> findByAccumulationNo3(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<HullAccumulation> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullAccumulation> findByRemarks4(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByContactEmail2(String contactEmail) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullAccumulation> findByInsuredName(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullAccumulation> findByVesselName2(String vesselName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullAccumulation> findByAccumulationNo4(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<HullAccumulation> findByInsuredName2(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullAccumulation> findByAccumulationNo5(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<HullAccumulation> findByRemarks5(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByInsuredName3(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullAccumulation> findByHullRef2(String hullRef) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullAccumulation> findByRemarks6(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullAccumulation> findByVesselName3(String vesselName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullAccumulation> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullAccumulation> findByHullRef3(String hullRef) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullAccumulation> findByRemarks7(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullAccumulation> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullAccumulation> findByVesselName4(String vesselName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullAccumulation> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullAccumulation> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullAccumulation> findByContactEmail3(String contactEmail) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullAccumulation> findByRemarks8(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByRemarks9(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByInsuredName4(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullAccumulation> findByVesselName5(String vesselName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullAccumulation> findByAccumulationNo6(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<HullAccumulation> findByRemarks10(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByRemarks11(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByInsuredName5(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullAccumulation> findByHullRef4(String hullRef) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullAccumulation> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<HullAccumulation> findByHullRef5(String hullRef) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullAccumulation> findByRemarks12(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<HullAccumulation> findByHullRef6(String hullRef) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullAccumulation> findByInsuredName6(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullAccumulation> findByAccumulationNo7(String accumulationNo) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE ACCUMULATION_NO = ?";
        return jdbc.query(sql, MAPPER, accumulationNo);
    }

    public List<HullAccumulation> findByInsuredName7(String insuredName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullAccumulation> findByVesselName6(String vesselName) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullAccumulation> findByRemarks13(String remarks) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<HullAccumulation> findByContactEmail4(String contactEmail) {
        String sql = "SELECT ACCUMULATION_NO, HULL_REF, INSURED_NAME, VESSEL_NAME, PORT_OF_DISCHARGE FROM ELW.HULL_ACCUMULATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
