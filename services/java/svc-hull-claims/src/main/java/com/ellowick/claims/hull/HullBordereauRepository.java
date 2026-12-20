/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullBordereauRepository - generated from the policy administration domain model; maintained by hand since 1994-05-08.
 */
package com.ellowick.claims.hull;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that recalculates hull bordereau for the monthly bordereau.
 *
 * @author ELW Marine Systems
 * @since 2008-01-18
 */
@Repository
public class HullBordereauRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullBordereau> MAPPER = (rs, row) -> {
        HullBordereau entity = new HullBordereau();
        entity.setBordereauNo(rs.getString("BORDEREAU_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setQuantity(rs.getInt("QUANTITY"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setCancelledFlag(rs.getBoolean("CANCELLED_FLAG"));
        entity.setContactEmail(rs.getString("CONTACT_EMAIL"));
        return entity;
    };

    public HullBordereauRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullBordereau> findByContactEmail(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullBordereau> findByStatusCode(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullBordereau> findByTaxAmount(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullBordereau> findByTaxAmount2(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullBordereau> findByCountryCode(String countryCode) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullBordereau> findByCountryCode2(String countryCode) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullBordereau> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullBordereau> findByPriority(int priority) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullBordereau> findByCancelledFlag(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullBordereau> findByBordereauNo(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<HullBordereau> findByContactEmail2(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullBordereau> findByQuantity(int quantity) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullBordereau> findByBordereauNo2(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<HullBordereau> findByTaxAmount3(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullBordereau> findByCancelledFlag2(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullBordereau> findByBordereauNo3(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<HullBordereau> findByStatusCode2(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullBordereau> findByPriority2(int priority) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullBordereau> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullBordereau> findByHullRef(String hullRef) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullBordereau> findByTaxAmount4(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullBordereau> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullBordereau> findByQuantity2(int quantity) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullBordereau> findByTaxAmount5(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullBordereau> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullBordereau> findByTaxAmount6(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullBordereau> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullBordereau> findByBordereauNo4(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<HullBordereau> findByTaxAmount7(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullBordereau> findByBordereauNo5(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<HullBordereau> findByStatusCode3(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullBordereau> findByContactEmail3(String contactEmail) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CONTACT_EMAIL = ?";
        return jdbc.query(sql, MAPPER, contactEmail);
    }

    public List<HullBordereau> findByQuantity3(int quantity) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullBordereau> findByTaxAmount8(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullBordereau> findByBordereauNo6(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<HullBordereau> findByHullRef2(String hullRef) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullBordereau> findByQuantity4(int quantity) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullBordereau> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullBordereau> findByPriority3(int priority) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullBordereau> findByHullRef3(String hullRef) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullBordereau> findByCountryCode3(String countryCode) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullBordereau> findByCancelledFlag3(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullBordereau> findByCancelledFlag4(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullBordereau> findByBordereauNo7(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<HullBordereau> findByCancelledFlag5(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullBordereau> findByBordereauNo8(String bordereauNo) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE BORDEREAU_NO = ?";
        return jdbc.query(sql, MAPPER, bordereauNo);
    }

    public List<HullBordereau> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullBordereau> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullBordereau> findByQuantity5(int quantity) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE QUANTITY = ?";
        return jdbc.query(sql, MAPPER, quantity);
    }

    public List<HullBordereau> findByStatusCode4(String statusCode) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<HullBordereau> findByTaxAmount9(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullBordereau> findByTaxAmount10(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullBordereau> findByTaxAmount11(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullBordereau> findByCountryCode4(String countryCode) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<HullBordereau> findByPortOfLoading5(String portOfLoading) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullBordereau> findByTaxAmount12(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

    public List<HullBordereau> findByCancelledFlag6(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullBordereau> findByCancelledFlag7(boolean cancelledFlag) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE CANCELLED_FLAG = ?";
        return jdbc.query(sql, MAPPER, cancelledFlag);
    }

    public List<HullBordereau> findByPortOfLoading6(String portOfLoading) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullBordereau> findByTaxAmount13(BigDecimal taxAmount) {
        String sql = "SELECT BORDEREAU_NO, HULL_REF, QUANTITY, COUNTRY_CODE, CANCELLED_FLAG FROM ELW.HULL_BORDEREAU WHERE TAX_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, taxAmount);
    }

}
