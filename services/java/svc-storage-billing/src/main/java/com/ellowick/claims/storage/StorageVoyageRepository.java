/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * StorageVoyageRepository - generated from the policy administration domain model; maintained by hand since 1999-03-09.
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
 * Component that validates storage voyage when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 1997-05-15
 */
@Repository
public class StorageVoyageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<StorageVoyage> MAPPER = (rs, row) -> {
        StorageVoyage entity = new StorageVoyage();
        entity.setVoyageNo(rs.getString("VOYAGE_NO"));
        entity.setStorageRef(rs.getString("STORAGE_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public StorageVoyageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<StorageVoyage> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageVoyage> findByLineCount(int lineCount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageVoyage> findByStorageRef(String storageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVoyage> findByInsuredName(String insuredName) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageVoyage> findByLineCount2(int lineCount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageVoyage> findByVoyageNo(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<StorageVoyage> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageVoyage> findByVoyageRef(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVoyage> findByVoyageNo2(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<StorageVoyage> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageVoyage> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageVoyage> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageVoyage> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageVoyage> findByStorageRef2(String storageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVoyage> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVoyage> findByStorageRef3(String storageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVoyage> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVoyage> findByVoyageNo3(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<StorageVoyage> findByStorageRef4(String storageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVoyage> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVoyage> findByLineCount3(int lineCount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageVoyage> findByInsuredName2(String insuredName) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageVoyage> findByLineCount4(int lineCount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageVoyage> findByVoyageNo4(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<StorageVoyage> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVoyage> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVoyage> findByLineCount5(int lineCount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageVoyage> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageVoyage> findByVoyageRef7(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVoyage> findByStorageRef5(String storageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVoyage> findByVoyageNo5(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<StorageVoyage> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageVoyage> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageVoyage> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageVoyage> findByStorageRef6(String storageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVoyage> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageVoyage> findByInsuredName3(String insuredName) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageVoyage> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageVoyage> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageVoyage> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageVoyage> findByVoyageRef8(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVoyage> findByVoyageRef9(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVoyage> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<StorageVoyage> findByLineCount6(int lineCount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageVoyage> findByVoyageNo6(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<StorageVoyage> findByLineCount7(int lineCount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageVoyage> findByVoyageRef10(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVoyage> findByVoyageNo7(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<StorageVoyage> findByVoyageNo8(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<StorageVoyage> findByStorageRef7(String storageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE STORAGE_REF = ?";
        return jdbc.query(sql, MAPPER, storageRef);
    }

    public List<StorageVoyage> findByLineCount8(int lineCount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageVoyage> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageVoyage> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageVoyage> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<StorageVoyage> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageVoyage> findByInsuredName4(String insuredName) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<StorageVoyage> findByVoyageNo9(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<StorageVoyage> findByLineCount9(int lineCount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<StorageVoyage> findByVoyageRef11(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVoyage> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<StorageVoyage> findByVoyageRef12(String voyageRef) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<StorageVoyage> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<StorageVoyage> findByVoyageNo10(String voyageNo) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE VOYAGE_NO = ?";
        return jdbc.query(sql, MAPPER, voyageNo);
    }

    public List<StorageVoyage> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT VOYAGE_NO, STORAGE_REF, APPROVED_FLAG, DEDUCTIBLE_AMOUNT, INSURED_NAME FROM ELW.STORAGE_VOYAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

}
