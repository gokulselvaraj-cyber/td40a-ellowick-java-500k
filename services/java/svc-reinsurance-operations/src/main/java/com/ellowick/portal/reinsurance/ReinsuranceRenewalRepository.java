/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceRenewalRepository - generated from the policy administration domain model; maintained by hand since 2021-10-12.
 */
package com.ellowick.portal.reinsurance;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that extracts reinsurance renewal for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 1996-02-04
 */
@Repository
public class ReinsuranceRenewalRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceRenewal> MAPPER = (rs, row) -> {
        ReinsuranceRenewal entity = new ReinsuranceRenewal();
        entity.setRenewalNo(rs.getString("RENEWAL_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setContainerCount(rs.getInt("CONTAINER_COUNT"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        return entity;
    };

    public ReinsuranceRenewalRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceRenewal> findByCurrencyCode(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceRenewal> findByCurrencyCode2(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceRenewal> findByCurrencyCode3(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceRenewal> findByBrokerRef(String brokerRef) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceRenewal> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceRenewal> findByExpiryDate(LocalDate expiryDate) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE EXPIRY_DATE = ?";
        return jdbc.query(sql, MAPPER, expiryDate);
    }

    public List<ReinsuranceRenewal> findByVoyageRef(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ReinsuranceRenewal> findByVesselName(String vesselName) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRenewal> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceRenewal> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceRenewal> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceRenewal> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceRenewal> findByRenewalNo(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<ReinsuranceRenewal> findByRenewalNo2(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<ReinsuranceRenewal> findByVesselName2(String vesselName) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRenewal> findByContainerCount(int containerCount) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<ReinsuranceRenewal> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceRenewal> findByCurrencyCode4(String currencyCode) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE CURRENCY_CODE = ?";
        return jdbc.query(sql, MAPPER, currencyCode);
    }

    public List<ReinsuranceRenewal> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceRenewal> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceRenewal> findByRenewalNo3(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<ReinsuranceRenewal> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceRenewal> findByRenewalNo4(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<ReinsuranceRenewal> findByVoyageRef2(String voyageRef) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE VOYAGE_REF = ?";
        return jdbc.query(sql, MAPPER, voyageRef);
    }

    public List<ReinsuranceRenewal> findByLienFlag3(boolean lienFlag) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceRenewal> findByLienFlag4(boolean lienFlag) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceRenewal> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceRenewal> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceRenewal> findByRenewalNo5(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

    public List<ReinsuranceRenewal> findByVesselName3(String vesselName) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE VESSEL_NAME = ?";
        return jdbc.query(sql, MAPPER, vesselName);
    }

    public List<ReinsuranceRenewal> findByRenewalNo6(String renewalNo) {
        String sql = "SELECT RENEWAL_NO, REINSURANCE_REF, CONTAINER_COUNT, EXPIRY_DATE, APPROVED_FLAG FROM ELW.REINSURANCE_RENEWAL WHERE RENEWAL_NO = ?";
        return jdbc.query(sql, MAPPER, renewalNo);
    }

}
