/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandAllocationRepository - generated from the policy administration domain model; maintained by hand since 2004-06-23.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that flags inland allocation for the quarter-end accrual.
 *
 * @author ELW Marine Systems
 * @since 1997-11-03
 */
@Repository
public class InlandAllocationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandAllocation> MAPPER = (rs, row) -> {
        InlandAllocation entity = new InlandAllocation();
        entity.setAllocationNo(rs.getString("ALLOCATION_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public InlandAllocationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandAllocation> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAllocation> findByAllocationNo(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<InlandAllocation> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandAllocation> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandAllocation> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandAllocation> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAllocation> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandAllocation> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandAllocation> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAllocation> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandAllocation> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandAllocation> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAllocation> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandAllocation> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandAllocation> findByContainerCount(int containerCount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandAllocation> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandAllocation> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandAllocation> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandAllocation> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAllocation> findByInlandRef(String inlandRef) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandAllocation> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandAllocation> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandAllocation> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandAllocation> findByInlandRef2(String inlandRef) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandAllocation> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandAllocation> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAllocation> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAllocation> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandAllocation> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandAllocation> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAllocation> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAllocation> findByContainerCount2(int containerCount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandAllocation> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAllocation> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandAllocation> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAllocation> findByInlandRef3(String inlandRef) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandAllocation> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAllocation> findByAllocationNo2(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<InlandAllocation> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandAllocation> findByInlandRef4(String inlandRef) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandAllocation> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandAllocation> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAllocation> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandAllocation> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandAllocation> findByAllocationNo3(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<InlandAllocation> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandAllocation> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandAllocation> findByCancelledFlag8(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandAllocation> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAllocation> findByAllocationNo4(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<InlandAllocation> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAllocation> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<InlandAllocation> findByEffectiveDate8(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAllocation> findByCancelledFlag9(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandAllocation> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandAllocation> findByEffectiveDate9(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAllocation> findByContainerCount3(int containerCount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandAllocation> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandAllocation> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandAllocation> findByDeductibleAmount9(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAllocation> findByDeductibleAmount10(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAllocation> findByDeductibleAmount11(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAllocation> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandAllocation> findByContainerCount4(int containerCount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandAllocation> findByDeductibleAmount12(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandAllocation> findByEffectiveDate10(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAllocation> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandAllocation> findByContainerCount5(int containerCount) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandAllocation> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<InlandAllocation> findByEffectiveDate11(LocalDate effectiveDate) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<InlandAllocation> findByCancelledFlag10(boolean cancelledFlag) {
        String sql = "SELECT ALLOCATION_NO, INLAND_REF, DEDUCTIBLE_AMOUNT, LIEN_FLAG, GROSS_WEIGHT_KG FROM ELW.INLAND_ALLOCATION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
