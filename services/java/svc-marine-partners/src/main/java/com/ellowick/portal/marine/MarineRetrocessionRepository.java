/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineRetrocessionRepository - generated from the policy administration domain model; maintained by hand since 2016-10-28.
 */
package com.ellowick.portal.marine;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that loads marine retrocession once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2007-06-15
 */
@Repository
public class MarineRetrocessionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineRetrocession> MAPPER = (rs, row) -> {
        MarineRetrocession entity = new MarineRetrocession();
        entity.setRetrocessionNo(rs.getString("RETROCESSION_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setTreatyRef(rs.getString("TREATY_REF"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public MarineRetrocessionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineRetrocession> findByRemarks(String remarks) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineRetrocession> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<MarineRetrocession> findByRemarks2(String remarks) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineRetrocession> findByCreatedBy(String createdBy) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineRetrocession> findByMarineRef(String marineRef) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineRetrocession> findByTreatyRef(String treatyRef) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineRetrocession> findByCountryCode(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineRetrocession> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineRetrocession> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineRetrocession> findByCountryCode2(String countryCode) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineRetrocession> findByRemarks3(String remarks) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<MarineRetrocession> findByMarineRef2(String marineRef) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineRetrocession> findByRemarks4(String remarks) {
        String sql = "SELECT RETROCESSION_NO, MARINE_REF, TREATY_REF, INSURED_NAME, LIEN_FLAG FROM ELW.MARINE_RETROCESSION WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

}
