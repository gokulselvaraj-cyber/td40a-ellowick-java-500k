/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullRenewalRepository - generated from the policy administration domain model; maintained by hand since 2002-07-02.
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
 * Component that allocates hull renewal when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2009-03-10
 */
@Repository
public class HullRenewalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullRenewal> MAPPER = (rs, row) -> {
        HullRenewal entity = new HullRenewal();
        entity.setRenewalNo(rs.getString("RENEWAL_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        return entity;
    };

    public HullRenewalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullRenewal> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRenewal> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullRenewal> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullRenewal> findByRenewalNo(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<HullRenewal> findByHullRef(String hullRef) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRenewal> findByRenewalNo2(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<HullRenewal> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullRenewal> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullRenewal> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullRenewal> findByCargoClass(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullRenewal> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullRenewal> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullRenewal> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRenewal> findByInsuredName(String insuredName) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullRenewal> findByPriority(int priority) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRenewal> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRenewal> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRenewal> findByInsuredName2(String insuredName) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullRenewal> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullRenewal> findByPriority2(int priority) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRenewal> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullRenewal> findByCargoClass2(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullRenewal> findByPriority3(int priority) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRenewal> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullRenewal> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRenewal> findByCargoClass3(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullRenewal> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRenewal> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullRenewal> findByPriority4(int priority) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRenewal> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRenewal> findByHullRef2(String hullRef) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRenewal> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRenewal> findByPriority5(int priority) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRenewal> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullRenewal> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRenewal> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRenewal> findByCargoClass4(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullRenewal> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRenewal> findByHullRef3(String hullRef) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRenewal> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullRenewal> findByPriority6(int priority) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRenewal> findByGrossAmount9(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRenewal> findBySettlementDate5(LocalDate settlementDate) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullRenewal> findByRenewalNo3(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<HullRenewal> findByCargoClass5(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullRenewal> findByInsuredName3(String insuredName) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullRenewal> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullRenewal> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullRenewal> findByGrossAmount10(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRenewal> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullRenewal> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<HullRenewal> findByNetAmount8(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<HullRenewal> findByPriority7(int priority) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRenewal> findByPriority8(int priority) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRenewal> findByPriority9(int priority) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRenewal> findByPriority10(int priority) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullRenewal> findBySettlementDate6(LocalDate settlementDate) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullRenewal> findBySettlementDate7(LocalDate settlementDate) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<HullRenewal> findByRenewalNo4(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<HullRenewal> findByHullRef4(String hullRef) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRenewal> findByHullRef5(String hullRef) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRenewal> findByRenewalNo5(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<HullRenewal> findByRenewalNo6(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<HullRenewal> findByHullRef6(String hullRef) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullRenewal> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<HullRenewal> findByInsuredName4(String insuredName) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullRenewal> findByCargoClass6(String cargoClass) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<HullRenewal> findByGrossAmount11(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<HullRenewal> findByInsuredName5(String insuredName) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<HullRenewal> findByNetAmount9(BigDecimal netAmount) {
        String sql = "SELECT RENEWAL_NO, HULL_REF, NET_AMOUNT, PRIORITY, INSURED_NAME FROM ELW.HULL_RENEWAL WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
