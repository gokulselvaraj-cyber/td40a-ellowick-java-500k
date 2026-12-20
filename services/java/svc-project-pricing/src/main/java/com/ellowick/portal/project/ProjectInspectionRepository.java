/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectInspectionRepository - generated from the policy administration domain model; maintained by hand since 1995-10-09.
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
 * Component that extracts project inspection when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2024-11-16
 */
@Repository
public class ProjectInspectionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectInspection> MAPPER = (rs, row) -> {
        ProjectInspection entity = new ProjectInspection();
        entity.setInspectionNo(rs.getString("INSPECTION_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        return entity;
    };

    public ProjectInspectionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectInspection> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectInspection> findByInspectionNo(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<ProjectInspection> findByBrokerRef(String brokerRef) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectInspection> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectInspection> findByProjectRef(String projectRef) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectInspection> findByInspectionNo2(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<ProjectInspection> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectInspection> findByPriority(int priority) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectInspection> findByCountryCode(String countryCode) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInspection> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectInspection> findByInspectionNo3(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<ProjectInspection> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectInspection> findByCountryCode2(String countryCode) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInspection> findByProjectRef2(String projectRef) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectInspection> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectInspection> findByPriority2(int priority) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectInspection> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectInspection> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInspection> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectInspection> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectInspection> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectInspection> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectInspection> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectInspection> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectInspection> findByStatusCode(String statusCode) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectInspection> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectInspection> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectInspection> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectInspection> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectInspection> findByPriority3(int priority) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectInspection> findByInspectionNo4(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<ProjectInspection> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectInspection> findByCountryCode3(String countryCode) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInspection> findByLienFlag8(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectInspection> findByPriority4(int priority) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectInspection> findByProjectRef3(String projectRef) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectInspection> findByCountryCode4(String countryCode) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<ProjectInspection> findByExpiryDate2(LocalDate expiryDate) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInspection> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectInspection> findByExpiryDate3(LocalDate expiryDate) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInspection> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectInspection> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectInspection> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectInspection> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectInspection> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectInspection> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectInspection> findByStatusCode2(String statusCode) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectInspection> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectInspection> findByExpiryDate4(LocalDate expiryDate) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInspection> findByExpiryDate5(LocalDate expiryDate) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInspection> findByLienFlag9(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectInspection> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectInspection> findByExpiryDate6(LocalDate expiryDate) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInspection> findByProjectRef4(String projectRef) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectInspection> findByStatusCode3(String statusCode) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectInspection> findByStatusCode4(String statusCode) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectInspection> findByLienFlag10(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectInspection> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ProjectInspection> findByStatusCode5(String statusCode) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectInspection> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectInspection> findByLienFlag11(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectInspection> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ProjectInspection> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<ProjectInspection> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectInspection> findByStatusCode6(String statusCode) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectInspection> findByExpiryDate7(LocalDate expiryDate) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInspection> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectInspection> findByPriority5(int priority) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<ProjectInspection> findByStatusCode7(String statusCode) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ProjectInspection> findByExpiryDate8(LocalDate expiryDate) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ProjectInspection> findByCancelledFlag8(boolean cancelledFlag) {
        String sql = "SELECT INSPECTION_NO, PROJECT_REF, PORT_OF_LOADING, STATUS_CODE, CANCELLED_FLAG FROM ELW.PROJECT_INSPECTION WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

}
