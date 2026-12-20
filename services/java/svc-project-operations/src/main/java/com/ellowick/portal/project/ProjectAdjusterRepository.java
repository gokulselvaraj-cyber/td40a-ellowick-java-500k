/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectAdjusterRepository - generated from the policy administration domain model; maintained by hand since 2011-11-13.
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
 * Component that posts project adjuster before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2023-06-01
 */
@Repository
public class ProjectAdjusterRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectAdjuster> MAPPER = (rs, row) -> {
        ProjectAdjuster entity = new ProjectAdjuster();
        entity.setAdjusterNo(rs.getString("ADJUSTER_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        return entity;
    };

    public ProjectAdjusterRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectAdjuster> findByInsuredName(String insuredName) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectAdjuster> findByInsuredName2(String insuredName) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectAdjuster> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectAdjuster> findByProjectRef(String projectRef) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectAdjuster> findByAdjusterNo(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<ProjectAdjuster> findByContactEmail(String contactEmail) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectAdjuster> findByQuantity(int quantity) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectAdjuster> findByContactEmail2(String contactEmail) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectAdjuster> findByContainerCount(int containerCount) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ProjectAdjuster> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectAdjuster> findByQuantity2(int quantity) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectAdjuster> findByProjectRef2(String projectRef) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectAdjuster> findByContactEmail3(String contactEmail) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectAdjuster> findByContactEmail4(String contactEmail) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectAdjuster> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectAdjuster> findByAdjusterNo2(String adjusterNo) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE ADJUSTER_NO = ?";
        return jdbc.query(sql, MAPPER, adjusterNo);
    }

    public List<ProjectAdjuster> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectAdjuster> findByQuantity3(int quantity) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<ProjectAdjuster> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT ADJUSTER_NO, PROJECT_REF, PORT_OF_LOADING, INSURED_NAME, LIEN_FLAG FROM ELW.PROJECT_ADJUSTER WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
