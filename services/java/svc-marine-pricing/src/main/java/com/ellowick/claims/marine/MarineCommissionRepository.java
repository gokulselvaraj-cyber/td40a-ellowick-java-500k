/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineCommissionRepository - generated from the policy administration domain model; maintained by hand since 2012-04-12.
 */
package com.ellowick.claims.marine;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts marine commission for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2000-12-28
 */
@Repository
public class MarineCommissionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineCommission> MAPPER = (rs, row) -> {
        MarineCommission entity = new MarineCommission();
        entity.setCommissionNo(rs.getString("COMMISSION_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setPortOfDischarge(rs.getString("PORT_OF_DISCHARGE"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        entity.setRemarks(rs.getString("REMARKS"));
        return entity;
    };

    public MarineCommissionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineCommission> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineCommission> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineCommission> findByContactEmail(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineCommission> findByMarineRef(String marineRef) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCommission> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineCommission> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineCommission> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineCommission> findByStatusCode(String statusCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineCommission> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineCommission> findByPortOfDischarge(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCommission> findByPortOfDischarge2(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCommission> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineCommission> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineCommission> findByCountryCode(String countryCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCommission> findByCountryCode2(String countryCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCommission> findByRemarks(String remarks) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineCommission> findByStatusCode2(String statusCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineCommission> findByCountryCode3(String countryCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCommission> findByContactEmail2(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineCommission> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineCommission> findByContactEmail3(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineCommission> findByRemarks2(String remarks) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineCommission> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineCommission> findByCountryCode4(String countryCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCommission> findByRemarks3(String remarks) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineCommission> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineCommission> findByStatusCode3(String statusCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineCommission> findByPortOfDischarge3(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCommission> findByPortOfDischarge4(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCommission> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineCommission> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineCommission> findByCountryCode5(String countryCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCommission> findByStatusCode4(String statusCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineCommission> findByMarineRef2(String marineRef) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCommission> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineCommission> findByMarineRef3(String marineRef) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCommission> findByPortOfDischarge5(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCommission> findByCommissionNo(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<MarineCommission> findByPortOfDischarge6(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCommission> findByCommissionNo2(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<MarineCommission> findByCommissionNo3(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<MarineCommission> findByCountryCode6(String countryCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCommission> findByPortOfDischarge7(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCommission> findByCommissionNo4(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<MarineCommission> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineCommission> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineCommission> findByRemarks4(String remarks) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineCommission> findByStatusCode5(String statusCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineCommission> findByCommissionNo5(String commissionNo) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE COMMISSION_NO = ?";
        return jdbc.query(sql, MAPPER, commissionNo);
    }

    public List<MarineCommission> findByContactEmail4(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineCommission> findByContactEmail5(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineCommission> findByLienFlag6(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineCommission> findByCountryCode7(String countryCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineCommission> findByContactEmail6(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineCommission> findByStatusCode6(String statusCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineCommission> findByContactEmail7(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineCommission> findByContactEmail8(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineCommission> findByMarineRef4(String marineRef) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCommission> findByContactEmail9(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineCommission> findByStatusCode7(String statusCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineCommission> findByContactEmail10(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineCommission> findBySumInsured7(BigDecimal sumInsured) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineCommission> findByLienFlag7(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineCommission> findByPortOfDischarge8(String portOfDischarge) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE PORT_OF_DISCHARGE = ?";
        return jdbc.query(sql, MAPPER, portOfDischarge);
    }

    public List<MarineCommission> findBySumInsured8(BigDecimal sumInsured) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<MarineCommission> findByStatusCode8(String statusCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineCommission> findByLienFlag8(boolean lienFlag) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineCommission> findByContactEmail11(String contactEmail) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineCommission> findByMarineRef5(String marineRef) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineCommission> findByStatusCode9(String statusCode) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineCommission> findByMarineRef6(String marineRef) {
        String sql = "SELECT COMMISSION_NO, MARINE_REF, PORT_OF_DISCHARGE, STATUS_CODE, NET_AMOUNT FROM ELW.MARINE_COMMISSION WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

}
