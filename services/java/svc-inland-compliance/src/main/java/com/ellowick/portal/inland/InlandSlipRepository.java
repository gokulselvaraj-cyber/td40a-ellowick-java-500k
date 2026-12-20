/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandSlipRepository - generated from the policy administration domain model; maintained by hand since 1999-05-13.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads inland slip once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2010-05-28
 */
@Repository
public class InlandSlipRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandSlip> MAPPER = (rs, row) -> {
        InlandSlip entity = new InlandSlip();
        entity.setSlipNo(rs.getString("SLIP_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setCargoClass(rs.getString("CARGO_CLASS"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        return entity;
    };

    public InlandSlipRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandSlip> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandSlip> findByInlandRef(String inlandRef) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSlip> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandSlip> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandSlip> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandSlip> findByCargoClass(String cargoClass) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandSlip> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandSlip> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandSlip> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandSlip> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandSlip> findByInsuredName(String insuredName) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandSlip> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSlip> findBySlipNo(String slipNo) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE SLIP_NO = ?";
        return jdbc.query(sql, MAPPER, slipNo);
    }

    public List<InlandSlip> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandSlip> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSlip> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSlip> findByInsuredName2(String insuredName) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<InlandSlip> findByCargoClass2(String cargoClass) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandSlip> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandSlip> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandSlip> findByCargoClass3(String cargoClass) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandSlip> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSlip> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandSlip> findByCountryCode(String countryCode) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandSlip> findByContactEmail(String contactEmail) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandSlip> findByCargoClass4(String cargoClass) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandSlip> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandSlip> findByCountryCode2(String countryCode) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandSlip> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandSlip> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandSlip> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSlip> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandSlip> findByCountryCode3(String countryCode) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandSlip> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandSlip> findByCargoClass5(String cargoClass) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandSlip> findByPortOfDischarge7(String portOfDischarge) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandSlip> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSlip> findByCountryCode4(String countryCode) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandSlip> findByCountryCode5(String countryCode) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandSlip> findByInlandRef2(String inlandRef) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSlip> findByInlandRef3(String inlandRef) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSlip> findByCargoClass6(String cargoClass) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandSlip> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandSlip> findByInlandRef4(String inlandRef) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSlip> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandSlip> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandSlip> findByPortOfDischarge8(String portOfDischarge) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<InlandSlip> findByContactEmail2(String contactEmail) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandSlip> findByCargoClass7(String cargoClass) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandSlip> findByContactEmail3(String contactEmail) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<InlandSlip> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandSlip> findByCargoClass8(String cargoClass) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandSlip> findByCargoClass9(String cargoClass) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandSlip> findByInlandRef5(String inlandRef) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandSlip> findByCargoClass10(String cargoClass) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandSlip> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<InlandSlip> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<InlandSlip> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT SLIP_NO, INLAND_REF, TAX_AMOUNT, NET_AMOUNT, CARGO_CLASS FROM ELW.INLAND_SLIP WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

}
