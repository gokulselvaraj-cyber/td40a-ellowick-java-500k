/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceBordereauRepository - generated from the policy administration domain model; maintained by hand since 1994-05-12.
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
 * Component that extracts reinsurance bordereau when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2001-03-27
 */
@Repository
public class ReinsuranceBordereauRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceBordereau> MAPPER = (rs, row) -> {
        ReinsuranceBordereau entity = new ReinsuranceBordereau();
        entity.setBordereauNo(rs.getString("BORDEREAU_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public ReinsuranceBordereauRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceBordereau> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT BORDEREAU_NO, REINSURANCE_REF, CREATED_BY, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_BORDEREAU WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceBordereau> findByCreatedBy(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, REINSURANCE_REF, CREATED_BY, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceBordereau> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT BORDEREAU_NO, REINSURANCE_REF, CREATED_BY, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_BORDEREAU WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceBordereau> findByInsuredName(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, REINSURANCE_REF, CREATED_BY, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceBordereau> findByCreatedBy2(String createdBy) {
        String sql = "SELECT BORDEREAU_NO, REINSURANCE_REF, CREATED_BY, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_BORDEREAU WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceBordereau> findByDeductibleAmount(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, REINSURANCE_REF, CREATED_BY, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceBordereau> findByGrossAmount(BigDecimal grossAmount) {
        String sql = "SELECT BORDEREAU_NO, REINSURANCE_REF, CREATED_BY, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_BORDEREAU WHERE GROSS_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, grossAmount);
    }

    public List<ReinsuranceBordereau> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT BORDEREAU_NO, REINSURANCE_REF, CREATED_BY, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_BORDEREAU WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceBordereau> findByDeductibleAmount2(BigDecimal deductibleAmount) {
        String sql = "SELECT BORDEREAU_NO, REINSURANCE_REF, CREATED_BY, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_BORDEREAU WHERE DEDUCTIBLE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, deductibleAmount);
    }

    public List<ReinsuranceBordereau> findByInsuredName2(String insuredName) {
        String sql = "SELECT BORDEREAU_NO, REINSURANCE_REF, CREATED_BY, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_BORDEREAU WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<ReinsuranceBordereau> findByBordereauNo(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, REINSURANCE_REF, CREATED_BY, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<ReinsuranceBordereau> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT BORDEREAU_NO, REINSURANCE_REF, CREATED_BY, CANCELLED_FLAG, SURVEYOR_REF FROM ELW.REINSURANCE_BORDEREAU WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

}
