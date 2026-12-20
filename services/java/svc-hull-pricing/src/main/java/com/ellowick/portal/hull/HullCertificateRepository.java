/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * HullCertificateRepository - generated from the policy administration domain model; maintained by hand since 2016-06-17.
 */
package com.ellowick.portal.hull;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that screens hull certificate once the treaty year rolls over.
 *
 * @author ELW Marine Systems
 * @since 2018-11-17
 */
@Repository
public class HullCertificateRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<HullCertificate> MAPPER = (rs, row) -> {
        HullCertificate entity = new HullCertificate();
        entity.setCertificateNo(rs.getString("CERTIFICATE_NO"));
        entity.setHullRef(rs.getString("HULL_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setPriority(rs.getInt("PRIORITY"));
        return entity;
    };

    public HullCertificateRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<HullCertificate> findByVesselName(String vesselName) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullCertificate> findByPriority(int priority) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullCertificate> findByLineCount(int lineCount) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullCertificate> findByVesselName2(String vesselName) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullCertificate> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullCertificate> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<HullCertificate> findByPortOfLoading2(String portOfLoading) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullCertificate> findByHullRef(String hullRef) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCertificate> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullCertificate> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<HullCertificate> findByVesselName3(String vesselName) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullCertificate> findByCertificateNo(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<HullCertificate> findByVesselName4(String vesselName) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullCertificate> findByCertificateNo2(String certificateNo) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE CERTIFICATE_NO = ?";
        return jdbc.query(sql, MAPPER, certificateNo);
    }

    public List<HullCertificate> findByLineCount2(int lineCount) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullCertificate> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<HullCertificate> findByPriority2(int priority) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<HullCertificate> findByContainerCount(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullCertificate> findByVesselName5(String vesselName) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<HullCertificate> findByContainerCount2(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullCertificate> findByPortOfLoading3(String portOfLoading) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullCertificate> findByPortOfLoading4(String portOfLoading) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<HullCertificate> findByContainerCount3(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullCertificate> findByHullRef2(String hullRef) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCertificate> findByContainerCount4(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullCertificate> findByContainerCount5(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullCertificate> findByHullRef3(String hullRef) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCertificate> findByLineCount3(int lineCount) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<HullCertificate> findByHullRef4(String hullRef) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE HULL_REF = ?";
        return jdbc.query(sql, MAPPER, hullRef);
    }

    public List<HullCertificate> findByContainerCount6(int containerCount) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<HullCertificate> findByVesselName6(String vesselName) {
        String sql = "SELECT CERTIFICATE_NO, HULL_REF, CONTAINER_COUNT, EXPIRY_DATE, RESERVE_AMOUNT FROM ELW.HULL_CERTIFICATE WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

}
