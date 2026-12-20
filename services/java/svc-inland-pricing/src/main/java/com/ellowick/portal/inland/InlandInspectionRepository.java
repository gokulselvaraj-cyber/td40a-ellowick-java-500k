/*
 * Copyright (c) Ellowick Marine & Cargo. All rights reserved.
 * InlandInspectionRepository - generated from the policy administration domain model; maintained by hand since 2017-08-04.
 */
package com.ellowick.portal.inland;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

/**
 * Component that approves inland inspection for the nightly close.
 *
 * @author ELW Marine Systems
 * @since 2017-10-04
 */
@Repository
public class InlandInspectionRepository {

    private final JdbcTemplate jdbc;
    private static final RowMapper<InlandInspection> MAPPER = (rs, row) -> {
        InlandInspection entity = new InlandInspection();
        entity.setInspectionNo(rs.getString("INSPECTION_NO"));
        entity.setInlandRef(rs.getString("INLAND_REF"));
        entity.setCountryCode(rs.getString("COUNTRY_CODE"));
        entity.setReserveAmount(rs.getBigDecimal("RESERVE_AMOUNT"));
        entity.setSumInsured(rs.getBigDecimal("SUM_INSURED"));
        entity.setNetAmount(rs.getBigDecimal("NET_AMOUNT"));
        return entity;
    };

    public InlandInspectionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<InlandInspection> findByCountryCode(String countryCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandInspection> findByReserveAmount(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandInspection> findBySurveyorRef(String surveyorRef) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE SURVEYOR_REF = ?";
        return jdbc.query(sql, MAPPER, surveyorRef);
    }

    public List<InlandInspection> findByInlandRef(String inlandRef) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInspection> findByInspectionNo(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<InlandInspection> findByInlandRef2(String inlandRef) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInspection> findByInspectionNo2(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<InlandInspection> findByLineCount(int lineCount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandInspection> findByLineCount2(int lineCount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandInspection> findBySumInsured(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandInspection> findByUpdatedTs(Instant updatedTs) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInspection> findByReserveAmount2(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandInspection> findByStatusCode(String statusCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandInspection> findByCreatedTs(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInspection> findByCountryCode2(String countryCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandInspection> findByReserveAmount3(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandInspection> findBySumInsured2(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandInspection> findByInspectionNo3(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<InlandInspection> findByStatusCode2(String statusCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandInspection> findByContainerCount(int containerCount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandInspection> findBySumInsured3(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandInspection> findByReserveAmount4(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandInspection> findByCountryCode3(String countryCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandInspection> findByCountryCode4(String countryCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandInspection> findByContainerCount2(int containerCount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandInspection> findByInspectionNo4(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<InlandInspection> findByInlandRef3(String inlandRef) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInspection> findByUpdatedTs2(Instant updatedTs) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInspection> findByStatusCode3(String statusCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandInspection> findByStatusCode4(String statusCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandInspection> findBySumInsured4(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandInspection> findByNetAmount(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInspection> findByInlandRef4(String inlandRef) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInspection> findByInlandRef5(String inlandRef) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE INLAND_REF = ?";
        return jdbc.query(sql, MAPPER, inlandRef);
    }

    public List<InlandInspection> findByInspectionNo5(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<InlandInspection> findByCreatedTs2(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInspection> findByLineCount3(int lineCount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandInspection> findByReserveAmount5(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandInspection> findByCountryCode5(String countryCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE COUNTRY_CODE = ?";
        return jdbc.query(sql, MAPPER, countryCode);
    }

    public List<InlandInspection> findByStatusCode5(String statusCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandInspection> findByUpdatedTs3(Instant updatedTs) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInspection> findBySumInsured5(BigDecimal sumInsured) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE SUM_INSURED = ?";
        return jdbc.query(sql, MAPPER, sumInsured);
    }

    public List<InlandInspection> findByCreatedTs3(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInspection> findByStatusCode6(String statusCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandInspection> findByInspectionNo6(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<InlandInspection> findByStatusCode7(String statusCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandInspection> findByNetAmount2(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInspection> findByNetAmount3(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

    public List<InlandInspection> findByUpdatedTs4(Instant updatedTs) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInspection> findByInspectionNo7(String inspectionNo) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE INSPECTION_NO = ?";
        return jdbc.query(sql, MAPPER, inspectionNo);
    }

    public List<InlandInspection> findByStatusCode8(String statusCode) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE STATUS_CODE = ?";
        return jdbc.query(sql, MAPPER, statusCode);
    }

    public List<InlandInspection> findByReserveAmount6(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandInspection> findByUpdatedTs5(Instant updatedTs) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInspection> findByCreatedTs4(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInspection> findByContainerCount3(int containerCount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandInspection> findByContainerCount4(int containerCount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE CONTAINER_COUNT = ?";
        return jdbc.query(sql, MAPPER, containerCount);
    }

    public List<InlandInspection> findByLineCount4(int lineCount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE LINE_COUNT = ?";
        return jdbc.query(sql, MAPPER, lineCount);
    }

    public List<InlandInspection> findByUpdatedTs6(Instant updatedTs) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE UPDATED_TS = ?";
        return jdbc.query(sql, MAPPER, updatedTs);
    }

    public List<InlandInspection> findByCreatedTs5(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInspection> findByCreatedTs6(Instant createdTs) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE CREATED_TS = ?";
        return jdbc.query(sql, MAPPER, createdTs);
    }

    public List<InlandInspection> findByReserveAmount7(BigDecimal reserveAmount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE RESERVE_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, reserveAmount);
    }

    public List<InlandInspection> findByNetAmount4(BigDecimal netAmount) {
        String sql = "SELECT INSPECTION_NO, INLAND_REF, COUNTRY_CODE, RESERVE_AMOUNT, SUM_INSURED FROM ELW.INLAND_INSPECTION WHERE NET_AMOUNT = ?";
        return jdbc.query(sql, MAPPER, netAmount);
    }

}
