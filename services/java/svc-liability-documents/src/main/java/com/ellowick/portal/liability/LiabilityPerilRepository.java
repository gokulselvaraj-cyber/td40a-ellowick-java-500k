/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * LiabilityPerilRepository - generated from the policy administration domain model; maintained by hand since 2025-01-24.
 */
package com.ellowick.portal.liability;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reconciles liability peril for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2016-09-06
 */
@Repository
public class LiabilityPerilRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<LiabilityPeril> MAPPER = (rs, row) -> {
        LiabilityPeril entity = new LiabilityPeril();
        entity.setPerilNo(rs.getString("PERIL_NO"));
        entity.setLiabilityRef(rs.getString("LIABILITY_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public LiabilityPerilRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<LiabilityPeril> findByTreatyRef(String treatyRef) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPeril> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPeril> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPeril> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPeril> findByRemarks(String remarks) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityPeril> findByRemarks2(String remarks) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityPeril> findByRemarks3(String remarks) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityPeril> findByLineCount(int lineCount) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityPeril> findByPerilNo(String perilNo) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<LiabilityPeril> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<LiabilityPeril> findByLineCount2(int lineCount) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityPeril> findByRemarks4(String remarks) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityPeril> findByContactEmail(String contactEmail) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityPeril> findByRemarks5(String remarks) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityPeril> findByRemarks6(String remarks) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityPeril> findByRemarks7(String remarks) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityPeril> findByContactEmail2(String contactEmail) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityPeril> findByApprovedFlag3(boolean approvedFlag) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPeril> findByApprovedFlag4(boolean approvedFlag) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPeril> findByLineCount3(int lineCount) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityPeril> findByApprovedFlag5(boolean approvedFlag) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPeril> findByPerilNo2(String perilNo) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<LiabilityPeril> findByStatusCode(String statusCode) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityPeril> findByLineCount4(int lineCount) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityPeril> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPeril> findByPerilNo3(String perilNo) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<LiabilityPeril> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPeril> findByApprovedFlag6(boolean approvedFlag) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPeril> findByInsuredName(String insuredName) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityPeril> findByRemarks8(String remarks) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityPeril> findByContactEmail3(String contactEmail) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityPeril> findByLineCount5(int lineCount) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityPeril> findByLiabilityRef(String liabilityRef) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPeril> findByApprovedFlag7(boolean approvedFlag) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPeril> findByInsuredName2(String insuredName) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityPeril> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPeril> findByContactEmail4(String contactEmail) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<LiabilityPeril> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<LiabilityPeril> findByApprovedFlag8(boolean approvedFlag) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<LiabilityPeril> findByInsuredName3(String insuredName) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<LiabilityPeril> findByLiabilityRef2(String liabilityRef) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE LIABILITY_REF = ?";
        return jdbc.query(sql, MAPPER, liabilityRef);
    }

    public List<LiabilityPeril> findByLineCount6(int lineCount) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<LiabilityPeril> findByRemarks9(String remarks) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<LiabilityPeril> findByStatusCode2(String statusCode) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityPeril> findByPerilNo4(String perilNo) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE PERIL_NO = ?";
        return jdbc.query(sql, MAPPER, perilNo);
    }

    public List<LiabilityPeril> findByStatusCode3(String statusCode) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<LiabilityPeril> findByRemarks10(String remarks) {
        String sql = "SELECT PERIL_NO, LIABILITY_REF, TREATY_REF, CONTACT_EMAIL, REMARKS FROM ELW.LIABILITY_PERIL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
