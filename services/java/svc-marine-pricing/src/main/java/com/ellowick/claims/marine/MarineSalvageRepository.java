/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * MarineSalvageRepository - generated from the policy administration domain model; maintained by hand since 2020-03-11.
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
 * Component that validates marine salvage when the vessel changes flag.
 *
 * @author ELW Marine Systems
 * @since 2011-05-16
 */
@Repository
public class MarineSalvageRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<MarineSalvage> MAPPER = (rs, row) -> {
        MarineSalvage entity = new MarineSalvage();
        entity.setSalvageNo(rs.getString("SALVAGE_NO"));
        entity.setMarineRef(rs.getString("MARINE_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setCreatedBy(rs.getString("CREATED_BY"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public MarineSalvageRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<MarineSalvage> findBySalvageNo(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<MarineSalvage> findBySalvageNo2(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<MarineSalvage> findByPriority(int priority) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineSalvage> findByCountryCode(String countryCode) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSalvage> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineSalvage> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineSalvage> findBySalvageNo3(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<MarineSalvage> findByTreatyRef(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineSalvage> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineSalvage> findByVoyageRef(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineSalvage> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineSalvage> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineSalvage> findByTreatyRef2(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineSalvage> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineSalvage> findByStatusCode(String statusCode) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSalvage> findBySalvageNo4(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<MarineSalvage> findByCreatedBy(String createdBy) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineSalvage> findByTreatyRef3(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineSalvage> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineSalvage> findByMarineRef(String marineRef) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineSalvage> findByCountryCode2(String countryCode) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSalvage> findByContactEmail(String contactEmail) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineSalvage> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineSalvage> findBySalvageNo5(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<MarineSalvage> findBySalvageNo6(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<MarineSalvage> findByCreatedBy2(String createdBy) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<MarineSalvage> findBySalvageNo7(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<MarineSalvage> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineSalvage> findByPriority2(int priority) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineSalvage> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineSalvage> findByContactEmail2(String contactEmail) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineSalvage> findByCountryCode3(String countryCode) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSalvage> findByCountryCode4(String countryCode) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSalvage> findByMarineRef2(String marineRef) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineSalvage> findByTreatyRef4(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineSalvage> findByLineCount(int lineCount) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<MarineSalvage> findByPriority3(int priority) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineSalvage> findByMarineRef3(String marineRef) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE MARINE_REF = ?";
        return jdbc.query(sql, MAPPER, marineRef);
    }

    public List<MarineSalvage> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<MarineSalvage> findByTreatyRef5(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineSalvage> findByCountryCode5(String countryCode) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSalvage> findByTreatyRef6(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineSalvage> findByLienFlag5(boolean lienFlag) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<MarineSalvage> findBySalvageNo8(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<MarineSalvage> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineSalvage> findByStatusCode2(String statusCode) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<MarineSalvage> findByCountryCode6(String countryCode) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSalvage> findByTreatyRef7(String treatyRef) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE TREATY_REF = ?";
        return jdbc.query(sql, MAPPER, treatyRef);
    }

    public List<MarineSalvage> findByContactEmail3(String contactEmail) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<MarineSalvage> findByCountryCode7(String countryCode) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<MarineSalvage> findByPriority4(int priority) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<MarineSalvage> findBySalvageNo9(String salvageNo) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE SALVAGE_NO = ?";
        return jdbc.query(sql, MAPPER, salvageNo);
    }

    public List<MarineSalvage> findByReserveAmount8(BigDecimal reserveAmount) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<MarineSalvage> findByCountryCode8(String countryCode) {
        String sql = "SELECT SALVAGE_NO, MARINE_REF, STATUS_CODE, CREATED_BY, LINE_COUNT FROM ELW.MARINE_SALVAGE WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

}
