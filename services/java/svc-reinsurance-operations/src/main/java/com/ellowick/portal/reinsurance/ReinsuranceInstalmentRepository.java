/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceInstalmentRepository - generated from the policy administration domain model; maintained by hand since 2022-12-17.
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
 * Component that allocates reinsurance instalment after the broker amends the slip.
 *
 * @author ELW Marine Systems
 * @since 1994-05-27
 */
@Repository
public class ReinsuranceInstalmentRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceInstalment> MAPPER = (rs, row) -> {
        ReinsuranceInstalment entity = new ReinsuranceInstalment();
        entity.setInstalmentNo(rs.getString("INSTALMENT_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setDeductibleAmount(rs.getBigDecimal("DEDUCTIBLE_AMOUNT"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public ReinsuranceInstalmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceInstalment> findByContainerCount(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceInstalment> findByInstalmentNo(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ReinsuranceInstalment> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceInstalment> findByContactEmail(String contactEmail) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceInstalment> findByStatusCode(String statusCode) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceInstalment> findByCreatedBy(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByCreatedBy2(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByCreatedBy3(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByCreatedBy4(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInstalment> findByStatusCode2(String statusCode) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceInstalment> findByInstalmentNo2(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ReinsuranceInstalment> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInstalment> findByCreatedBy5(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInstalment> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInstalment> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceInstalment> findByStatusCode3(String statusCode) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceInstalment> findByDeductibleAmount4(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInstalment> findByCreatedBy6(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInstalment> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceInstalment> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInstalment> findByInstalmentNo3(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ReinsuranceInstalment> findByDeductibleAmount5(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInstalment> findByInstalmentNo4(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ReinsuranceInstalment> findByCreatedBy7(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByContainerCount2(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceInstalment> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceInstalment> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceInstalment> findByContactEmail2(String contactEmail) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceInstalment> findByCreatedBy8(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByCreatedBy9(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByContactEmail3(String contactEmail) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceInstalment> findByInstalmentNo5(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ReinsuranceInstalment> findByContainerCount3(int containerCount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceInstalment> findByInstalmentNo6(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ReinsuranceInstalment> findByCreatedBy10(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceInstalment> findByCreatedBy11(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByDeductibleAmount6(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInstalment> findByContactEmail4(String contactEmail) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ReinsuranceInstalment> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceInstalment> findByDeductibleAmount7(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInstalment> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<ReinsuranceInstalment> findByCreatedBy12(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByInstalmentNo7(String instalmentNo) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE INSTALMENT_NO = ?";
        return jdbc.query(sql, MAPPER, instalmentNo);
    }

    public List<ReinsuranceInstalment> findByCreatedBy13(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInstalment> findByDeductibleAmount8(BigDecimal deductibleAmount) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceInstalment> findByCreatedBy14(String createdBy) {
        String sql = "SELECT INSTALMENT_NO, REINSURANCE_REF, CONTAINER_COUNT, DEDUCTIBLE_AMOUNT, LIEN_FLAG FROM ELW.REINSURANCE_INSTALMENT WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

}
