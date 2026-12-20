/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreAllocationRepository - generated from the policy administration domain model; maintained by hand since 2019-01-24.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on offshore allocation when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2020-09-08
 */
@Repository
public class OffshoreAllocationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreAllocation> MAPPER = (rs, row) -> {
        OffshoreAllocation entity = new OffshoreAllocation();
        entity.setAllocationNo(rs.getString("ALLOCATION_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public OffshoreAllocationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreAllocation> findByInsuredName(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreAllocation> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreAllocation> findByAllocationNo(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<OffshoreAllocation> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreAllocation> findByRemarks(String remarks) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreAllocation> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreAllocation> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreAllocation> findByBrokerRef(String brokerRef) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreAllocation> findByStatusCode(String statusCode) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreAllocation> findByAllocationNo2(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<OffshoreAllocation> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreAllocation> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreAllocation> findByRemarks2(String remarks) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreAllocation> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreAllocation> findByAllocationNo3(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<OffshoreAllocation> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreAllocation> findByStatusCode2(String statusCode) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreAllocation> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreAllocation> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreAllocation> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreAllocation> findByAllocationNo4(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<OffshoreAllocation> findByInsuredName2(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreAllocation> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreAllocation> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreAllocation> findByInsuredName3(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreAllocation> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreAllocation> findByInsuredName4(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreAllocation> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreAllocation> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreAllocation> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreAllocation> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreAllocation> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<OffshoreAllocation> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreAllocation> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreAllocation> findByStatusCode3(String statusCode) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreAllocation> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreAllocation> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreAllocation> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreAllocation> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreAllocation> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreAllocation> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<OffshoreAllocation> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreAllocation> findByRemarks3(String remarks) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreAllocation> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreAllocation> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreAllocation> findByRemarks4(String remarks) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<OffshoreAllocation> findByInsuredName5(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreAllocation> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreAllocation> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreAllocation> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreAllocation> findByInsuredName6(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreAllocation> findByInsuredName7(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreAllocation> findByInsuredName8(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreAllocation> findByAllocationNo5(String allocationNo) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE ALLOCATION_NO = ?";
        return jdbc.query(sql, MAPPER, allocationNo);
    }

    public List<OffshoreAllocation> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<OffshoreAllocation> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<OffshoreAllocation> findByInsuredName9(String insuredName) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreAllocation> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<OffshoreAllocation> findByRemarks5(String remarks) {
        String sql = "SELECT ALLOCATION_NO, OFFSHORE_REF, REMARKS, LIEN_FLAG, BROKER_REF FROM ELW.OFFSHORE_ALLOCATION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
