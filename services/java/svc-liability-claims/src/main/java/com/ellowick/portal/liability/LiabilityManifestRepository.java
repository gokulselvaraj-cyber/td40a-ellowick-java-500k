/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityManifestRepository - generated from the policy administration domain model; maintained by hand since 2001-10-22.
 */
package com.ellowick.portal.liability;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that posts liability manifest when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2002-05-03
 */
@Repository
public class LiabilityManifestRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityManifest> MAPPER = (rs, row) -> {
        LiabilityManifest entity = new LiabilityManifest();
        entity.setManifestNo(rs.getString("MANIFEST_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setVesselName(rs.getString("VESSEL_NAME"));
        return entity;
    };

    public LiabilityManifestRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityManifest> findByCargoClass(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityManifest> findByCargoClass2(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityManifest> findByPerilCode(String perilCode) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityManifest> findByVesselName(String vesselName) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityManifest> findByPerilCode2(String perilCode) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityManifest> findByVesselName2(String vesselName) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityManifest> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityManifest> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityManifest> findByVesselName3(String vesselName) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityManifest> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityManifest> findByManifestNo(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<LiabilityManifest> findByPriority(int priority) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityManifest> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityManifest> findByCargoClass3(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityManifest> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityManifest> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityManifest> findByCargoClass4(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityManifest> findByPerilCode3(String perilCode) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityManifest> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityManifest> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityManifest> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityManifest> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityManifest> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityManifest> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityManifest> findByCountryCode(String countryCode) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityManifest> findByCountryCode2(String countryCode) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityManifest> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityManifest> findByPerilCode4(String perilCode) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityManifest> findByManifestNo2(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<LiabilityManifest> findByManifestNo3(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<LiabilityManifest> findByCargoClass5(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityManifest> findByVesselName4(String vesselName) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityManifest> findByCargoClass6(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityManifest> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityManifest> findByCountryCode3(String countryCode) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityManifest> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityManifest> findByCargoClass7(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityManifest> findByManifestNo4(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<LiabilityManifest> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityManifest> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityManifest> findByVesselName5(String vesselName) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityManifest> findByVesselName6(String vesselName) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityManifest> findByVesselName7(String vesselName) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityManifest> findByPerilCode5(String perilCode) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityManifest> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityManifest> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityManifest> findByVesselName8(String vesselName) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<LiabilityManifest> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityManifest> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<LiabilityManifest> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityManifest> findByCargoClass8(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityManifest> findByCountryCode4(String countryCode) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<LiabilityManifest> findByPerilCode6(String perilCode) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityManifest> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityManifest> findByManifestNo5(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<LiabilityManifest> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityManifest> findByManifestNo6(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<LiabilityManifest> findByPerilCode7(String perilCode) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityManifest> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityManifest> findByManifestNo7(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<LiabilityManifest> findByCargoClass9(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityManifest> findByPerilCode8(String perilCode) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityManifest> findByPriority2(int priority) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityManifest> findByManifestNo8(String manifestNo) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE MANIFEST_NO = ?";
        return jdbc.query(sql, MAPPER, manifestNo);
    }

    public List<LiabilityManifest> findByCargoClass10(String cargoClass) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityManifest> findByPortOfLoading7(String portOfLoading) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<LiabilityManifest> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT MANIFEST_NO, LIABILITY_REF, PORT_OF_LOADING, PRIORITY, COUNTRY_CODE FROM ELW.LIABILITY_MANIFEST WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

}
