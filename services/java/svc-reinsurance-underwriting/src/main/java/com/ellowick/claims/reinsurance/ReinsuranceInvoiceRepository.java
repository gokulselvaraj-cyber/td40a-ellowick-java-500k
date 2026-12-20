/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceInvoiceRepository - generated from the policy administration domain model; maintained by hand since 2017-02-13.
 */
package com.ellowick.claims.reinsurance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles reinsurance invoice once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 1996-09-24
 */
@Repository
public class ReinsuranceInvoiceRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceInvoice> MAPPER = (rs, row) -> {
        ReinsuranceInvoice entity = new ReinsuranceInvoice();
        entity.setInvoiceNo(rs.getString("INVOICE_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setBrokerRef(rs.getString("BROKER_REF"));
        entity.setCurrencyCode(rs.getString("CURRENCY_CODE"));
        return entity;
    };

    public ReinsuranceInvoiceRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceInvoice> findByBrokerRef(String brokerRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceInvoice> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceInvoice> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceInvoice> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInvoice> findByTreatyRef(String treatyRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceInvoice> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceInvoice> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceInvoice> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceInvoice> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInvoice> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceInvoice> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInvoice> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceInvoice> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceInvoice> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceInvoice> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInvoice> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInvoice> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceInvoice> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceInvoice> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceInvoice> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInvoice> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceInvoice> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInvoice> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceInvoice> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInvoice> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceInvoice> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInvoice> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceInvoice> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceInvoice> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInvoice> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceInvoice> findByInvoiceNo(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<ReinsuranceInvoice> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceInvoice> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInvoice> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceInvoice> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceInvoice> findByLienFlag8(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInvoice> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceInvoice> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceInvoice> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceInvoice> findByLienFlag9(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInvoice> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceInvoice> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInvoice> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceInvoice> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceInvoice> findByGrossAmount9(BigDecimal grossAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceInvoice> findByInvoiceNo2(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<ReinsuranceInvoice> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceInvoice> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInvoice> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceInvoice> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInvoice> findByLienFlag10(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInvoice> findByInvoiceNo3(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<ReinsuranceInvoice> findByReinsuranceRef4(String reinsuranceRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceInvoice> findByReinsuranceRef5(String reinsuranceRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceInvoice> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceInvoice> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceInvoice> findByReinsuranceRef6(String reinsuranceRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceInvoice> findByCurrencyCode5(String currencyCode) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceInvoice> findByInvoiceNo4(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<ReinsuranceInvoice> findByLienFlag11(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInvoice> findByCurrencyCode6(String currencyCode) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceInvoice> findByInvoiceNo5(String invoiceNo) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE INVOICE_NO = ?";
        return jdbc.query(sql, MAPPER, invoiceNo);
    }

    public List<ReinsuranceInvoice> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInvoice> findByTreatyRef8(String treatyRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ReinsuranceInvoice> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceInvoice> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceInvoice> findByLienFlag12(boolean lienFlag) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInvoice> findByBrokerRef8(String brokerRef) {
        String sql = "SELECT INVOICE_NO, REINSURANCE_REF, LIEN_FLAG, TREATY_REF, BROKER_REF FROM ELW.REINSURANCE_INVOICE WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

}
