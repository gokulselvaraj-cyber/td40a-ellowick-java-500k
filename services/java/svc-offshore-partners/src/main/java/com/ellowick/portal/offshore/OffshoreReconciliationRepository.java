/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * OffshoreReconciliationRepository - generated from the policy administration domain model; maintained by hand since 2010-11-13.
 */
package com.ellowick.portal.offshore;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reports on offshore reconciliation when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2003-05-19
 */
@Repository
public class OffshoreReconciliationRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<OffshoreReconciliation> MAPPER = (rs, row) -> {
        OffshoreReconciliation entity = new OffshoreReconciliation();
        entity.setReconciliationNo(rs.getString("RECONCILIATION_NO"));
        entity.setOffshoreRef(rs.getString("OFFSHORE_REF"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        entity.setPerilCode(rs.getString("PERIL_CODE"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setSurveyorRef(rs.getString("SURVEYOR_REF"));
        return entity;
    };

    public OffshoreReconciliationRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<OffshoreReconciliation> findByContactEmail(String contactEmail) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreReconciliation> findByQuantity(int quantity) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreReconciliation> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<OffshoreReconciliation> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreReconciliation> findByContactEmail2(String contactEmail) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreReconciliation> findByContactEmail3(String contactEmail) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreReconciliation> findBySurveyorRef2(String surveyorRef) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreReconciliation> findBySurveyorRef3(String surveyorRef) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreReconciliation> findBySurveyorRef4(String surveyorRef) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreReconciliation> findByCountryCode(String countryCode) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreReconciliation> findBySurveyorRef5(String surveyorRef) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreReconciliation> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreReconciliation> findByReconciliationNo(String reconciliationNo) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE RECONCILIATION_NO = ?";
        return jdbc.query(sql, MAPPER, reconciliationNo);
    }

    public List<OffshoreReconciliation> findByQuantity2(int quantity) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreReconciliation> findByCountryCode2(String countryCode) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreReconciliation> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreReconciliation> findByStatusCode(String statusCode) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreReconciliation> findBySurveyorRef6(String surveyorRef) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreReconciliation> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreReconciliation> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreReconciliation> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreReconciliation> findByStatusCode2(String statusCode) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreReconciliation> findByQuantity3(int quantity) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreReconciliation> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreReconciliation> findBySurveyorRef7(String surveyorRef) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<OffshoreReconciliation> findByStatusCode3(String statusCode) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreReconciliation> findByTreatyRef(String treatyRef) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreReconciliation> findByStatusCode4(String statusCode) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<OffshoreReconciliation> findByCountryCode3(String countryCode) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreReconciliation> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<OffshoreReconciliation> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<OffshoreReconciliation> findByReconciliationNo2(String reconciliationNo) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE RECONCILIATION_NO = ?";
        return jdbc.query(sql, MAPPER, reconciliationNo);
    }

    public List<OffshoreReconciliation> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<OffshoreReconciliation> findByPerilCode(String perilCode) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreReconciliation> findByContactEmail4(String contactEmail) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreReconciliation> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<OffshoreReconciliation> findByReconciliationNo3(String reconciliationNo) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE RECONCILIATION_NO = ?";
        return jdbc.query(sql, MAPPER, reconciliationNo);
    }

    public List<OffshoreReconciliation> findByCountryCode4(String countryCode) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<OffshoreReconciliation> findByPerilCode2(String perilCode) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE PERIL_CODE = ?";
        return jdbc.query(sql, MAPPER, perilCode);
    }

    public List<OffshoreReconciliation> findByOffshoreRef(String offshoreRef) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE OFFSHORE_REF = ?";
        return jdbc.query(sql, MAPPER, offshoreRef);
    }

    public List<OffshoreReconciliation> findByContactEmail5(String contactEmail) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<OffshoreReconciliation> findByQuantity4(int quantity) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<OffshoreReconciliation> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT RECONCILIATION_NO, OFFSHORE_REF, TAX_AMOUNT, PERIL_CODE, NET_AMOUNT FROM ELW.OFFSHORE_RECONCILIATION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
