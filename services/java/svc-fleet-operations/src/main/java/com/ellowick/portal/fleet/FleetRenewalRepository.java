/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * FleetRenewalRepository - generated from the policy administration domain model; maintained by hand since 2017-01-07.
 */
package com.ellowick.portal.fleet;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens fleet renewal when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2020-05-22
 */
@Repository
public class FleetRenewalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<FleetRenewal> MAPPER = (rs, row) -> {
        FleetRenewal entity = new FleetRenewal();
        entity.setRenewalNo(rs.getString("RENEWAL_NO"));
        entity.setFleetRef(rs.getString("FLEET_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        return entity;
    };

    public FleetRenewalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<FleetRenewal> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetRenewal> findByVoyageRef(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetRenewal> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetRenewal> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetRenewal> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetRenewal> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetRenewal> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetRenewal> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetRenewal> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetRenewal> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetRenewal> findBySettlementDate2(LocalDate settlementDate) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetRenewal> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetRenewal> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetRenewal> findByQuantity(int quantity) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRenewal> findByQuantity2(int quantity) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRenewal> findByQuantity3(int quantity) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRenewal> findByRenewalNo(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<FleetRenewal> findByRenewalNo2(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<FleetRenewal> findByFleetRef(String fleetRef) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRenewal> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetRenewal> findBySettlementDate3(LocalDate settlementDate) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetRenewal> findByQuantity4(int quantity) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRenewal> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetRenewal> findByQuantity5(int quantity) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRenewal> findByInsuredName(String insuredName) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetRenewal> findByContainerCount(int containerCount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetRenewal> findByInsuredName2(String insuredName) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetRenewal> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetRenewal> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetRenewal> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetRenewal> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetRenewal> findByRenewalNo3(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<FleetRenewal> findByRenewalNo4(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<FleetRenewal> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetRenewal> findByFleetRef2(String fleetRef) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRenewal> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetRenewal> findByContainerCount2(int containerCount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetRenewal> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetRenewal> findByQuantity6(int quantity) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRenewal> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetRenewal> findByCurrencyCode7(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetRenewal> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetRenewal> findByQuantity7(int quantity) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRenewal> findByFleetRef3(String fleetRef) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE FLEET_REF = ?";
        return jdbc.query(sql, MAPPER, fleetRef);
    }

    public List<FleetRenewal> findByVoyageRef6(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetRenewal> findByContainerCount3(int containerCount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetRenewal> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetRenewal> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetRenewal> findByCurrencyCode8(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetRenewal> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetRenewal> findByVoyageRef7(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<FleetRenewal> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<FleetRenewal> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetRenewal> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<FleetRenewal> findByContainerCount4(int containerCount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetRenewal> findByCurrencyCode9(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<FleetRenewal> findByQuantity8(int quantity) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRenewal> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetRenewal> findBySettlementDate4(LocalDate settlementDate) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<FleetRenewal> findByContainerCount5(int containerCount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetRenewal> findByContainerCount6(int containerCount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetRenewal> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetRenewal> findByInsuredName3(String insuredName) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<FleetRenewal> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<FleetRenewal> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<FleetRenewal> findByQuantity9(int quantity) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<FleetRenewal> findByContainerCount7(int containerCount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<FleetRenewal> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<FleetRenewal> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<FleetRenewal> findByCurrencyCode10(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, FLEET_REF, CURRENCY_CODE, CONTAINER_COUNT, EFFECTIVE_DATE FROM ELW.FLEET_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

}
