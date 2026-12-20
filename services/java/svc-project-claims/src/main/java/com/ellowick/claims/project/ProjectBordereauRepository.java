/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ProjectBordereauRepository - generated from the policy administration domain model; maintained by hand since 2015-03-22.
 */
package com.ellowick.claims.project;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that validates project bordereau when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2013-09-09
 */
@Repository
public class ProjectBordereauRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ProjectBordereau> MAPPER = (rs, row) -> {
        ProjectBordereau entity = new ProjectBordereau();
        entity.setBordereauNo(rs.getString("BORDEREAU_NO"));
        entity.setProjectRef(rs.getString("PROJECT_REF"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public ProjectBordereauRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ProjectBordereau> findByRemarks(String remarks) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectBordereau> findByProjectRef(String projectRef) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectBordereau> findByProjectRef2(String projectRef) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectBordereau> findByProjectRef3(String projectRef) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectBordereau> findByInsuredName(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectBordereau> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectBordereau> findByInsuredName2(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectBordereau> findByRemarks2(String remarks) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<ProjectBordereau> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectBordereau> findByProjectRef4(String projectRef) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectBordereau> findByContactEmail(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<ProjectBordereau> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectBordereau> findByProjectRef5(String projectRef) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectBordereau> findByInsuredName3(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectBordereau> findByVoyageRef(String voyageRef) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ProjectBordereau> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectBordereau> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<ProjectBordereau> findByInsuredName4(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ProjectBordereau> findByProjectRef6(String projectRef) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE PROJECT_REF = ?";
        return jdbc.query(sql, MAPPER, projectRef);
    }

    public List<ProjectBordereau> findByDeductibleAmount3(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ProjectBordereau> findByRemarks3(String remarks) {
        String sql = "SELECT BORDEREAU_NO, PROJECT_REF, CANCELLED_FLAG, CONTACT_EMAIL, VOYAGE_REF FROM ELW.PROJECT_BORDEREAU WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
