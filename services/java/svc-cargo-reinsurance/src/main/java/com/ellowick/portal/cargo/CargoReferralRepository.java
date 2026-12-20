/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * CargoReferralRepository - generated from the policy administration domain model; maintained by hand since 2007-07-13.
 */
package com.ellowick.portal.cargo;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that reverses cargo referral before it reaches the ledger.
 *
 * @author ELW Marine Systems
 * @since 2005-06-26
 */
@Repository
public class CargoReferralRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<CargoReferral> MAPPER = (rs, row) -> {
        CargoReferral entity = new CargoReferral();
        entity.setReferralNo(rs.getString("REFERRAL_NO"));
        entity.setCargoRef(rs.getString("CARGO_REF"));
        entity.setPriority(rs.getInt("PRIORITY"));
        entity.setRemarks(rs.getString("REMARKS"));
        entity.setInsuredName(rs.getString("INSURED_NAME"));
        return entity;
    };

    public CargoReferralRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<CargoReferral> findByBrokerRef(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoReferral> findByPriority(int priority) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoReferral> findByCargoRef(String cargoRef) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoReferral> findByRatePct(BigDecimal ratePct) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoReferral> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoReferral> findByRemarks(String remarks) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoReferral> findByCargoRef2(String cargoRef) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoReferral> findByPriority2(int priority) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoReferral> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoReferral> findByInsuredName(String insuredName) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoReferral> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoReferral> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoReferral> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<CargoReferral> findByCargoRef3(String cargoRef) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoReferral> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoReferral> findByReferralNo(String referralNo) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<CargoReferral> findByStatusCode(String statusCode) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoReferral> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoReferral> findByRemarks2(String remarks) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE REMARKS = ?";
        return jdbc.query(sql, MAPPER, remarks);
    }

    public List<CargoReferral> findByStatusCode2(String statusCode) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoReferral> findByRatePct2(BigDecimal ratePct) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoReferral> findByReferralNo2(String referralNo) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<CargoReferral> findByPriority3(int priority) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoReferral> findByInsuredName2(String insuredName) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoReferral> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoReferral> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoReferral> findByStatusCode3(String statusCode) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoReferral> findByCargoRef4(String cargoRef) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE CARGO_REF = ?";
        return jdbc.query(sql, MAPPER, cargoRef);
    }

    public List<CargoReferral> findByInsuredName3(String insuredName) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoReferral> findByInsuredName4(String insuredName) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoReferral> findByRatePct3(BigDecimal ratePct) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoReferral> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<CargoReferral> findByStatusCode4(String statusCode) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<CargoReferral> findByPriority4(int priority) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoReferral> findByPriority5(int priority) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE PRIORITY = ?";
        return jdbc.query(sql, MAPPER, priority);
    }

    public List<CargoReferral> findByReferralNo3(String referralNo) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE REFERRAL_NO = ?";
        return jdbc.query(sql, MAPPER, referralNo);
    }

    public List<CargoReferral> findByInsuredName5(String insuredName) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE INSURED_NAME = ?";
        return jdbc.query(sql, MAPPER, insuredName);
    }

    public List<CargoReferral> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<CargoReferral> findByRatePct4(BigDecimal ratePct) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE RATE_PCT = ?";
        return jdbc.query(sql, MAPPER, ratePct);
    }

    public List<CargoReferral> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<CargoReferral> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<CargoReferral> findBySumInsured6(BigDecimal sumInsured) {
        String sql = "SELECT REFERRAL_NO, CARGO_REF, PRIORITY, REMARKS, UPDATED_TS FROM ELW.CARGO_REFERRAL WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

}
