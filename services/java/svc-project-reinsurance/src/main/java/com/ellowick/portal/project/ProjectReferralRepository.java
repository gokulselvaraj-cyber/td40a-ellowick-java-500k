/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectReferralRepository - generated from the policy administration domain model; maintained by hand since 2021-10-14.
 */
package com.ellowick.portal.project;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates project referral once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 1995-04-28
 */
@Repository
public class ProjectReferralRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectReferral> MAPPER = (rs, row) -> {
        ProjectReferral entity = new ProjectReferral();
        entity.setReferralNo(rs.getString("REFERRAL_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setPortOfLoading(rs.getString("PORT_OF_LOADING"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        return entity;
    };

    public ProjectReferralRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectReferral> findByReferralNo(String referralNo) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<ProjectReferral> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectReferral> findByBrokerRef(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReferral> findByTreatyRef(String treatyRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectReferral> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReferral> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectReferral> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReferral> findByCreatedBy(String createdBy) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectReferral> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReferral> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectReferral> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectReferral> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReferral> findByCreatedBy2(String createdBy) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectReferral> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectReferral> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectReferral> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReferral> findByProjectRef(String projectRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectReferral> findByCreatedBy3(String createdBy) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectReferral> findByReferralNo2(String referralNo) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<ProjectReferral> findByCreatedBy4(String createdBy) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectReferral> findByBrokerRef4(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReferral> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectReferral> findByBrokerRef5(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReferral> findByBrokerRef6(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReferral> findByBrokerRef7(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReferral> findByProjectRef2(String projectRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectReferral> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReferral> findByBrokerRef8(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReferral> findByBrokerRef9(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReferral> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ProjectReferral> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ProjectReferral> findByProjectRef3(String projectRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectReferral> findByBrokerRef10(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReferral> findByReferralNo3(String referralNo) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<ProjectReferral> findByReferralNo4(String referralNo) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<ProjectReferral> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectReferral> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<ProjectReferral> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ProjectReferral> findByBrokerRef11(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ProjectReferral> findByCreatedBy5(String createdBy) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ProjectReferral> findByProjectRef4(String projectRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectReferral> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ProjectReferral> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT REFERRAL_NO, PROJECT_REF, SURVEYOR_REF, TREATY_REF, PORT_OF_LOADING FROM ELW.PROJECT_REFERRAL WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

}
