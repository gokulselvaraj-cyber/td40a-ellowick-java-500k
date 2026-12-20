/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandWarrantyRepository - generated from the policy administration domain model; maintained by hand since 2000-10-28.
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
 * Component that reports on inland warranty for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 1995-12-12
 */
@Repository
public class InlandWarrantyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandWarranty> MAPPER = (rs, row) -> {
        InlandWarranty entity = new InlandWarranty();
        entity.setWarrantyNo(rs.getString("WARRANTY_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setGrossWeightKg(rs.getBigDecimal("GROSS_WEIGHT_KG"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public InlandWarrantyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandWarranty> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandWarranty> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandWarranty> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandWarranty> findByPerilCode(String perilCode) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandWarranty> findByCargoClass(String cargoClass) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandWarranty> findByWarrantyNo(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<InlandWarranty> findByInlandRef(String inlandRef) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandWarranty> findByVoyageRef(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandWarranty> findByCargoClass2(String cargoClass) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandWarranty> findByLineCount(int lineCount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandWarranty> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandWarranty> findByGrossAmount2(BigDecimal grossAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandWarranty> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandWarranty> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandWarranty> findByGrossAmount3(BigDecimal grossAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<InlandWarranty> findByWarrantyNo2(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<InlandWarranty> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandWarranty> findByVoyageRef3(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandWarranty> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandWarranty> findByInlandRef2(String inlandRef) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandWarranty> findByPerilCode2(String perilCode) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandWarranty> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandWarranty> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandWarranty> findByPerilCode3(String perilCode) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandWarranty> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<InlandWarranty> findByCargoClass3(String cargoClass) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE CARGO_CLASS = ?";
        return jdbc.query(sql, MAPPER, cargoClass);
    }

    public List<InlandWarranty> findByInlandRef3(String inlandRef) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandWarranty> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandWarranty> findByVoyageRef4(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandWarranty> findByPerilCode4(String perilCode) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<InlandWarranty> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandWarranty> findByVoyageRef5(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<InlandWarranty> findByCountryCode(String countryCode) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandWarranty> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<InlandWarranty> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<InlandWarranty> findByLineCount2(int lineCount) {
        String sql = "SELECT WARRANTY_NO, INLAND_REF, GROSS_WEIGHT_KG, PERIL_CODE, LINE_COUNT FROM ELW.INLAND_WARRANTY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

}
