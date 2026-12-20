/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreBordereauRepository - generated from the policy administration domain model; maintained by hand since 2019-11-14.
 */
package com.ellowick.claims.offshore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens offshore bordereau for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2021-09-22
 */
@Repository
public class OffshoreBordereauRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreBordereau> MAPPER = (rs, row) -> {
        OffshoreBordereau entity = new OffshoreBordereau();
        entity.setBordereauNo(rs.getString("BORDEREAU_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setGrossAmount(rs.getBigDecimal("GROSS_AMOUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        return entity;
    };

    public OffshoreBordereauRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreBordereau> findByVesselName(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreBordereau> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreBordereau> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreBordereau> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreBordereau> findByBordereauNo(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<OffshoreBordereau> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreBordereau> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreBordereau> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBordereau> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBordereau> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreBordereau> findByOffshoreRef2(String offshoreRef) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBordereau> findByInsuredName(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreBordereau> findByBordereauNo2(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<OffshoreBordereau> findByOffshoreRef3(String offshoreRef) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBordereau> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreBordereau> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreBordereau> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreBordereau> findByOffshoreRef4(String offshoreRef) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBordereau> findByGrossAmount4(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreBordereau> findByVesselName2(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreBordereau> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreBordereau> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreBordereau> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBordereau> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBordereau> findByVesselName3(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreBordereau> findByEffectiveDate5(LocalDate effectiveDate) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreBordereau> findByGrossAmount5(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreBordereau> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreBordereau> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreBordereau> findByEffectiveDate6(LocalDate effectiveDate) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreBordereau> findByInsuredName2(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreBordereau> findByGrossAmount6(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreBordereau> findByEffectiveDate7(LocalDate effectiveDate) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreBordereau> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBordereau> findByEffectiveDate8(LocalDate effectiveDate) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<OffshoreBordereau> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBordereau> findByBordereauNo3(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<OffshoreBordereau> findByBordereauNo4(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<OffshoreBordereau> findByInsuredName3(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreBordereau> findByVesselName4(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreBordereau> findByBordereauNo5(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<OffshoreBordereau> findByOffshoreRef5(String offshoreRef) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBordereau> findByInsuredName4(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreBordereau> findByOffshoreRef6(String offshoreRef) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBordereau> findByOffshoreRef7(String offshoreRef) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBordereau> findByInsuredName5(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreBordereau> findByInsuredName6(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreBordereau> findByOffshoreRef8(String offshoreRef) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBordereau> findByOffshoreRef9(String offshoreRef) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBordereau> findByGrossAmount7(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreBordereau> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreBordereau> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBordereau> findByGrossAmount8(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreBordereau> findByGrossAmount9(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreBordereau> findByInsuredName7(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreBordereau> findByBordereauNo6(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<OffshoreBordereau> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreBordereau> findByGrossAmount10(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreBordereau> findByVesselName5(String vesselName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<OffshoreBordereau> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBordereau> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBordereau> findByOffshoreRef10(String offshoreRef) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBordereau> findByInsuredName8(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<OffshoreBordereau> findByBordereauNo7(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<OffshoreBordereau> findByReserveAmount9(BigDecimal reserveAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<OffshoreBordereau> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<OffshoreBordereau> findByGrossAmount11(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<OffshoreBordereau> findByOffshoreRef11(String offshoreRef) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreBordereau> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, OFFSHORE_REF, EFFECTIVE_DATE, GROSS_AMOUNT, LIEN_FLAG FROM ELW.OFFSHORE_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

}
