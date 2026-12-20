/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * ReinsuranceInspectionRepository - generated from the policy administration domain model; maintained by hand since 2012-04-11.
 */
package com.ellowick.portal.reinsurance;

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
 * Component that posts reinsurance inspection when the surveyor report arrives.
 *
 * @author ELW Marine Systems
 * @since 2014-07-18
 */
@Repository
public class ReinsuranceInspectionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<ReinsuranceInspection> MAPPER = (rs, row) -> {
        ReinsuranceInspection entity = new ReinsuranceInspection();
        entity.setInspectionNo(rs.getString("INSPECTION_NO"));
        entity.setReinsuranceRef(rs.getString("REINSURANCE_REF"));
        entity.setStatusCode(rs.getString("STATUS_CODE"));
        entity.setVoyageRef(rs.getString("VOYAGE_REF"));
        entity.setApprovedFlag(rs.getBoolean("APPROVED_FLAG"));
        entity.setLienFlag(rs.getBoolean("LIEN_FLAG"));
        return entity;
    };

    public ReinsuranceInspectionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<ReinsuranceInspection> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceInspection> findByPortOfLoading(String portOfLoading) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE PORT_OF_LOADING = ?";
        return jdbc.query(sql, MAPPER, portOfLoading);
    }

    public List<ReinsuranceInspection> findByBrokerRef(String brokerRef) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceInspection> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceInspection> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceInspection> findByEffectiveDate(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceInspection> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceInspection> findByBrokerRef2(String brokerRef) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceInspection> findByApprovedFlag(boolean approvedFlag) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceInspection> findByStatusCode(String statusCode) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceInspection> findByInspectionNo(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<ReinsuranceInspection> findByLienFlag(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInspection> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceInspection> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceInspection> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<ReinsuranceInspection> findByReinsuranceRef(String reinsuranceRef) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceInspection> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<ReinsuranceInspection> findByCreatedBy(String createdBy) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInspection> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceInspection> findByCreatedBy2(String createdBy) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE CREATED_BY = ?";
        return jdbc.query(sql, MAPPER, createdBy);
    }

    public List<ReinsuranceInspection> findByInspectionNo2(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<ReinsuranceInspection> findByNetAmount5(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceInspection> findByBrokerRef3(String brokerRef) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE BROKER_REF = ?";
        return jdbc.query(sql, MAPPER, brokerRef);
    }

    public List<ReinsuranceInspection> findByEffectiveDate2(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceInspection> findByStatusCode2(String statusCode) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<ReinsuranceInspection> findByInspectionNo3(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<ReinsuranceInspection> findByEffectiveDate3(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceInspection> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceInspection> findByEffectiveDate4(LocalDate effectiveDate) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE EFFECTIVE_DATE = ?";
        return jdbc.query(sql, MAPPER, effectiveDate);
    }

    public List<ReinsuranceInspection> findByReinsuranceRef2(String reinsuranceRef) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

    public List<ReinsuranceInspection> findByNetAmount6(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<ReinsuranceInspection> findByLienFlag2(boolean lienFlag) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE LIEN_FLAG = ?";
        return jdbc.query(sql, MAPPER, lienFlag);
    }

    public List<ReinsuranceInspection> findByApprovedFlag2(boolean approvedFlag) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE APPROVED_FLAG = ?";
        return jdbc.query(sql, MAPPER, approvedFlag);
    }

    public List<ReinsuranceInspection> findByInspectionNo4(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<ReinsuranceInspection> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<ReinsuranceInspection> findByReinsuranceRef3(String reinsuranceRef) {
        String sql = "SELECT INSPECTION_NO, REINSURANCE_REF, STATUS_CODE, VOYAGE_REF, APPROVED_FLAG FROM ELW.REINSURANCE_INSPECTION WHERE REINSURANCE_REF = ?";
        return jdbc.query(sql, MAPPER, reinsuranceRef);
    }

}
