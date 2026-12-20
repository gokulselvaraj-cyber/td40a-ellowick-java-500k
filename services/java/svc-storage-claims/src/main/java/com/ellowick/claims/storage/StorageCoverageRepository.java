/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageCoverageRepository - generated from the policy administration domain model; maintained by hand since 2023-11-05.
 */
package com.ellowick.claims.storage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves storage coverage for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 1998-10-21
 */
@Repository
public class StorageCoverageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageCoverage> MAPPER = (rs, row) -> {
        StorageCoverage entity = new StorageCoverage();
        entity.setCoverageNo(rs.getString("COVERAGE_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        return entity;
    };

    public StorageCoverageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageCoverage> findByTreatyRef(String treatyRef) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageCoverage> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageCoverage> findByCoverageNo(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<StorageCoverage> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageCoverage> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<StorageCoverage> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageCoverage> findByQuantity(int quantity) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageCoverage> findByCoverageNo2(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<StorageCoverage> findByContactEmail(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCoverage> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageCoverage> findByVoyageRef(String voyageRef) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageCoverage> findByPerilCode(String perilCode) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageCoverage> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageCoverage> findByPerilCode2(String perilCode) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageCoverage> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageCoverage> findByCoverageNo3(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<StorageCoverage> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageCoverage> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageCoverage> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageCoverage> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageCoverage> findByQuantity2(int quantity) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageCoverage> findByPerilCode3(String perilCode) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageCoverage> findByStorageRef(String storageRef) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageCoverage> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageCoverage> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageCoverage> findByPerilCode4(String perilCode) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageCoverage> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageCoverage> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageCoverage> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageCoverage> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageCoverage> findByContactEmail2(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCoverage> findByContactEmail3(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCoverage> findByContactEmail4(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCoverage> findByPerilCode5(String perilCode) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<StorageCoverage> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<StorageCoverage> findByQuantity3(int quantity) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageCoverage> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageCoverage> findByContactEmail5(String contactEmail) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<StorageCoverage> findByCoverageNo4(String coverageNo) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE COVERAGE_NO = ?";
        return jdbc.query(sql, MAPPER, coverageNo);
    }

    public List<StorageCoverage> findByLienFlag8(boolean lienFlag) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageCoverage> findByQuantity4(int quantity) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<StorageCoverage> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT COVERAGE_NO, STORAGE_REF, TREATY_REF, VOYAGE_REF, PERIL_CODE FROM ELW.STORAGE_COVERAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

}
