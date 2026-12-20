/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoLimitRepository - generated from the policy administration domain model; maintained by hand since 2015-01-10.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves cargo limit when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2008-01-01
 */
@Repository
public class CargoLimitRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoLimit> MAPPER = (rs, row) -> {
        CargoLimit entity = new CargoLimit();
        entity.setLimitNo(rs.getString("LIMIT_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        entity.setLineCount(rs.getInt("LINE_COUNT"));
        entity.setTaxAmount(rs.getBigDecimal("TAX_AMOUNT"));
        return entity;
    };

    public CargoLimitRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoLimit> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoLimit> findByContactEmail(String contactEmail) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoLimit> findByVesselName(String vesselName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoLimit> findByContactEmail2(String contactEmail) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoLimit> findByCargoRef(String cargoRef) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoLimit> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoLimit> findByLineCount(int lineCount) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoLimit> findByCargoRef2(String cargoRef) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoLimit> findByInsuredName(String insuredName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoLimit> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<CargoLimit> findByStatusCode(String statusCode) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoLimit> findByStatusCode2(String statusCode) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoLimit> findByInsuredName2(String insuredName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoLimit> findByVesselName2(String vesselName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoLimit> findByLimitNo(String limitNo) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<CargoLimit> findByLineCount2(int lineCount) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoLimit> findByContactEmail3(String contactEmail) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoLimit> findByLineCount3(int lineCount) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoLimit> findByLineCount4(int lineCount) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoLimit> findByCountryCode(String countryCode) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoLimit> findByInsuredName3(String insuredName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoLimit> findByInsuredName4(String insuredName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoLimit> findByLimitNo2(String limitNo) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<CargoLimit> findByVesselName3(String vesselName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoLimit> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoLimit> findByContactEmail4(String contactEmail) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoLimit> findByCountryCode2(String countryCode) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<CargoLimit> findByInsuredName5(String insuredName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoLimit> findByLineCount5(int lineCount) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<CargoLimit> findByCargoRef3(String cargoRef) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoLimit> findByContactEmail5(String contactEmail) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<CargoLimit> findByVesselName4(String vesselName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoLimit> findByCargoRef4(String cargoRef) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoLimit> findByInsuredName6(String insuredName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoLimit> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<CargoLimit> findByLimitNo3(String limitNo) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

    public List<CargoLimit> findByVesselName5(String vesselName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoLimit> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoLimit> findByVesselName6(String vesselName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<CargoLimit> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoLimit> findByInsuredName7(String insuredName) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoLimit> findByLimitNo4(String limitNo) {
        String sql = "SELECT LIMIT_NO, CARGO_REF, COUNTRY_CODE, INSURED_NAME, LINE_COUNT FROM ELW.CARGO_LIMIT WHERE LIMIT_NO = ?";
        return jdbc.query(sql, MAPPER, limitNo);
    }

}
