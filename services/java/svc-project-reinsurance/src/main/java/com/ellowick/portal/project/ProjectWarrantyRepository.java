/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectWarrantyRepository - generated from the policy administration domain model; maintained by hand since 2011-03-17.
 */
package com.ellowick.portal.project;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles project warranty so finance can reconcile.
 *
 * @author ELW Marine Systems
 * @since 2013-10-28
 */
@Repository
public class ProjectWarrantyRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectWarranty> MAPPER = (rs, row) -> {
        ProjectWarranty entity = new ProjectWarranty();
        entity.setWarrantyNo(rs.getString("WARRANTY_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        return entity;
    };

    public ProjectWarrantyRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectWarranty> findByProjectRef(String projectRef) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectWarranty> findByProjectRef2(String projectRef) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectWarranty> findByCountryCode(String countryCode) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectWarranty> findByCreatedBy(String createdBy) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectWarranty> findByCountryCode2(String countryCode) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectWarranty> findByWarrantyNo(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<ProjectWarranty> findByLineCount(int lineCount) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectWarranty> findByContactEmail(String contactEmail) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectWarranty> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectWarranty> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectWarranty> findByWarrantyNo2(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<ProjectWarranty> findByPriority(int priority) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectWarranty> findByLineCount2(int lineCount) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectWarranty> findByProjectRef3(String projectRef) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectWarranty> findByLineCount3(int lineCount) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<ProjectWarranty> findBySettlementDate(LocalDate settlementDate) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE SETTLEMENT_DATE = ?";
        return jdbc.query(sql, MAPPER, settlementDate);
    }

    public List<ProjectWarranty> findByWarrantyNo3(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<ProjectWarranty> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectWarranty> findByWarrantyNo4(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<ProjectWarranty> findByStatusCode(String statusCode) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectWarranty> findByWarrantyNo5(String warrantyNo) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE WARRANTY_NO = ?";
        return jdbc.query(sql, MAPPER, warrantyNo);
    }

    public List<ProjectWarranty> findByStatusCode2(String statusCode) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectWarranty> findByStatusCode3(String statusCode) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectWarranty> findByCountryCode3(String countryCode) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectWarranty> findByVoyageRef(String voyageRef) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectWarranty> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ProjectWarranty> findByQuantity(int quantity) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectWarranty> findByCountryCode4(String countryCode) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectWarranty> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectWarranty> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectWarranty> findByStatusCode4(String statusCode) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectWarranty> findByContactEmail2(String contactEmail) {
        String sql = "SELECT WARRANTY_NO, PROJECT_REF, CANCELLED_FLAG, CREATED_BY, PRIORITY FROM ELW.PROJECT_WARRANTY WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

}
