/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceBinderRepository - generated from the policy administration domain model; maintained by hand since 1995-09-26.
 */
package com.ellowick.portal.reinsurance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that enriches reinsurance binder once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2005-09-15
 */
@Repository
public class ReinsuranceBinderRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceBinder> MAPPER = (rs, row) -> {
        ReinsuranceBinder entity = new ReinsuranceBinder();
        entity.setBinderNo(rs.getString("BINDER_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        return entity;
    };

    public ReinsuranceBinderRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceBinder> findByBrokerRef(String brokerRef) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceBinder> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceBinder> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceBinder> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceBinder> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceBinder> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceBinder> findByQuantity(int quantity) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceBinder> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceBinder> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceBinder> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceBinder> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceBinder> findByContactEmail(String contactEmail) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceBinder> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceBinder> findByQuantity2(int quantity) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceBinder> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceBinder> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceBinder> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceBinder> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceBinder> findByQuantity3(int quantity) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceBinder> findByGrossWeightKg(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceBinder> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceBinder> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceBinder> findByTaxAmount7(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceBinder> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceBinder> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceBinder> findByBinderNo(String binderNo) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<ReinsuranceBinder> findByQuantity4(int quantity) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceBinder> findByContactEmail2(String contactEmail) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceBinder> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceBinder> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceBinder> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceBinder> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceBinder> findByQuantity5(int quantity) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceBinder> findByGrossWeightKg2(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceBinder> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceBinder> findByBinderNo2(String binderNo) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<ReinsuranceBinder> findByTaxAmount8(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceBinder> findByTaxAmount9(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceBinder> findByNetAmount7(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceBinder> findByNetAmount8(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceBinder> findByBinderNo3(String binderNo) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE BINDER_NO = ?";
        return jdbc.query(sql, MAPPER, binderNo);
    }

    public List<ReinsuranceBinder> findByBrokerRef8(String brokerRef) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceBinder> findByNetAmount9(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceBinder> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceBinder> findByGrossWeightKg3(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceBinder> findByContactEmail3(String contactEmail) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceBinder> findByQuantity6(int quantity) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceBinder> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceBinder> findByGrossWeightKg4(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceBinder> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceBinder> findByQuantity7(int quantity) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceBinder> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceBinder> findByTaxAmount10(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceBinder> findByNetAmount10(BigDecimal netAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceBinder> findByContactEmail4(String contactEmail) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceBinder> findByGrossWeightKg5(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceBinder> findByTaxAmount11(BigDecimal taxAmount) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceBinder> findByQuantity8(int quantity) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ReinsuranceBinder> findByGrossWeightKg6(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

    public List<ReinsuranceBinder> findByContactEmail5(String contactEmail) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceBinder> findByGrossWeightKg7(BigDecimal grossWeightKg) {
        String sql = "SELECT BINDER_NO, REINSURANCE_REF, GROSS_AMOUNT, BROKER_REF, QUANTITY FROM ELW.REINSURANCE_BINDER WHERE GROSS_WEIGHT_KG = ?";
        return jdbc.query(sql, MAPPER, grossWeightKg);
    }

}
