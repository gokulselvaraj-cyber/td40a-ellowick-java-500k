/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreCommissionRepository - generated from the policy administration domain model; maintained by hand since 2020-03-25.
 */
package com.ellowick.claims.offshore;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates offshore commission for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2022-09-09
 */
@Repository
public class OffshoreCommissionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreCommission> MAPPER = (rs, row) -> {
        OffshoreCommission entity = new OffshoreCommission();
        entity.setCommissionNo(rs.getString("COMMISSION_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        return entity;
    };

    public OffshoreCommissionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreCommission> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCommission> findByLineCount(int lineCount) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreCommission> findByCommissionNo(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<OffshoreCommission> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreCommission> findByLineCount2(int lineCount) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreCommission> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreCommission> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreCommission> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreCommission> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreCommission> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreCommission> findByCommissionNo2(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<OffshoreCommission> findByLineCount3(int lineCount) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<OffshoreCommission> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCommission> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreCommission> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreCommission> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreCommission> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreCommission> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCommission> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreCommission> findByCommissionNo3(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<OffshoreCommission> findByCommissionNo4(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<OffshoreCommission> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreCommission> findByTreatyRef(String treatyRef) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreCommission> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreCommission> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreCommission> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreCommission> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreCommission> findByCommissionNo5(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<OffshoreCommission> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreCommission> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreCommission> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreCommission> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<OffshoreCommission> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreCommission> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreCommission> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreCommission> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<OffshoreCommission> findByCommissionNo6(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<OffshoreCommission> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<OffshoreCommission> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreCommission> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreCommission> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreCommission> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT COMMISSION_NO, OFFSHORE_REF, DEDUCTIBLE_AMOUNT, CREATED_TS, UPDATED_TS FROM ELW.OFFSHORE_COMMISSION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

}
