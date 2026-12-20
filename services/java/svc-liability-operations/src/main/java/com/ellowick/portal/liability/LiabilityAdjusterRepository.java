/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityAdjusterRepository - generated from the policy administration domain model; maintained by hand since 1996-04-14.
 */
package com.ellowick.portal.liability;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches liability adjuster when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2014-11-26
 */
@Repository
public class LiabilityAdjusterRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityAdjuster> MAPPER = (rs, row) -> {
        LiabilityAdjuster entity = new LiabilityAdjuster();
        entity.setAdjusterNo(rs.getString("ADJUSTER_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public LiabilityAdjusterRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityAdjuster> findByVoyageRef(String voyageRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityAdjuster> findByPerilCode(String perilCode) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityAdjuster> findByAdjusterNo(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<LiabilityAdjuster> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByAdjusterNo2(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<LiabilityAdjuster> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAdjuster> findByAdjusterNo3(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<LiabilityAdjuster> findByCreatedBy(String createdBy) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityAdjuster> findByLineCount(int lineCount) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityAdjuster> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByLineCount2(int lineCount) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityAdjuster> findByPerilCode2(String perilCode) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityAdjuster> findByPerilCode3(String perilCode) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityAdjuster> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAdjuster> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAdjuster> findByCreatedBy2(String createdBy) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityAdjuster> findByAdjusterNo4(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<LiabilityAdjuster> findByCreatedBy3(String createdBy) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityAdjuster> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByAdjusterNo5(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<LiabilityAdjuster> findByCreatedBy4(String createdBy) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityAdjuster> findByQuantity(int quantity) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityAdjuster> findByRemarks(String remarks) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityAdjuster> findByAdjusterNo6(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<LiabilityAdjuster> findByCreatedBy5(String createdBy) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityAdjuster> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityAdjuster> findByPerilCode4(String perilCode) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityAdjuster> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityAdjuster> findByPerilCode5(String perilCode) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityAdjuster> findByRemarks2(String remarks) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityAdjuster> findByQuantity2(int quantity) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityAdjuster> findByRemarks3(String remarks) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityAdjuster> findByAdjusterNo7(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<LiabilityAdjuster> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByPerilCode6(String perilCode) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<LiabilityAdjuster> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityAdjuster> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAdjuster> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByAdjusterNo8(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<LiabilityAdjuster> findByRemarks4(String remarks) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityAdjuster> findByLienFlag8(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByAdjusterNo9(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<LiabilityAdjuster> findByCreatedBy6(String createdBy) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<LiabilityAdjuster> findByLiabilityRef5(String liabilityRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAdjuster> findByQuantity3(int quantity) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityAdjuster> findByRemarks5(String remarks) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityAdjuster> findByLienFlag9(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByLineCount3(int lineCount) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityAdjuster> findByQuantity4(int quantity) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityAdjuster> findByLienFlag10(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByLiabilityRef6(String liabilityRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAdjuster> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityAdjuster> findByQuantity5(int quantity) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityAdjuster> findByLiabilityRef7(String liabilityRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityAdjuster> findByRemarks6(String remarks) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityAdjuster> findByLienFlag11(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByRemarks7(String remarks) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityAdjuster> findByLineCount4(int lineCount) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityAdjuster> findByLienFlag12(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByAdjusterNo10(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<LiabilityAdjuster> findByQuantity6(int quantity) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityAdjuster> findByLienFlag13(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityAdjuster> findByLienFlag14(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityAdjuster> findByQuantity7(int quantity) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<LiabilityAdjuster> findByLineCount5(int lineCount) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityAdjuster> findByLienFlag15(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, LIABILITY_REF, VOYAGE_REF, LIEN_FLAG, LINE_COUNT FROM ELW.LIABILITY_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

}
