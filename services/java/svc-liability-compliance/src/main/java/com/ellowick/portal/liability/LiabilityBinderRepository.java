/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityBinderRepository - generated from the policy administration domain model; maintained by hand since 2015-05-20.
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
 * Component that validates liability binder for the claims handler queue.
 *
 * @author ELW Marine Systems
 * @since 2018-09-22
 */
@Repository
public class LiabilityBinderRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityBinder> MAPPER = (rs, row) -> {
        LiabilityBinder entity = new LiabilityBinder();
        entity.setBinderNo(rs.getString("BINDER_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public LiabilityBinderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityBinder> findByBinderNo(String binderNo) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<LiabilityBinder> findByCargoClass(String cargoClass) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityBinder> findByCargoClass2(String cargoClass) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityBinder> findByPriority(int priority) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityBinder> findByPriority2(int priority) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityBinder> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityBinder> findByPriority3(int priority) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityBinder> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityBinder> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityBinder> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityBinder> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityBinder> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityBinder> findByBinderNo2(String binderNo) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<LiabilityBinder> findByPriority4(int priority) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityBinder> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityBinder> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityBinder> findByPriority5(int priority) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityBinder> findByVoyageRef(String voyageRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityBinder> findByCargoClass3(String cargoClass) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityBinder> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityBinder> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityBinder> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityBinder> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityBinder> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityBinder> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityBinder> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<LiabilityBinder> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityBinder> findByPriority6(int priority) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityBinder> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityBinder> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityBinder> findByCargoClass4(String cargoClass) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<LiabilityBinder> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityBinder> findByBinderNo3(String binderNo) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<LiabilityBinder> findByBinderNo4(String binderNo) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<LiabilityBinder> findByTreatyRef(String treatyRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityBinder> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<LiabilityBinder> findByBinderNo5(String binderNo) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<LiabilityBinder> findByLiabilityRef3(String liabilityRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityBinder> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<LiabilityBinder> findByLiabilityRef4(String liabilityRef) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityBinder> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<LiabilityBinder> findByPriority7(int priority) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<LiabilityBinder> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, LIABILITY_REF, SUM_INSURED, VOYAGE_REF, CARGO_CLASS FROM ELW.LIABILITY_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
