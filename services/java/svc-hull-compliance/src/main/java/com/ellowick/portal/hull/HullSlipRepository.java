/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullSlipRepository - generated from the policy administration domain model; maintained by hand since 1994-04-20.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that allocates hull slip when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2011-11-06
 */
@Repository
public class HullSlipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullSlip> MAPPER = (rs, row) -> {
        HullSlip entity = new HullSlip();
        entity.setSlipNo(rs.getString("SLIP_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        return entity;
    };

    public HullSlipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullSlip> findByPerilCode(String perilCode) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullSlip> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullSlip> findByPerilCode2(String perilCode) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullSlip> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullSlip> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullSlip> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullSlip> findByQuantity(int quantity) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullSlip> findByQuantity2(int quantity) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullSlip> findByPerilCode3(String perilCode) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullSlip> findByTreatyRef(String treatyRef) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullSlip> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullSlip> findByHullRef(String hullRef) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullSlip> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullSlip> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullSlip> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullSlip> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullSlip> findByHullRef2(String hullRef) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullSlip> findByLineCount(int lineCount) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullSlip> findByHullRef3(String hullRef) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullSlip> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullSlip> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullSlip> findByHullRef4(String hullRef) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullSlip> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullSlip> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullSlip> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullSlip> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullSlip> findByContainerCount(int containerCount) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullSlip> findByRatePct5(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullSlip> findByRatePct6(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullSlip> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullSlip> findByRatePct7(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullSlip> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullSlip> findByQuantity3(int quantity) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullSlip> findBySlipNo(String slipNo) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<HullSlip> findByContainerCount2(int containerCount) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullSlip> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullSlip> findByHullRef5(String hullRef) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullSlip> findByPerilCode4(String perilCode) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullSlip> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullSlip> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullSlip> findByContainerCount3(int containerCount) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullSlip> findBySlipNo2(String slipNo) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<HullSlip> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullSlip> findByPerilCode5(String perilCode) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullSlip> findByQuantity4(int quantity) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullSlip> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullSlip> findByQuantity5(int quantity) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullSlip> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullSlip> findByQuantity6(int quantity) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullSlip> findByRatePct8(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullSlip> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullSlip> findByPerilCode6(String perilCode) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullSlip> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<HullSlip> findByLineCount2(int lineCount) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullSlip> findByContainerCount4(int containerCount) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullSlip> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullSlip> findByLineCount3(int lineCount) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullSlip> findByContainerCount5(int containerCount) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullSlip> findByRatePct9(BigDecimal ratePct) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<HullSlip> findByPerilCode7(String perilCode) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<HullSlip> findByQuantity7(int quantity) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullSlip> findByEffectiveDate8(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullSlip> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<HullSlip> findBySlipNo3(String slipNo) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<HullSlip> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<HullSlip> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullSlip> findByEffectiveDate9(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<HullSlip> findByEffectiveDate10(LocalDate effectiveDate) {
        String sql = "SELECT SLIP_NO, HULL_REF, PERIL_CODE, LINE_COUNT, APPROVED_FLAG FROM ELW.HULL_SLIP WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

}
